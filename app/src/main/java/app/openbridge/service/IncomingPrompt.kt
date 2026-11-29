package app.openbridge.service

import androidx.compose.runtime.Immutable
import app.openbridge.core.FileMeta
import app.openbridge.core.Payload
import app.openbridge.core.TransferOffer
import app.openbridge.core.filesOrEmpty
import app.openbridge.core.textOrNull
import app.openbridge.discovery.NearbyRequest
import app.openbridge.text.AppLocale

@Immutable
data class IncomingPrompt(
    val id: String,
    val peerName: String,
    val platform: String,
    val transport: String,
    val headline: String,
    val text: String? = null,
    val files: List<FileMeta> = emptyList(),
    val allowAlways: Boolean = false,
    val trackProgress: Boolean = false,
) {
    companion object {
        const val TRANSPORT_WIFI = "WI-FI"

        fun fromOffer(offer: TransferOffer): IncomingPrompt = IncomingPrompt(
            id = offer.transferId,
            peerName = offer.sender.name,
            platform = offer.sender.platform,
            transport = TRANSPORT_WIFI,
            headline = when (val payload = offer.payload) {
                is Payload.Text -> AppLocale.strings.wantsText
                is Payload.Files -> AppLocale.strings.wantsFiles(payload.files.size)
                is Payload.Mixed -> AppLocale.strings.wantsMixed
            },
            text = offer.payload.textOrNull,
            files = offer.payload.filesOrEmpty,
            allowAlways = true,
            trackProgress = true,
        )

        fun fromNearby(request: NearbyRequest): IncomingPrompt = IncomingPrompt(
            id = nearbyId(request.endpointId),
            peerName = request.name.ifBlank { AppLocale.strings.deviceNearby },
            platform = "ANDROID",
            transport = AppLocale.strings.transportNearby,
            headline = AppLocale.strings.wantsPackageNearby,
            allowAlways = !request.trusted,
            trackProgress = false,
        )

        fun nearbyId(endpointId: String): String = "nearby:$endpointId"
    }
}
