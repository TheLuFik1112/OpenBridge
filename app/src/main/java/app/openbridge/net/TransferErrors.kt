package app.openbridge.net

import javax.net.ssl.HttpsURLConnection

enum class TransferFailureKind {
    BUSY,
    NOTHING_TO_SEND,
    NO_SERVICE,
    DEVICE_NOT_FOUND,
    CONNECT,
    INTERRUPTED,
    TEXT_TOO_LARGE,
    FILE_UNAVAILABLE,
    FILE_ENDED,
    META_REJECTED,
    FINISH_FAILED,
    COMPLETE_FAILED,
}

class TransferFailureException(
    val kind: TransferFailureKind,
    cause: Throwable? = null,
) : Exception(cause)

class TransferCancelledException : Exception()

class TransferCancel {
    @Volatile
    private var cancelled = false

    @Volatile
    private var connection: HttpsURLConnection? = null

    val isCancelled: Boolean get() = cancelled

    fun cancel() {
        cancelled = true
        runCatching { connection?.disconnect() }
    }

    fun check() {
        if (cancelled) throw TransferCancelledException()
    }

    internal fun attach(target: HttpsURLConnection) {
        connection = target
        if (cancelled) runCatching { target.disconnect() }
    }

    internal fun detach(target: HttpsURLConnection) {
        if (connection === target) connection = null
    }
}
