package app.openbridge.text

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

object AppLocale {
    private val _strings = MutableStateFlow<AppStrings>(resolveStrings("system"))

    val stringsFlow: StateFlow<AppStrings> = _strings.asStateFlow()

    @Volatile
    var language: String = "system"
        set(value) {
            field = value
            _strings.value = resolveStrings(value)
        }

    val strings: AppStrings
        get() = _strings.value

    val code: String
        get() = when (language) {
            "ru", "en" -> language
            else -> if (Locale.getDefault().language.startsWith("ru")) "ru" else "en"
        }
}
