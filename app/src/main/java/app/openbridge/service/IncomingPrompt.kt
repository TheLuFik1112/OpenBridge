package app.openbridge.service

import androidx.compose.runtime.Immutable
import app.openbridge.core.FileMeta
import app.openbridge.core.Payload
import app.openbridge.core.TransferOffer
import app.openbridge.core.filesOrEmpty
import app.openbridge.core.textOrNull
import app.openbridge.discovery.NearbyRequest
import app.openbridge.text.AppStrings

enum class IncomingKind { TEXT, FILES, MIXED, NEARBY }

enum class IncomingTransport { WIFI, NEARBY }

@Immutable
data class IncomingPrompt(
    val id: String,
    val peerName: String,
    val platform: String,
    val transport: IncomingTransport,
    val kind: IncomingKind,
    val fileCount: Int = 0,
    val text: String? = null,
    val files: List<FileMeta> = emptyList(),
    val allowAlways: Boolean = false,
    val trackProgress: Boolean = false,
) {
    fun headline(strings: AppStrings): String = when (kind) {
        IncomingKind.TEXT -> strings.wantsText
        IncomingKind.FILES -> strings.wantsFiles(fileCount)
        IncomingKind.MIXED -> strings.wantsMixed
        IncomingKind.NEARBY -> strings.wantsPackageNearby
    }

    fun transportLabel(strings: AppStrings): String = when (transport) {
        IncomingTransport.WIFI -> strings.transportWifi
        IncomingTransport.NEARBY -> strings.transportNearby
    }

    companion object {
        fun fromOffer(offer: TransferOffer): IncomingPrompt {
            val payload = offer.payload
            return IncomingPrompt(
                id = offer.transferId,
                peerName = offer.sender.name,
                platform = offer.sender.platform,
                transport = IncomingTransport.WIFI,
                kind = when (payload) {
                    is Payload.Text -> IncomingKind.TEXT
                    is Payload.Files -> IncomingKind.FILES
                    is Payload.Mixed -> IncomingKind.MIXED
                },
                fileCount = payload.filesOrEmpty.size,
                text = payload.textOrNull,
                files = payload.filesOrEmpty,
                allowAlways = true,
                trackProgress = true,
            )
        }

        fun fromNearby(request: NearbyRequest): IncomingPrompt = IncomingPrompt(
            id = nearbyId(request.endpointId),
            peerName = request.name,
            platform = "ANDROID",
            transport = IncomingTransport.NEARBY,
            kind = IncomingKind.NEARBY,
            allowAlways = !request.trusted,
            trackProgress = false,
        )

        fun nearbyId(endpointId: String): String = "nearby:$endpointId"
    }
}
