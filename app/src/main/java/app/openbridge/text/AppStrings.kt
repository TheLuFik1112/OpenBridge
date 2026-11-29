package app.openbridge.text

import java.util.Locale

interface AppStrings {
    val tabSend: String
    val tabHistory: String
    val tabSettings: String

    val statusPreparing: String
    fun statusPeersCount(count: Int): String
    val statusWaitingPeers: String
    val btnQr: String
    val btnFiles: String
    val btnPhotos: String
    val btnFolder: String
    val btnText: String
    val sendPackageTitle: String
    val sendPackageEmpty: String
    val btnClear: String
    val btnRemove: String
    val btnCopy: String
    val btnCopied: String
    val devicesNearby: String
    val noDevicesYet: String
    val noDevicesHint: String
    val btnSend: String
    val peerNearbyDirect: String
    val peerSearching: String
    fun transferringTo(name: String): String
    fun receivingFrom(name: String): String
    val textDialogTitle: String
    val textDialogPlaceholder: String
    val btnAdd: String
    val btnCancel: String

    val nfcTitle: String
    val nfcHoldToSend: String
    val nfcSent: String
    val nfcReceiving: String
    val nfcReceived: String
    fun nfcReceivedCount(count: Int): String
    val nfcReceiveFailed: String
    fun nfcConnecting(name: String): String
    val nfcSending: String
    val nfcSendFailed: String
    val nfcNoNearbyPeer: String
    val nfcNoNearbyPeerRetry: String
    val nfcNearbyUnavailable: String
    val nfcNothingToReceive: String
    val nfcEmptyPackage: String
    val nfcTextCopied: String
    val nfcNotAvailable: String
    val nfcNeedItems: String
    val nfcHide: String
    val nfcPullHint: String
    val nfcSwipeUpHint: String

    val settingsTitle: String
    val generalCard: String
    val networkCard: String
    val otherCard: String
    val deviceCard: String
    val deviceNameLabel: String
    val btnChange: String
    val renameDialogTitle: String
    val btnSave: String
    val themeCard: String
    val themeLabel: String
    val themeDark: String
    val themeLight: String
    val themeSystem: String
    val languageCard: String
    val languageLabel: String
    val langSystem: String
    val langEn: String
    val langRu: String
    val serviceCard: String
    val serviceTitle: String
    val serviceSubtitle: String
    val overlayTitle: String
    val overlaySubtitleAllowed: String
    val overlaySubtitleNeeded: String
    val btnConfigure: String
    val btnAllow: String
    val batteryTitle: String
    val batterySubtitleAllowed: String
    val batterySubtitleNeeded: String
    val btnOpen: String
    val notificationsTitle: String
    val notificationsSubtitle: String
    val receiveCard: String
    val autoAcceptTitle: String
    val autoAcceptSubtitle: String
    val reportsCard: String
    val reportsTitle: String
    val reportsSubtitleAuto: String
    val reportsSubtitleManual: String
    val trustedCard: String
    val trustedEmpty: String
    val btnRevoke: String
    val aboutCard: String
    val versionLabel: String
    val licenseLabel: String
    val appDescription: String

    val themesLabel: String
    val themesTitle: String
    val themesSubtitle: String
    val themesImport: String
    val themesActive: String
    val themesDelete: String
    val themesTapToApply: String
    fun themeImported(name: String): String
    val themeImportFailed: String
    val themeDeleted: String
    val themeDeleteFailed: String
    fun themeAuthorVersion(author: String, version: String): String

    val pluginsLabel: String
    val pluginsTitle: String
    val pluginsSubtitle: String
    val pluginsEmpty: String
    val pluginsImport: String
    val pluginsDelete: String
    fun pluginImported(name: String): String
    val pluginImportFailed: String
    val pluginDeleted: String
    val pluginDeleteFailed: String
    fun pluginAuthorVersion(author: String, version: String): String

    val nearbyIncomingDesc: String
    val btnTrustAlways: String
    val btnDecline: String
    val btnAccept: String
    val qrScanTitle: String
    val qrError: String

    val btnRefreshDevices: String
    val interfacesAuto: String
    val nearbyScan: String
    val updateCheckTitle: String
    val updateChecking: String
    val updateCheckAction: String
    val updateAvailableTitle: String
    val updateDownload: String
    val updateLater: String
    val updateClose: String
    val updateUpToDate: String
    val updateCheckFailed: String
    val updateReleaseDate: String
    fun whatsNewTitle(version: String): String
    val whatsNewBody: String

    val sizeUnits: List<String>
    val speedSuffix: String
    fun summaryText(chars: Int): String
    fun summaryFiles(count: Int, size: String): String
    fun summaryMixed(count: Int): String

    fun sentTo(name: String): String
    val sendFailed: String
    val preparingRetry: String
    val preparingConnection: String
    val addFilesFirst: String
    val transferAlreadyRunning: String
    val foldersWifiOnly: String
    val foldersWifiOnlyShort: String
    val connecting: String
    val directConnection: String
    val nothingToSend: String
    val clipboardEmpty: String
    val noTrustedNearby: String

    fun waitingConfirmation(name: String): String
    fun preparingFile(name: String): String
    fun sendingFile(name: String): String
    val transferDone: String
    val receiverDeclined: String
    val deviceNotResponding: String
    val transferError: String

    fun connectingTo(name: String): String
    fun addedToTrusted(name: String): String
    val requestDeclined: String
    val declinedLabel: String
    fun summaryTextShort(chars: Int): String
    fun textCopiedFrom(name: String): String
    val nearbyFileSummary: String
    fun nearbyFileNotSaved(name: String): String
    fun nearbyFileSaved(name: String): String

    val folderFallbackName: String
    val portalDisabled: String
    val deviceUntrusted: String
    val deviceFallback: String
    val fileFallback: String
    fun transferIndex(index: Int, total: Int): String
    val textItem: String
    fun fileIncomplete(name: String): String
    fun fileSaveFailed(name: String): String
    val receiveFileFailed: String
    val receiverDeclinedData: String
    val transferCancelled: String
    fun nearbyEvent(reason: String): String

    fun logsSaved(path: String): String
    val logsSaveFailed: String
    fun errorWith(type: String, message: String?): String
    fun reportSaved(path: String): String
    val reportSaveFailed: String
    fun serverState(state: String): String
    val reportSent: String
    val reportSendFailed: String

    fun incomingFrom(name: String): String
    val incomingFromDevice: String
    fun summaryFromClipboard(chars: Int): String
    fun summaryIncomingMixed(count: Int): String
    val transportWifi: String
    val transportNearby: String
    val wantsText: String
    fun wantsFiles(count: Int): String
    val wantsMixed: String
    val deviceNearby: String
    val wantsPackageNearby: String
    val radarTitle: String
    fun radarFound(count: Int): String
    val radarSearching: String
    val btnStop: String
    val hide: String

    val incomingTransferTitle: String
    fun alwaysAcceptFrom(name: String): String
    val trustHint: String
    val incomingPromptHint: String
    fun clipboardSummary(chars: Int): String
    fun filesSummary(count: Int, size: String): String

    val historyEmpty: String
    val historyEmptyHint: String
    val historyStatusOk: String
    val historyStatusFailed: String
    val historyStatusDeclined: String
    val historyStatusCancelled: String

    val crashTitle: String
    fun crashBody(time: String): String
    val crashSendLogs: String
    val btnClose: String

    val senderFallback: String
    val tileSendClipboard: String
    val developerOptionsTitle: String
    val developerOptionsHint: String
    val checkServer: String
    val saveLogs: String
    val restartServer: String
    val statistics: String
    val showLogs: String
    val hideSection: String
    val developerModeEnabled: String
    val serverStatsTitle: String
    val logsTitle: String
    val logsEmpty: String
    val logsReading: String
    val saveToFile: String
    val channelDiscoveryName: String
    val channelDiscoveryDesc: String
    val channelIncomingName: String
    val channelIncomingDesc: String
    val channelTransfersName: String
    val unknownError: String

    val devBadge: String
    val portalMissing: String
    val portalTokenLabel: String
    val portalAccessDenied: String

    val nearbyUnavailable: String
    val deviceNotFound: String
    val transferInterrupted: String
    val textTooLarge: String
    val fileUnavailable: String
    val receiverRejectedFile: String
    val finishFailed: String
    val completeFailed: String

    val statsEngine: String
    val statsReady: String
    val statsStarting: String
    val statsServer: String
    val statsSelfCheck: String
    val statsPorts: String
    val statsPeers: String
    val statsTrusted: String
    val statsHistory: String
    val statsLan: String
    val statsNearby: String
    val statsNearbyAvailable: String
    val statsNearbyNone: String
}

object RuStrings : AppStrings {
    override val tabSend = "Отправить"
    override val tabHistory = "История"
    override val tabSettings = "Настройки"

    override val statusPreparing = "Готовим соединение…"
    override fun statusPeersCount(count: Int) = "Рядом устройств: $count"
    override val statusWaitingPeers = "Ожидаю устройства рядом"
    override val btnQr = "QR"
    override val btnFiles = "Файлы"
    override val btnPhotos = "Фото"
    override val btnFolder = "Папка"
    override val btnText = "Текст"
    override val sendPackageTitle = "Пакет отправки"
    override val sendPackageEmpty = "Добавьте файлы, фото, папку или текст — получателя можно выбрать потом."
    override val btnClear = "Очистить"
    override val btnRemove = "Убрать"
    override val btnCopy = "Копировать"
    override val btnCopied = "Скопировано"
    override val devicesNearby = "Устройства рядом"
    override val noDevicesYet = "Пока никого не видно"
    override val noDevicesHint = "Откройте OpenBridge на втором устройстве рядом. " +
            "Общая Wi-Fi сеть не обязательна: без роутера устройства найдут друг друга через Google Nearby."
    override val btnSend = "Отправить"
    override val peerNearbyDirect = "Nearby • без роутера"
    override val peerSearching = "поиск…"
    override fun transferringTo(name: String) = "Передача: $name"
    override fun receivingFrom(name: String) = "Приём: $name"
    override val textDialogTitle = "Текст в буфер получателя"
    override val textDialogPlaceholder = "Ссылка, пароль, заметка…"
    override val btnAdd = "Добавить"
    override val btnCancel = "Отмена"

    override val nfcTitle = "Приложите телефон"
    override val nfcHoldToSend = "Приложите телефон для отправки"
    override val nfcSent = "Отправлено!"
    override val nfcReceiving = "Получение пакета…"
    override val nfcReceived = "Готово"
    override fun nfcReceivedCount(count: Int) = "Получено файлов: $count"
    override val nfcReceiveFailed = "Не удалось получить пакет. Поднесите телефон ещё раз"
    override fun nfcConnecting(name: String) = "Соединяемся с $name…"
    override val nfcSending = "Передаём пакет…"
    override val nfcSendFailed = "Не удалось передать пакет. Поднесите телефон ещё раз"
    override val nfcNoNearbyPeer = "Отправитель не найден поблизости. Включите Bluetooth на обоих телефонах"
    override val nfcNoNearbyPeerRetry = "Отправитель не найден поблизости. Поднесите телефоны ещё раз"
    override val nfcNearbyUnavailable = "Передача поблизости недоступна: нет Google Play Services"
    override val nfcNothingToReceive = "В метке нет пакета — обновите OpenBridge на обоих телефонах"
    override val nfcEmptyPackage = "В пакете отправителя пока ничего нет"
    override val nfcTextCopied = "Текст скопирован в буфер обмена"
    override val nfcNotAvailable = "NFC недоступен или выключен на этом телефоне"
    override val nfcNeedItems = "Сначала добавьте файлы, фото или текст в пакет"
    override val nfcHide = "Скрыть панель NFC"
    override val nfcPullHint = "Потяните вниз для NFC"
    override val nfcSwipeUpHint = "Смахните вверх, чтобы скрыть"

    override val settingsTitle = "Настройки"
    override val generalCard = "Общие"
    override val networkCard = "Сеть"
    override val otherCard = "Другое"
    override val deviceCard = "Устройство"
    override val deviceNameLabel = "Имя в сети"
    override val btnChange = "Изменить"
    override val renameDialogTitle = "Имя устройства"
    override val btnSave = "Сохранить"
    override val themeCard = "Оформление"
    override val themeLabel = "Тема"
    override val themeDark = "Чёрная"
    override val themeLight = "Светлая"
    override val themeSystem = "Как в системе (по умолчанию)"
    override val languageCard = "Язык / Language"
    override val languageLabel = "Язык интерфейса"
    override val langSystem = "Системный (по умолчанию)"
    override val langEn = "English"
    override val langRu = "Русский"
    override val serviceCard = "Фоновая работа"
    override val serviceTitle = "Служба обнаружения"
    override val serviceSubtitle = "Приём передач, даже когда приложение свёрнуто"
    override val overlayTitle = "Шторка поверх других приложений"
    override val overlaySubtitleAllowed = "Разрешено"
    override val overlaySubtitleNeeded = "Нужно для показа запроса поверх чужих приложений"
    override val btnConfigure = "Настроить"
    override val btnAllow = "Разрешить"
    override val batteryTitle = "Не оптимизировать батарею"
    override val batterySubtitleAllowed = "Разрешено"
    override val batterySubtitleNeeded = "Иначе Android может убивать приём в фоне"
    override val btnOpen = "Открыть"
    override val notificationsTitle = "Уведомления"
    override val notificationsSubtitle = "Запросы на приём и прогресс"
    override val receiveCard = "Приём"
    override val autoAcceptTitle = "Автоприём от доверенных"
    override val autoAcceptSubtitle = "Без шторки, только тихое уведомление о прогрессе"
    override val reportsCard = "Отчёты об ошибках"
    override val reportsTitle = "Автоматически отправлять отчёты об ошибках"
    override val reportsSubtitleAuto = "При сбое отчёт уйдёт в фоне, без лишних окон"
    override val reportsSubtitleManual = "При сбое появится окно с предложением отправить логи"
    override val trustedCard = "Доверенные устройства"
    override val trustedEmpty = "Пока пусто. Поставьте галочку «Всегда принимать» во входящей шторке."
    override val btnRevoke = "Отозвать"
    override val aboutCard = "О приложении"
    override val versionLabel = "Версия"
    override val appDescription = "Передача файлов и текста между телефонами напрямую."
    override val licenseLabel = "Лицензия"

    override val themesLabel = "Темы оформления"
    override val themesTitle = "Темы оформления"
    override val themesSubtitle = "Внешний вид и импорт .obp / .json"
    override val themesImport = "+ Установить (.OBP / .JSON)"
    override val themesActive = "Активна"
    override val themesDelete = "Удалить"
    override val themesTapToApply = "Нажмите на тему, чтобы применить"
    override fun themeImported(name: String) = "Тема «$name» установлена"
    override val themeImportFailed = "Не удалось установить тему"
    override val themeDeleted = "Тема удалена"
    override val themeDeleteFailed = "Не удалось удалить тему"
    override fun themeAuthorVersion(author: String, version: String) = "$author · v$version"

    override val pluginsLabel = "Плагины"
    override val pluginsTitle = "Плагины"
    override val pluginsSubtitle = "Скрипты и расширения"
    override val pluginsEmpty = "Плагины пока не установлены"
    override val pluginsImport = "+ Установить (.OBP)"
    override val pluginsDelete = "Удалить"
    override fun pluginImported(name: String) = "Плагин «$name» установлен"
    override val pluginImportFailed = "Не удалось установить плагин"
    override val pluginDeleted = "Плагин удалён"
    override val pluginDeleteFailed = "Не удалось удалить плагин"
    override fun pluginAuthorVersion(author: String, version: String) = "$author · v$version"

    override val nearbyIncomingDesc = "Телефон рядом хочет передать данные напрямую без роутера через Nearby / Wi-Fi Direct."
    override val btnTrustAlways = "Всегда принимать (Доверенное)"
    override val btnDecline = "Отклонить"
    override val btnAccept = "Принять"
    override val qrScanTitle = "Отсканируйте камерой телефона"
    override val qrError = "Не удалось построить QR-код"

    override val btnRefreshDevices = "Обновить список устройств"
    override val interfacesAuto = "Все интерфейсы"
    override val nearbyScan = "Nearby"
    override val updateCheckTitle = "Обновления"
    override val updateChecking = "Проверяю…"
    override val updateCheckAction = "Проверить"
    override val updateAvailableTitle = "Доступно обновление"
    override val updateDownload = "Скачать"
    override val updateLater = "Позже"
    override val updateClose = "Закрыть"
    override val updateUpToDate = "Установлена последняя версия"
    override val updateCheckFailed = "Не удалось проверить обновления"
    override val updateReleaseDate = "Дата выхода"
    override fun whatsNewTitle(version: String) = "Что нового в $version"
    override val whatsNewBody = "• Проверка обновлений и окно «Что нового»\n" +
            "• Кнопка обновления списка устройств и выбор сетевого интерфейса\n" +
            "• Отправка файлов и текста через системное меню «Поделиться»"

    override val sizeUnits = listOf("Б", "КБ", "МБ", "ГБ", "ТБ")
    override val speedSuffix = "/с"
    override fun summaryText(chars: Int) = "Текст • $chars симв."
    override fun summaryFiles(count: Int, size: String) = "${fileWord(count)} • $size"
    override fun summaryMixed(count: Int) = "Файлы ($count) + текст"

    override fun sentTo(name: String) = "Отправлено: $name"
    override val sendFailed = "Не удалось отправить"
    override val preparingRetry = "Подготовка соединения… попробуйте через секунду"
    override val preparingConnection = "Подготовка соединения…"
    override val addFilesFirst = "Сначала добавьте файлы или текст"
    override val transferAlreadyRunning = "Уже идёт передача"
    override val foldersWifiOnly = "Папки передаются только по Wi-Fi. Подключите телефоны к одной сети"
    override val foldersWifiOnlyShort = "Папки передаются только по Wi-Fi"
    override val connecting = "Подключение…"
    override val directConnection = "Прямое соединение…"
    override val nothingToSend = "Нечего отправлять"
    override val clipboardEmpty = "Буфер обмена пуст"
    override val noTrustedNearby = "Нет доверенного устройства рядом"

    override fun waitingConfirmation(name: String) = "Ждём подтверждения на $name…"
    override fun preparingFile(name: String) = "Подготовка $name"
    override fun sendingFile(name: String) = "Отправка $name"
    override val transferDone = "Готово"
    override val receiverDeclined = "Получатель отклонил передачу"
    override val deviceNotResponding = "Устройство не отвечает. Проверьте, что на нём установлена версия 0.1.2 и включена «Служба обнаружения»."
    override val transferError = "Ошибка передачи"

    override fun connectingTo(name: String) = "Соединяемся с $name…"
    override fun addedToTrusted(name: String) = "$name добавлено в доверенные"
    override val requestDeclined = "Запрос отклонён"
    override val declinedLabel = "Отклонено"
    override fun summaryTextShort(chars: Int) = "Текст, $chars симв."
    override fun textCopiedFrom(name: String) = "Текст от $name скопирован в буфер"
    override val nearbyFileSummary = "Файл по Nearby"
    override fun nearbyFileNotSaved(name: String) = "Файл от $name получен, но не сохранился"
    override fun nearbyFileSaved(name: String) = "Файл от $name сохранён в Download/OpenBridge"

    override val folderFallbackName = "Папка"
    override val portalDisabled = "Веб-портал выключен"
    override val deviceUntrusted = "Устройство больше не доверенное"
    override val deviceFallback = "устройство"
    override val fileFallback = "файл"
    override fun transferIndex(index: Int, total: Int) = "Передача $index из $total…"
    override val textItem = "Текст"
    override fun fileIncomplete(name: String) = "Файл $name пришёл не полностью"
    override fun fileSaveFailed(name: String) = "Не удалось сохранить $name"
    override val receiveFileFailed = "Не удалось принять файл"
    override val receiverDeclinedData = "получатель не принял данные"
    override val transferCancelled = "Передача отменена"
    override fun nearbyEvent(reason: String) = "Рядом: $reason"

    override fun logsSaved(path: String) = "Логи сохранены: $path"
    override val logsSaveFailed = "Не удалось отправить логи"
    override fun errorWith(type: String, message: String?) = "Ошибка: $type: ${message.orEmpty()}"
    override fun reportSaved(path: String) = "Отчёт сохранён: $path"
    override val reportSaveFailed = "Не удалось сохранить отчёт"
    override fun serverState(state: String) = "Сервер: $state"
    override val reportSent = "Отчёт о сбое отправлен разработчику"
    override val reportSendFailed = "Не удалось отправить отчёт о сбое"

    override fun incomingFrom(name: String) = "Приём от $name"
    override val incomingFromDevice = "Приём от устройства"
    override fun summaryFromClipboard(chars: Int) = "Текст из буфера • $chars симв."
    override fun summaryIncomingMixed(count: Int) = "Файлы ($count) и текст"
    override val transportWifi = "WI-FI"
    override val transportNearby = "РЯДОМ"
    override val wantsText = "Хочет отправить текст из буфера"
    override fun wantsFiles(count: Int) = "Хочет отправить ${fileWord(count)}"
    override val wantsMixed = "Хочет отправить файлы и текст"
    override val deviceNearby = "Устройство рядом"
    override val wantsPackageNearby = "Хочет отправить пакет рядом"
    override val radarTitle = "OpenBridge рядом"
    override fun radarFound(count: Int) = "Найдено устройств: $count"
    override val radarSearching = "Ищу устройства в сети…"
    override val btnStop = "Остановить"
    override val hide = "Скрыть"

    override val incomingTransferTitle = "ВХОДЯЩАЯ ПЕРЕДАЧА"
    override fun alwaysAcceptFrom(name: String) = "Всегда принимать от «$name»"
    override val trustHint = "Ключ устройства сохранится, следующие передачи — без подтверждения"
    override val incomingPromptHint = "Отправитель рядом. Подтвердите приём, чтобы начать."
    override fun clipboardSummary(chars: Int) = "БУФЕР ОБМЕНА · $chars СИМВ."
    override fun filesSummary(count: Int, size: String) = "${fileWord(count)} · $size"

    override val historyEmpty = "История пуста"
    override val historyEmptyHint = "Здесь появятся отправленные и принятые передачи"
    override val historyStatusOk = "ГОТОВО"
    override val historyStatusFailed = "ОШИБКА"
    override val historyStatusDeclined = "ОТКЛОНЕНО"
    override val historyStatusCancelled = "ОТМЕНЕНО"

    override val crashTitle = "В работе приложения произошел сбой"
    override fun crashBody(time: String) = "OpenBridge закрылся $time. Отчёт с техническими деталями поможет всё починить."
    override val crashSendLogs = "Отправить логи"
    override val btnClose = "Закрыть"

    override val senderFallback = "отправитель"
    override val tileSendClipboard = "Отправить буфер"
    override val developerOptionsTitle = "Для разработчиков"
    override val developerOptionsHint = "Техническая диагностика и логи"
    override val checkServer = "Проверить сервер"
    override val saveLogs = "Сохранить логи"
    override val restartServer = "Перезапустить сервер"
    override val statistics = "Статистика"
    override val showLogs = "Показать логи"
    override val hideSection = "Скрыть раздел"
    override val developerModeEnabled = "Режим разработчика включён"
    override val serverStatsTitle = "Статистика сервера"
    override val logsTitle = "Логи"
    override val logsEmpty = "Логи пусты"
    override val logsReading = "Читаю логи…"
    override val saveToFile = "Сохранить в файл"
    override val channelDiscoveryName = "Поиск устройств"
    override val channelDiscoveryDesc = "Работа в фоне: поиск устройств рядом и приём передач"
    override val channelIncomingName = "Входящие передачи"
    override val channelIncomingDesc = "Запросы на приём файлов и буфера обмена"
    override val channelTransfersName = "Передачи"
    override val unknownError = "Неизвестная ошибка"

    override val devBadge = "DEV"
    override val portalMissing = "Веб-интерфейс OpenBridge отсутствует в этой сборке."
    override val portalTokenLabel = "Токен"
    override val portalAccessDenied = "Доступ запрещён. Отсканируйте QR-код заново."

    override val nearbyUnavailable = "Передача поблизости недоступна"
    override val deviceNotFound = "Устройство не найдено поблизости"
    override val transferInterrupted = "Передача прервана"
    override val textTooLarge = "Текст слишком большой — отправьте его файлом"
    override val fileUnavailable = "Файл недоступен"
    override val receiverRejectedFile = "Получатель не принял файл"
    override val finishFailed = "Не удалось завершить файл"
    override val completeFailed = "Получатель не подтвердил передачу"

    override val statsEngine = "Движок"
    override val statsReady = "готов"
    override val statsStarting = "запуск"
    override val statsServer = "Сервер"
    override val statsSelfCheck = "Самопроверка"
    override val statsPorts = "Порты TLS: 53530, веб: 53531"
    override val statsPeers = "Устройств рядом"
    override val statsTrusted = "Доверенных"
    override val statsHistory = "Записей истории"
    override val statsLan = "LAN: UDP 53531"
    override val statsNearby = "Nearby"
    override val statsNearbyAvailable = "доступно"
    override val statsNearbyNone = "нет (Google Play Services не найден)"

    private fun fileWord(count: Int): String {
        val mod10 = count % 10
        val mod100 = count % 100
        val word = when {
            mod10 == 1 && mod100 != 11 -> "файл"
            mod10 in 2..4 && mod100 !in 12..14 -> "файла"
            else -> "файлов"
        }
        return "$count $word"
    }
}

object EnStrings : AppStrings {
    override val tabSend = "Send"
    override val tabHistory = "History"
    override val tabSettings = "Settings"

    override val statusPreparing = "Preparing connection…"
    override fun statusPeersCount(count: Int) = "Nearby devices: $count"
    override val statusWaitingPeers = "Looking for nearby devices"
    override val btnQr = "QR"
    override val btnFiles = "Files"
    override val btnPhotos = "Photos"
    override val btnFolder = "Folder"
    override val btnText = "Text"
    override val sendPackageTitle = "Send Package"
    override val sendPackageEmpty = "Add files, photos, folders, or text — you can select recipient later."
    override val btnClear = "Clear"
    override val btnRemove = "Remove"
    override val btnCopy = "Copy"
    override val btnCopied = "Copied"
    override val devicesNearby = "Nearby Devices"
    override val noDevicesYet = "No devices found yet"
    override val noDevicesHint = "Open OpenBridge on the nearby device. " +
            "A shared Wi-Fi network is not required: devices connect directly via Google Nearby."
    override val btnSend = "Send"
    override val peerNearbyDirect = "Nearby • direct"
    override val peerSearching = "searching…"
    override fun transferringTo(name: String) = "Transferring: $name"
    override fun receivingFrom(name: String) = "Receiving: $name"
    override val textDialogTitle = "Text to recipient clipboard"
    override val textDialogPlaceholder = "Link, note, password…"
    override val btnAdd = "Add"
    override val btnCancel = "Cancel"

    override val nfcTitle = "Hold devices together"
    override val nfcHoldToSend = "Hold your phone here to send"
    override val nfcSent = "Sent!"
    override val nfcReceiving = "Receiving the package…"
    override val nfcReceived = "Done"
    override fun nfcReceivedCount(count: Int) = "Files received: $count"
    override val nfcReceiveFailed = "Could not receive the package. Touch the phones together again"
    override fun nfcConnecting(name: String) = "Connecting to $name…"
    override val nfcSending = "Sending the package…"
    override val nfcSendFailed = "Could not send the package. Touch the phones together again"
    override val nfcNoNearbyPeer = "Sender not found nearby. Make sure Bluetooth is on for both phones"
    override val nfcNoNearbyPeerRetry = "Sender not found nearby. Touch the phones together again"
    override val nfcNearbyUnavailable = "Nearby transfer is unavailable: Google Play Services is missing"
    override val nfcNothingToReceive = "The tag has no package — update OpenBridge on both phones"
    override val nfcEmptyPackage = "The sender's package is still empty"
    override val nfcTextCopied = "Text copied to clipboard"
    override val nfcNotAvailable = "NFC is not supported or disabled on this device"
    override val nfcNeedItems = "Add files, photos or text to the package first"
    override val nfcHide = "Hide NFC panel"
    override val nfcPullHint = "Pull down for NFC"
    override val nfcSwipeUpHint = "Swipe up to hide"

    override val settingsTitle = "Settings"
    override val generalCard = "General"
    override val networkCard = "Network"
    override val otherCard = "Other"
    override val deviceCard = "Device"
    override val deviceNameLabel = "Network Name"
    override val btnChange = "Change"
    override val renameDialogTitle = "Device Name"
    override val btnSave = "Save"
    override val themeCard = "Appearance"
    override val themeLabel = "Theme"
    override val themeDark = "Black"
    override val themeLight = "Light"
    override val themeSystem = "System (default)"
    override val languageCard = "Language"
    override val languageLabel = "Interface Language"
    override val langSystem = "System (Default)"
    override val langEn = "English"
    override val langRu = "Русский"
    override val serviceCard = "Background Service"
    override val serviceTitle = "Discovery Service"
    override val serviceSubtitle = "Receive transfers even when the app is in background"
    override val overlayTitle = "Display over other apps"
    override val overlaySubtitleAllowed = "Allowed"
    override val overlaySubtitleNeeded = "Required to show incoming request over other apps"
    override val btnConfigure = "Settings"
    override val btnAllow = "Allow"
    override val batteryTitle = "Disable battery optimization"
    override val batterySubtitleAllowed = "Allowed"
    override val batterySubtitleNeeded = "Prevents Android from killing transfer service in background"
    override val btnOpen = "Open"
    override val notificationsTitle = "Notifications"
    override val notificationsSubtitle = "Transfer requests and progress"
    override val receiveCard = "Receiving"
    override val autoAcceptTitle = "Auto-accept from trusted"
    override val autoAcceptSubtitle = "Silent background transfer without confirmation sheet"
    override val reportsCard = "Error Reports"
    override val reportsTitle = "Automatically send error reports"
    override val reportsSubtitleAuto = "Crash reports sent silently in background"
    override val reportsSubtitleManual = "Prompt with log report on next launch"
    override val trustedCard = "Trusted Devices"
    override val trustedEmpty = "No trusted devices yet. Tap 'Always accept' on incoming transfer."
    override val btnRevoke = "Revoke"
    override val aboutCard = "About"
    override val versionLabel = "Version"
    override val appDescription = "Direct file and text sharing between phones."
    override val licenseLabel = "License"

    override val themesLabel = "Themes"
    override val themesTitle = "Themes"
    override val themesSubtitle = "Appearance & .obp / .json import"
    override val themesImport = "+ Import theme (.OBP / .JSON)"
    override val themesActive = "Active"
    override val themesDelete = "Delete"
    override val themesTapToApply = "Tap a theme to apply it"
    override fun themeImported(name: String) = "Theme “$name” installed"
    override val themeImportFailed = "Could not import theme"
    override val themeDeleted = "Theme removed"
    override val themeDeleteFailed = "Could not remove theme"
    override fun themeAuthorVersion(author: String, version: String) = "$author · v$version"

    override val pluginsLabel = "Plugins"
    override val pluginsTitle = "Plugins"
    override val pluginsSubtitle = "Scripts & extensions"
    override val pluginsEmpty = "No plugins installed yet"
    override val pluginsImport = "+ Import plugin (.OBP)"
    override val pluginsDelete = "Delete"
    override fun pluginImported(name: String) = "Plugin “$name” installed"
    override val pluginImportFailed = "Could not import plugin"
    override val pluginDeleted = "Plugin removed"
    override val pluginDeleteFailed = "Could not remove plugin"
    override fun pluginAuthorVersion(author: String, version: String) = "$author · v$version"

    override val nearbyIncomingDesc = "Nearby device wants to transfer data directly without a router via Nearby / Wi-Fi Direct."
    override val btnTrustAlways = "Always accept (Trusted)"
    override val btnDecline = "Decline"
    override val btnAccept = "Accept"
    override val qrScanTitle = "Scan with phone camera"
    override val qrError = "Failed to generate QR code"

    override val btnRefreshDevices = "Refresh device list"
    override val interfacesAuto = "All interfaces"
    override val nearbyScan = "Nearby"
    override val updateCheckTitle = "Updates"
    override val updateChecking = "Checking…"
    override val updateCheckAction = "Check"
    override val updateAvailableTitle = "Update available"
    override val updateDownload = "Download"
    override val updateLater = "Later"
    override val updateClose = "Close"
    override val updateUpToDate = "You have the latest version"
    override val updateCheckFailed = "Could not check for updates"
    override val updateReleaseDate = "Released"
    override fun whatsNewTitle(version: String) = "What's new in $version"
    override val whatsNewBody = "• Update checker and \"What's New\" dialog\n" +
            "• Device list refresh with network interface picker\n" +
            "• Share files and text through the Android share sheet"

    override val sizeUnits = listOf("B", "KB", "MB", "GB", "TB")
    override val speedSuffix = "/s"
    override fun summaryText(chars: Int) = "Text • $chars chars"
    override fun summaryFiles(count: Int, size: String) = "${fileWord(count)} • $size"
    override fun summaryMixed(count: Int) = "Files ($count) + text"

    override fun sentTo(name: String) = "Sent to $name"
    override val sendFailed = "Could not send"
    override val preparingRetry = "Preparing the connection… try again in a second"
    override val preparingConnection = "Preparing the connection…"
    override val addFilesFirst = "Add files or text first"
    override val transferAlreadyRunning = "A transfer is already running"
    override val foldersWifiOnly = "Folders are sent over Wi-Fi only. Connect both phones to the same network"
    override val foldersWifiOnlyShort = "Folders are sent over Wi-Fi only"
    override val connecting = "Connecting…"
    override val directConnection = "Direct connection…"
    override val nothingToSend = "Nothing to send"
    override val clipboardEmpty = "Clipboard is empty"
    override val noTrustedNearby = "No trusted device nearby"

    override fun waitingConfirmation(name: String) = "Waiting for confirmation on $name…"
    override fun preparingFile(name: String) = "Preparing $name"
    override fun sendingFile(name: String) = "Sending $name"
    override val transferDone = "Done"
    override val receiverDeclined = "The receiver declined the transfer"
    override val deviceNotResponding = "The device is not responding. Make sure it runs version 0.1.2 or newer with the discovery service enabled."
    override val transferError = "Transfer error"

    override fun connectingTo(name: String) = "Connecting to $name…"
    override fun addedToTrusted(name: String) = "$name added to trusted devices"
    override val requestDeclined = "Request declined"
    override val declinedLabel = "Declined"
    override fun summaryTextShort(chars: Int) = "Text, $chars chars"
    override fun textCopiedFrom(name: String) = "Text from $name copied to the clipboard"
    override val nearbyFileSummary = "File via Nearby"
    override fun nearbyFileNotSaved(name: String) = "File from $name was received but not saved"
    override fun nearbyFileSaved(name: String) = "File from $name saved to Download/OpenBridge"

    override val folderFallbackName = "Folder"
    override val portalDisabled = "Web portal is off"
    override val deviceUntrusted = "Device is no longer trusted"
    override val deviceFallback = "device"
    override val fileFallback = "file"
    override fun transferIndex(index: Int, total: Int) = "Transfer $index of $total…"
    override val textItem = "Text"
    override fun fileIncomplete(name: String) = "File $name arrived incomplete"
    override fun fileSaveFailed(name: String) = "Could not save $name"
    override val receiveFileFailed = "Could not receive the file"
    override val receiverDeclinedData = "the receiver declined the data"
    override val transferCancelled = "Transfer cancelled"
    override fun nearbyEvent(reason: String) = "Nearby: $reason"

    override fun logsSaved(path: String) = "Logs saved: $path"
    override val logsSaveFailed = "Could not send logs"
    override fun errorWith(type: String, message: String?) = "Error: $type: ${message.orEmpty()}"
    override fun reportSaved(path: String) = "Report saved: $path"
    override val reportSaveFailed = "Could not save the report"
    override fun serverState(state: String) = "Server: $state"
    override val reportSent = "Crash report sent to the developer"
    override val reportSendFailed = "Could not send the crash report"

    override fun incomingFrom(name: String) = "Receiving from $name"
    override val incomingFromDevice = "Receiving from a device"
    override fun summaryFromClipboard(chars: Int) = "Text from clipboard • $chars chars"
    override fun summaryIncomingMixed(count: Int) = "Files ($count) and text"
    override val transportWifi = "WI-FI"
    override val transportNearby = "NEARBY"
    override val wantsText = "Wants to send text from the clipboard"
    override fun wantsFiles(count: Int) = "Wants to send ${fileWord(count)}"
    override val wantsMixed = "Wants to send files and text"
    override val deviceNearby = "Nearby device"
    override val wantsPackageNearby = "Wants to send a package nearby"
    override val radarTitle = "OpenBridge nearby"
    override fun radarFound(count: Int) = "Devices found: $count"
    override val radarSearching = "Looking for devices on the network…"
    override val btnStop = "Stop"
    override val hide = "Hide"

    override val incomingTransferTitle = "INCOMING TRANSFER"
    override fun alwaysAcceptFrom(name: String) = "Always accept from \"$name\""
    override val trustHint = "The device key will be saved; future transfers skip confirmation"
    override val incomingPromptHint = "The sender is nearby. Confirm to start receiving."
    override fun clipboardSummary(chars: Int) = "CLIPBOARD · $chars CHARS"
    override fun filesSummary(count: Int, size: String) = "${fileWord(count)} · $size"

    override val historyEmpty = "History is empty"
    override val historyEmptyHint = "Sent and received transfers will appear here"
    override val historyStatusOk = "DONE"
    override val historyStatusFailed = "FAILED"
    override val historyStatusDeclined = "DECLINED"
    override val historyStatusCancelled = "CANCELLED"

    override val crashTitle = "The app crashed"
    override fun crashBody(time: String) = "OpenBridge closed at $time. A report with technical details will help fix it."
    override val crashSendLogs = "Send logs"
    override val btnClose = "Close"

    override val senderFallback = "sender"
    override val tileSendClipboard = "Send clipboard"
    override val developerOptionsTitle = "Developer Options"
    override val developerOptionsHint = "Technical diagnostics & logs"
    override val checkServer = "Check server"
    override val saveLogs = "Save logs"
    override val restartServer = "Restart server"
    override val statistics = "Statistics"
    override val showLogs = "Show logs"
    override val hideSection = "Hide section"
    override val developerModeEnabled = "Developer mode enabled"
    override val serverStatsTitle = "Server Stats"
    override val logsTitle = "Logs"
    override val logsEmpty = "Logs are empty"
    override val logsReading = "Reading logs…"
    override val saveToFile = "Save to file"
    override val channelDiscoveryName = "Device discovery"
    override val channelDiscoveryDesc = "Runs in the background: finds nearby devices and receives transfers"
    override val channelIncomingName = "Incoming transfers"
    override val channelIncomingDesc = "Requests to receive files and clipboard text"
    override val channelTransfersName = "Transfers"
    override val unknownError = "Unknown error"

    override val devBadge = "DEV"
    override val portalMissing = "The OpenBridge web interface is missing from this build."
    override val portalTokenLabel = "Token"
    override val portalAccessDenied = "Access denied. Scan the QR code again."

    override val nearbyUnavailable = "Nearby transfer is unavailable"
    override val deviceNotFound = "Device not found nearby"
    override val transferInterrupted = "Transfer interrupted"
    override val textTooLarge = "Text is too large — send it as a file"
    override val fileUnavailable = "File unavailable"
    override val receiverRejectedFile = "The receiver rejected the file"
    override val finishFailed = "Could not finish the file"
    override val completeFailed = "The receiver did not confirm the transfer"

    override val statsEngine = "Engine"
    override val statsReady = "ready"
    override val statsStarting = "starting"
    override val statsServer = "Server"
    override val statsSelfCheck = "Self-check"
    override val statsPorts = "TLS port: 53530, web: 53531"
    override val statsPeers = "Peers nearby"
    override val statsTrusted = "Trusted"
    override val statsHistory = "History entries"
    override val statsLan = "LAN: UDP 53531"
    override val statsNearby = "Nearby"
    override val statsNearbyAvailable = "available"
    override val statsNearbyNone = "none (Google Play Services missing)"

    private fun fileWord(count: Int): String =
        if (count == 1) "1 file" else "$count files"
}

fun resolveStrings(languageCode: String): AppStrings {
    return when (languageCode.lowercase()) {
        "en" -> EnStrings
        "ru" -> RuStrings
        else -> {
            val sysLang = Locale.getDefault().language
            if (sysLang.startsWith("ru")) RuStrings else EnStrings
        }
    }
}
