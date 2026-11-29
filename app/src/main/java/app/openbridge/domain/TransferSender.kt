package app.openbridge.domain

import android.content.ClipboardManager
import android.content.Context
import app.openbridge.core.AppGraph
import app.openbridge.core.PayloadBuilder
import app.openbridge.core.QueueItem
import app.openbridge.core.QueueKind
import app.openbridge.data.DiscoveredPeer
import app.openbridge.discovery.NearbyItem
import app.openbridge.discovery.NearbyProgress
import app.openbridge.net.TransferCancel
import app.openbridge.net.TransferCancelledException
import app.openbridge.net.TransferFailureException
import app.openbridge.net.TransferFailureKind
import app.openbridge.net.TransferRejectedException
import app.openbridge.text.AppLocale
import app.openbridge.text.AppStrings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TransferSender(
    private val context: Context,
    private val graph: AppGraph,
    private val scope: CoroutineScope,
    private val queue: PackageQueue,
    private val peers: StateFlow<List<DiscoveredPeer>>,
    private val trustedIds: StateFlow<Set<String>>,
    private val engineReady: () -> Boolean,
    private val sending: MutableStateFlow<SendState?>,
    private val progress: MutableStateFlow<NearbyProgress?>,
    private val messages: MutableStateFlow<String?>,
) {
    @Volatile
    private var activeCancel: TransferCancel? = null

    fun sendTo(peer: DiscoveredPeer) {
        val strings = AppLocale.strings
        if (!engineReady()) {
            messages.value = strings.preparingRetry
            return
        }
        if (queue.items.value.isEmpty()) {
            messages.value = strings.addFilesFirst
            return
        }
        if (sending.value != null) {
            messages.value = strings.transferAlreadyRunning
            return
        }

        val hasFolder = queue.items.value.any { it.kind == QueueKind.FOLDER }
        if (peer.ip.isBlank() && hasFolder) {
            messages.value = strings.foldersWifiOnly
            return
        }

        val cancel = TransferCancel()
        activeCancel = cancel
        scope.launch {
            val strings = AppLocale.strings
            sending.value = SendState(peer.info.name, 0f, strings.connecting)
            var transport = "lan"

            try {
                var result: Result<Unit> = if (peer.ip.isBlank()) {
                    Result.failure(TransferFailureException(TransferFailureKind.CONNECT))
                } else {
                    val built = withContext(Dispatchers.Default) {
                        PayloadBuilder.build(context, queue.items.value)
                    }
                    if (built == null) {
                        messages.value = strings.nothingToSend
                        return@launch
                    }
                    graph.client.send(peer.info, peer.ip, built, cancel) { fraction, text ->
                        sending.value = SendState(peer.info.name, fraction, text)
                    }
                }

                if (result.isFailure && shouldFallbackToNearby(result.exceptionOrNull())) {
                    val items = queue.nearbyItems()
                    if (items.isNotEmpty() && items.size == queue.items.value.size &&
                        graph.nearby.isKnown(peer.info.id)
                    ) {
                        sending.value = SendState(peer.info.name, 0f, strings.directConnection)
                        result = graph.nearby.send(peer.info.id, items, cancel) { fraction, text ->
                            sending.value = SendState(peer.info.name, fraction, text)
                        }
                        if (result.isSuccess) transport = "nearby"
                    } else if (hasFolder) {
                        messages.value = strings.foldersWifiOnlyShort
                        return@launch
                    }
                }

                if (result.isSuccess) {
                    val sent = queue.items.value
                    queue.clear()
                    graph.pluginEngine.onTransferSent(sentLabel(sent), peer.info.name, transport)
                    messages.value = strings.sentTo(peer.info.name)
                } else {
                    messages.value = sendError(result.exceptionOrNull(), strings, cancel)
                }
            } finally {
                if (activeCancel === cancel) activeCancel = null
                sending.value = null
                progress.value = null
                graph.monitor.reset()
            }
        }
    }

    fun cancelSend() {
        val cancel = activeCancel
        cancel?.cancel()
        graph.nearby.cancelSend()
        sending.value = null
        progress.value = null
        graph.monitor.reset()
        messages.value = AppLocale.strings.transferCancelled
    }

    fun sendClipboardNow() {
        val strings = AppLocale.strings
        if (!engineReady()) {
            messages.value = strings.preparingConnection
            return
        }
        val text = readClipboard()
        if (text.isNullOrBlank()) {
            messages.value = strings.clipboardEmpty
            return
        }

        val cancel = TransferCancel()
        activeCancel = cancel
        scope.launch {
            val strings = AppLocale.strings
            try {
                val ids = trustedIds.value
                val target = peers.value.firstOrNull { it.info.id in ids && it.ip.isNotBlank() }
                    ?: peers.value.firstOrNull { it.info.id in ids }

                if (target == null) {
                    messages.value = strings.noTrustedNearby
                    return@launch
                }

                var result: Result<Unit> = if (target.ip.isBlank()) {
                    Result.failure(TransferFailureException(TransferFailureKind.CONNECT))
                } else {
                    graph.client.sendText(target.info, target.ip, text, cancel)
                }
                var transport = "lan"

                if (result.isFailure && shouldFallbackToNearby(result.exceptionOrNull()) &&
                    graph.nearby.isKnown(target.info.id)
                ) {
                    sending.value = SendState(target.info.name, 0f, strings.directConnection)
                    result = graph.nearby.send(
                        deviceId = target.info.id,
                        items = listOf(NearbyItem.Text(text)),
                        cancel = cancel,
                    ) { fraction, stage ->
                        sending.value = SendState(target.info.name, fraction, stage)
                    }
                    if (result.isSuccess) transport = "nearby"
                }

                if (result.isSuccess) {
                    graph.pluginEngine.onTransferSent(text, target.info.name, transport)
                }
                messages.value = if (result.isSuccess) {
                    strings.sentTo(target.info.name)
                } else {
                    sendError(result.exceptionOrNull(), strings, cancel)
                }
            } finally {
                if (activeCancel === cancel) activeCancel = null
                sending.value = null
                progress.value = null
                graph.monitor.reset()
            }
        }
    }

    private fun readClipboard(): String? {
        val manager = context.getSystemService(ClipboardManager::class.java) ?: return null
        val clip = manager.primaryClip ?: return null
        if (clip.itemCount == 0) return null
        return clip.getItemAt(0).coerceToText(context)?.toString()
    }

    private fun sendError(
        error: Throwable?,
        strings: AppStrings,
        cancel: TransferCancel?,
    ): String = when {
        cancel?.isCancelled == true || error is TransferCancelledException -> strings.transferCancelled
        error is TransferRejectedException -> strings.receiverDeclined
        error is TransferFailureException -> when (error.kind) {
            TransferFailureKind.BUSY -> strings.transferAlreadyRunning
            TransferFailureKind.NOTHING_TO_SEND -> strings.nothingToSend
            TransferFailureKind.NO_SERVICE -> strings.nearbyUnavailable
            TransferFailureKind.DEVICE_NOT_FOUND -> strings.deviceNotFound
            TransferFailureKind.CONNECT -> strings.deviceNotResponding
            TransferFailureKind.INTERRUPTED -> strings.transferInterrupted
            TransferFailureKind.TEXT_TOO_LARGE -> strings.textTooLarge
            TransferFailureKind.FILE_UNAVAILABLE -> strings.fileUnavailable
            TransferFailureKind.FILE_ENDED -> strings.fileIncomplete(strings.fileFallback)
            TransferFailureKind.META_REJECTED -> strings.receiverRejectedFile
            TransferFailureKind.FINISH_FAILED -> strings.finishFailed
            TransferFailureKind.COMPLETE_FAILED -> strings.completeFailed
        }
        else -> strings.sendFailed
    }

    private fun shouldFallbackToNearby(error: Throwable?): Boolean {
        if (error is TransferRejectedException) return false
        if (error is TransferCancelledException) return false
        return true
    }

    private fun sentLabel(items: List<QueueItem>): String =
        if (items.size == 1) {
            items.first().text?.takeIf { it.isNotBlank() } ?: items.first().name
        } else {
            items.joinToString(", ") { it.name }
        }
}
