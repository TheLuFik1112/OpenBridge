package app.openbridge.text

import java.util.Locale

object AppLocale {
    @Volatile
    var language: String = "system"

    val strings: AppStrings
        get() = resolveStrings(language)

    val code: String
        get() = when (language) {
            "ru", "en" -> language
            else -> if (Locale.getDefault().language.startsWith("ru")) "ru" else "en"
        }
}
