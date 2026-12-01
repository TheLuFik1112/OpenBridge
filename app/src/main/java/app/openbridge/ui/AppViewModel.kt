package app.openbridge.ui

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import app.openbridge.OpenBridgeApp
import app.openbridge.core.APP_VERSION
import app.openbridge.core.Diag
import app.openbridge.core.HistoryEntry
import app.openbridge.core.LocalInterface
import app.openbridge.core.NetInterfaces
import app.openbridge.core.PendingCrash
import app.openbridge.core.QueueItem
import app.openbridge.core.TransferProgress
import app.openbridge.core.TrustedPeer
import app.openbridge.data.DiscoveredPeer
import app.openbridge.discovery.NearbyProgress
import app.openbridge.discovery.NearbyRequest
import app.openbridge.domain.AppSettings
import app.openbridge.domain.EngineController
import app.openbridge.domain.NearbySession
import app.openbridge.domain.NfcSession
import app.openbridge.domain.NfcState
import app.openbridge.domain.PackageQueue
import app.openbridge.domain.ReleaseInfo
import app.openbridge.domain.SendState
import app.openbridge.domain.TransferSender
import app.openbridge.domain.UpdateChecker
import app.openbridge.text.AppLocale
import app.openbridge.plugins.PluginUiRegistry
import app.openbridge.plugins.ScriptPlugin
import app.openbridge.text.AppStrings
import app.openbridge.theme.BuiltInThemes
import app.openbridge.theme.ThemeConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val openBridgeApp = application as OpenBridgeApp
    private val graph get() = openBridgeApp.graph
    private val context: Context get() = getApplication()

    private val messages = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = messages.asStateFlow()

    val sending = MutableStateFlow<SendState?>(null)
    val transfer: StateFlow<TransferProgress> = graph.monitor.state
    val strings: StateFlow<AppStrings> = AppLocale.stringsFlow

    private val _availableUpdate = MutableStateFlow<ReleaseInfo?>(null)
    val availableUpdate: StateFlow<ReleaseInfo?> = _availableUpdate.asStateFlow()

    private val _whatsNew = MutableStateFlow<ReleaseInfo?>(null)
    val whatsNew: StateFlow<ReleaseInfo?> = _whatsNew.asStateFlow()

    private val _updateChecking = MutableStateFlow(false)
    val updateChecking: StateFlow<Boolean> = _updateChecking.asStateFlow()

    val localInterfaces = MutableStateFlow<List<LocalInterface>>(emptyList())
    private val _preferredInterface = MutableStateFlow<String?>(null)
    val preferredInterface: StateFlow<String?> = _preferredInterface.asStateFlow()

    private val _sendTabRequest = MutableStateFlow(0L)
    val sendTabRequest: StateFlow<Long> = _sendTabRequest.asStateFlow()

    private val engineReady = MutableStateFlow(false)
    private val nearbyEnabledState = MutableStateFlow(false)

    val peers = MutableStateFlow<List<DiscoveredPeer>>(emptyList())
    val trusted = MutableStateFlow<List<TrustedPeer>>(emptyList())
    val trustedIds = MutableStateFlow<Set<String>>(emptySet())
    val history = MutableStateFlow<List<HistoryEntry>>(emptyList())

    private val settings = AppSettings(graph, viewModelScope)
    private val packages = PackageQueue(context, graph, viewModelScope, settings, messages)
    private val nearbySession = NearbySession(context, graph, viewModelScope, messages)
    private val nfc = NfcSession(context, graph, viewModelScope, packages, strings, messages)

    private val sender = TransferSender(
        context = context,
        graph = graph,
        scope = viewModelScope,
        queue = packages,
        peers = peers,
        trustedIds = trustedIds,
        engineReady = { engineReady.value },
        sending = sending,
        progress = nearbySession.progress,
        messages = messages,
    )

    private val engine = EngineController(
        app = application,
        graph = graph,
        scope = viewModelScope,
        settings = settings,
        messages = messages,
        ready = engineReady,
        nearbyEnabled = nearbyEnabledState,
        nearbyItems = { packages.nearbyItems() },
        onWarm = ::bindRepositories,
    )

    init {
        Diag.log("viewmodel", "init")

        viewModelScope.launch(Dispatchers.IO) {
            nearbySession.progress.collect { progress ->
                if (progress != null) nfc.onNearbyProgress(progress.fraction)
            }
        }

        viewModelScope.launch(Dispatchers.IO) {
            localInterfaces.value = NetInterfaces.list()
            showWhatsNewIfNeeded()
            checkForUpdatesSilently()
        }
    }

    val discoveryRefreshing: StateFlow<Boolean> = engine.discoveryRefreshing

    val isEngineReady: StateFlow<Boolean> = engineReady
    val engineError: StateFlow<String?> = engine.error
    val serverState: StateFlow<String> = engine.serverState
    val lastSelfCheck: StateFlow<String> = engine.lastSelfCheck
    val crash: StateFlow<PendingCrash?> = engine.crash

    val nearbyEnabled: StateFlow<Boolean> = nearbyEnabledState
    val nearbyIncoming: StateFlow<NearbyRequest?> = nearbySession.incoming
    val nearbyProgress: StateFlow<NearbyProgress?> = nearbySession.progress

    val deviceName: StateFlow<String> = settings.deviceName.asStateFlow()
    val serviceEnabled: StateFlow<Boolean> = settings.serviceEnabled.asStateFlow()
    val autoAccept: StateFlow<Boolean> = settings.autoAccept.asStateFlow()
    val portalEnabled: StateFlow<Boolean> = settings.portalEnabled.asStateFlow()
    val developerMode: StateFlow<Boolean> = settings.developerMode.asStateFlow()
    val autoSendReports: StateFlow<Boolean> = settings.autoSendReports.asStateFlow()
    val appLanguage: StateFlow<String> = settings.appLanguage.asStateFlow()
    val themeMode: StateFlow<String> = settings.themeMode.asStateFlow()

    private val installedThemes = MutableStateFlow(graph.plugins.builtInThemes())
    val themes: StateFlow<List<ThemeConfig>> = installedThemes.asStateFlow()

    private val activeThemeState = MutableStateFlow(
        BuiltInThemes.byId(graph.settings.themePluginId.value) ?: BuiltInThemes.DefaultFlat,
    )
    val activeTheme: StateFlow<ThemeConfig> = activeThemeState.asStateFlow()

    private val themePluginState = MutableStateFlow(graph.settings.themePluginId.value)
    val themePluginId: StateFlow<String> = themePluginState.asStateFlow()

    private val installedScriptPlugins = MutableStateFlow<List<ScriptPlugin>>(emptyList())
    val scriptPlugins: StateFlow<List<ScriptPlugin>> = installedScriptPlugins.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            val list = graph.plugins.loadInstalledThemes()
            installedThemes.value = list
            applyTheme(list, settings.themePluginId.value)
        }
        viewModelScope.launch(Dispatchers.IO) {
            installedScriptPlugins.value = graph.scripts.loadInstalled()
        }
    }

    val queue: StateFlow<List<QueueItem>> = packages.items.asStateFlow()
    val portalUrl: StateFlow<String?> = packages.portalUrl.asStateFlow()

    val nfcSheetOpen: StateFlow<Boolean> = nfc.isOpen
    val nfcState: StateFlow<NfcState> = nfc.state

    private var pluginsInitialized = false

    fun startEngine() {
        engine.start()
        if (!pluginsInitialized) {
            pluginsInitialized = true
            graph.pluginEngine.onInit()
        }
    }

    fun onPluginButtonClick(buttonId: String, pluginId: String?) {
        graph.pluginEngine.onButtonClick(buttonId, pluginId)
    }

    private fun bindRepositories() {
        val peersRepo = graph.peers
        val historyRepo = graph.history
        viewModelScope.launch(Dispatchers.IO) {
            peersRepo.discovered.collect { peers.value = it }
        }
        viewModelScope.launch(Dispatchers.IO) {
            peersRepo.trusted.collect { list ->
                trusted.value = list
                trustedIds.value = list.filterNot { it.revoked }.map { it.id }.toSet()
            }
        }
        viewModelScope.launch(Dispatchers.IO) {
            historyRepo.entries.collect { history.value = it }
        }
        nearbySession.attach()
        nfc.attach()
    }

    fun consumeMessage() {
        messages.value = null
    }

    fun dismissCrash() = engine.dismissCrash()

    fun sendCrash() = engine.sendCrash()

    fun acceptNearby() = nearbySession.accept()

    fun trustNearby() = nearbySession.trust()

    fun declineNearby() = nearbySession.decline()

    fun dismissNearbyProgress() = nearbySession.dismissProgress()

    fun openNfcSheet() = nfc.openSheet()

    fun closeNfcSheet() = nfc.close()

    fun handleNfcReceived(raw: String) = nfc.handleReceived(raw)

    fun addUris(uris: List<Uri>) = packages.addUris(uris)

    fun addFolder(uri: Uri) = packages.addFolder(uri)

    fun addText(text: String) = packages.addText(text)

    fun removeItem(id: String) = packages.removeItem(id)

    fun clearQueue() = packages.clear()

    fun sendTo(peer: DiscoveredPeer) = sender.sendTo(peer)

    fun cancelSend() = sender.cancelSend()

    fun sendClipboardNow() = sender.sendClipboardNow()

    fun ensurePortalUrl(onReady: (String) -> Unit) = packages.ensurePortalUrl(onReady)

    fun setDeviceName(name: String) = settings.setDeviceName(name)

    fun setServiceEnabled(enabled: Boolean) = engine.setServiceEnabled(enabled)

    fun setAutoAccept(enabled: Boolean) = settings.setAutoAccept(enabled)

    fun setPortalEnabled(enabled: Boolean) = packages.setPortalEnabled(enabled)

    fun revoke(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            graph.peers.revoke(id)
            messages.value = AppLocale.strings.deviceUntrusted
        }
    }

    fun setAppLanguage(lang: String) {
        settings.setAppLanguage(lang)
    }

    fun setThemeMode(mode: String) {
        settings.setThemeMode(mode)
    }

    fun setThemePlugin(id: String) {
        val theme = installedThemes.value.firstOrNull { it.id == id } ?: return
        activeThemeState.value = theme
        themePluginState.value = theme.id
        settings.setThemePluginId(theme.id)
    }

    fun importTheme(uri: Uri) {
        viewModelScope.launch(Dispatchers.IO) {
            val s = strings.value
            graph.plugins.importThemeFromUri(uri)
                .onSuccess { theme ->
                    val list = graph.plugins.loadInstalledThemes()
                    installedThemes.value = list
                    if (themePluginState.value == theme.id) {
                        list.firstOrNull { it.id == theme.id }?.let {
                            activeThemeState.value = it
                        }
                    }
                    messages.value = s.themeImported(theme.name)
                }
                .onFailure {
                    messages.value = s.themeImportFailed
                }
        }
    }

    fun deleteTheme(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val s = strings.value
            if (graph.plugins.deleteTheme(id)) {
                val list = graph.plugins.loadInstalledThemes()
                installedThemes.value = list
                if (themePluginState.value == id) {
                    applyTheme(list, BuiltInThemes.DEFAULT_ID)
                }
                messages.value = s.themeDeleted
            } else {
                messages.value = s.themeDeleteFailed
            }
        }
    }

    fun importScriptPlugin(uri: Uri) {
        viewModelScope.launch(Dispatchers.IO) {
            val s = strings.value
            graph.scripts.importFromUri(uri)
                .onSuccess { plugin ->
                    installedScriptPlugins.value = graph.scripts.loadInstalled()
                    graph.pluginEngine.onInitPlugin(plugin.manifest.id)
                    messages.value = s.pluginImported(plugin.manifest.name)
                }
                .onFailure {
                    messages.value = s.pluginImportFailed
                }
        }
    }

    fun setScriptPluginEnabled(id: String, enabled: Boolean) {
        viewModelScope.launch {
            val list = withContext(Dispatchers.IO) {
                graph.scripts.setEnabled(id, enabled)
                graph.scripts.loadInstalled()
            }
            installedScriptPlugins.value = list
            if (enabled) {
                graph.pluginEngine.onInitPlugin(id)
            } else {
                PluginUiRegistry.clearPlugin(id)
            }
        }
    }

    fun deleteScriptPlugin(id: String) {
        viewModelScope.launch {
            val s = strings.value
            val removed = withContext(Dispatchers.IO) { graph.scripts.deletePlugin(id) }
            if (removed) {
                PluginUiRegistry.clearPlugin(id)
                installedScriptPlugins.value = graph.scripts.loadInstalled()
                messages.value = s.pluginDeleted
            } else {
                messages.value = s.pluginDeleteFailed
            }
        }
    }

    private fun applyTheme(list: List<ThemeConfig>, id: String) {
        val theme = list.firstOrNull { it.id == id } ?: BuiltInThemes.DefaultFlat
        activeThemeState.value = theme
        themePluginState.value = theme.id
        if (theme.id != id) settings.setThemePluginId(theme.id)
    }

    fun setDeveloperMode(enabled: Boolean) = settings.setDeveloperMode(enabled)

    fun setAutoSendReports(enabled: Boolean) = settings.setAutoSendReports(enabled)

    fun checkServer() = engine.checkServer()

    fun saveLogs() = engine.saveLogs()

    fun restartServer() = engine.restartServer()

    fun restartDiscovery() = engine.restartDiscovery()

    fun logsFlow() = engine.logsFlow()

    fun selectInterface(address: String?) {
        viewModelScope.launch(Dispatchers.IO) {
            val list = NetInterfaces.list()
            localInterfaces.value = list
            val requested = address?.takeIf { it.isNotBlank() }
            val next = requested?.takeIf { target -> list.any { it.address == target } }
            _preferredInterface.value = next
            engine.refreshDiscovery(next)
        }
    }

    fun refreshNearby() {
        viewModelScope.launch(Dispatchers.IO) {
            localInterfaces.value = NetInterfaces.list()
            engine.refreshNearby()
        }
    }

    fun checkForUpdates() {
        if (_updateChecking.value) return
        viewModelScope.launch(Dispatchers.IO) {
            _updateChecking.value = true
            val release = UpdateChecker.latest()
            _updateChecking.value = false
            val s = strings.value
            when {
                release == null -> messages.value = s.updateCheckFailed
                UpdateChecker.isNewer(release.version, APP_VERSION) -> _availableUpdate.value = release
                else -> messages.value = s.updateUpToDate
            }
        }
    }

    fun dismissUpdate() {
        _availableUpdate.value = null
    }

    fun dismissWhatsNew() {
        _whatsNew.value = null
    }

    fun requestSendTab() {
        _sendTabRequest.value = System.currentTimeMillis()
    }

    private fun checkForUpdatesSilently() {
        val release = UpdateChecker.latest() ?: return
        if (!UpdateChecker.isNewer(release.version, APP_VERSION)) return
        _availableUpdate.value = release
    }

    private fun showWhatsNewIfNeeded() {
        val stored = graph.settings.lastSeenVersion.value
        if (stored.isBlank()) {
            graph.settings.setLastSeenVersion(APP_VERSION)
            return
        }
        if (stored == APP_VERSION) return
        graph.settings.setLastSeenVersion(APP_VERSION)
        _whatsNew.value = ReleaseInfo(
            version = APP_VERSION,
            name = APP_VERSION,
            notes = "",
            publishedAt = "",
            pageUrl = UpdateChecker.RELEASES_PAGE,
            apkUrl = null,
        )
        viewModelScope.launch(Dispatchers.IO) {
            val release = UpdateChecker.forVersion(APP_VERSION) ?: return@launch
            if (release.notes.isBlank()) return@launch
            if (_whatsNew.value?.version != APP_VERSION) return@launch
            _whatsNew.value = release.copy(version = APP_VERSION, apkUrl = null)
        }
    }

    fun serverStats(): String {
        val s = strings.value
        return buildString {
            appendLine("${s.statsEngine}: ${if (engineReady.value) s.statsReady else s.statsStarting}")
            appendLine("${s.statsServer}: ${serverState.value}")
            appendLine("${s.statsSelfCheck}: ${lastSelfCheck.value}")
            appendLine(s.statsPorts)
            appendLine("${s.statsPeers}: ${peers.value.size}")
            appendLine("${s.statsTrusted}: ${trusted.value.count { !it.revoked }}")
            appendLine("${s.statsHistory}: ${history.value.size}")
            appendLine(s.statsLan)
            append("${s.statsNearby}: ${if (nearbyEnabledState.value) s.statsNearbyAvailable else s.statsNearbyNone}")
        }
    }
}
