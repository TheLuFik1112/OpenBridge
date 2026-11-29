package app.openbridge.ui

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.openbridge.core.APP_VERSION
import app.openbridge.plugins.PluginUiRegistry
import app.openbridge.text.AppStrings
import app.openbridge.util.hasOverlayPermission
import app.openbridge.util.isIgnoringBatteryOptimizations
import app.openbridge.util.openAppNotificationSettings
import app.openbridge.util.requestIgnoreBatteryOptimizations
import app.openbridge.util.requestOverlayPermission

private const val SCREEN_SETTINGS = 0
private const val SCREEN_THEMES = 1
private const val SCREEN_PLUGINS = 2

@Composable
fun SettingsScreen(viewModel: AppViewModel) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    val deviceName by viewModel.deviceName.collectAsState()
    val trusted by viewModel.trusted.collectAsState()
    val themeMode by viewModel.themeMode.collectAsState()
    val appLanguage by viewModel.appLanguage.collectAsState()
    val serviceEnabled by viewModel.serviceEnabled.collectAsState()
    val autoAccept by viewModel.autoAccept.collectAsState()
    val developerMode by viewModel.developerMode.collectAsState()
    val updateChecking by viewModel.updateChecking.collectAsState()

    var renameOpen by rememberSaveable { mutableStateOf(false) }
    var langOpen by rememberSaveable { mutableStateOf(false) }
    var themeOpen by rememberSaveable { mutableStateOf(false) }
    var themesOpen by rememberSaveable { mutableStateOf(false) }
    var pluginsOpen by rememberSaveable { mutableStateOf(false) }
    var statsOpen by rememberSaveable { mutableStateOf(false) }
    var logsOpen by rememberSaveable { mutableStateOf(false) }
    var overlayGranted by remember { mutableStateOf(hasOverlayPermission(context)) }
    var batteryOk by remember { mutableStateOf(isIgnoringBatteryOptimizations(context)) }

    var taps by rememberSaveable { mutableStateOf(0) }
    var lastTapAt by remember { mutableLongStateOf(0L) }

    val screen = when {
        themesOpen -> SCREEN_THEMES
        pluginsOpen -> SCREEN_PLUGINS
        else -> SCREEN_SETTINGS
    }

    AnimatedContent(
        targetState = screen,
        transitionSpec = {
            val forward = targetState > initialState
            val duration = 240
            val easing = FastOutSlowInEasing
            val enter: (Int) -> Int = if (forward) { w -> w / 4 } else { w -> -w / 6 }
            val exit: (Int) -> Int = if (forward) { w -> -w / 6 } else { w -> w / 4 }
            (slideInHorizontally(tween(duration, easing = easing)) { enter(it) } +
                fadeIn(tween(duration, easing = easing))) togetherWith
                (slideOutHorizontally(tween(duration, easing = easing)) { exit(it) } +
                    fadeOut(tween(duration, easing = easing)))
        },
        label = "settingsScreens",
    ) { current ->
        when (current) {
            SCREEN_THEMES -> ThemesScreen(
                viewModel = viewModel,
                onBack = { themesOpen = false },
            )

            SCREEN_PLUGINS -> PluginsScreen(
                viewModel = viewModel,
                onBack = { pluginsOpen = false },
            )

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    item(key = "general") {
                        SettingsCard(strings.generalCard) {
                            ValueRow(
                                title = strings.themeLabel,
                                value = when (themeMode) {
                                    THEME_LIGHT -> strings.themeLight
                                    THEME_SYSTEM -> strings.themeSystem
                                    else -> strings.themeDark
                                },
                                action = strings.btnChange,
                                onClick = { themeOpen = true },
                            )
                            RowDivider()
                            ValueRow(
                                title = strings.languageLabel,
                                value = when (appLanguage) {
                                    "en" -> strings.langEn
                                    "ru" -> strings.langRu
                                    else -> strings.langSystem
                                },
                                action = strings.btnChange,
                                onClick = { langOpen = true },
                            )
                            RowDivider()
                            ValueRow(
                                title = strings.themesLabel,
                                value = strings.themesSubtitle,
                                action = strings.btnOpen,
                                onClick = { themesOpen = true },
                                buttonId = "settings_themes",
                            )
                            RowDivider()
                            ValueRow(
                                title = strings.pluginsLabel,
                                value = strings.pluginsSubtitle,
                                action = strings.btnOpen,
                                onClick = { pluginsOpen = true },
                                buttonId = "settings_plugins",
                            )
                        }
                    }

                    item(key = "receive") {
                        SettingsCard(strings.receiveCard) {
                            SwitchRow(
                                title = strings.autoAcceptTitle,
                                subtitle = strings.autoAcceptSubtitle,
                                checked = autoAccept,
                                onCheckedChange = viewModel::setAutoAccept,
                            )
                            RowDivider()
                            GroupLabel(strings.trustedCard)
                            if (trusted.none { !it.revoked }) {
                                Text(
                                    strings.trustedEmpty,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            } else {
                                trusted.filterNot { it.revoked }.forEach { peer ->
                                    Row(
                                        Modifier.fillMaxWidth().padding(vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Icon(
                                            Icons.Rounded.Shield,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(20.dp),
                                        )
                                        Spacer(Modifier.width(10.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(peer.name, style = MaterialTheme.typography.bodyMedium)
                                            Text(
                                                peer.fingerprint.take(16),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                        IconButton(onClick = { viewModel.revoke(peer.id) }) {
                                            Icon(Icons.Rounded.Delete, contentDescription = strings.btnRevoke)
                                        }
                                    }
                                }
                            }
                            RowDivider()
                            SwitchRow(
                                title = strings.serviceTitle,
                                subtitle = strings.serviceSubtitle,
                                checked = serviceEnabled,
                                onCheckedChange = viewModel::setServiceEnabled,
                            )
                            RowDivider()
                            ActionRow(
                                title = strings.overlayTitle,
                                subtitle = if (overlayGranted) strings.overlaySubtitleAllowed else strings.overlaySubtitleNeeded,
                                action = if (overlayGranted) strings.btnConfigure else strings.btnAllow,
                            ) {
                                requestOverlayPermission(context)
                                overlayGranted = hasOverlayPermission(context)
                            }
                            RowDivider()
                            ActionRow(
                                title = strings.batteryTitle,
                                subtitle = if (batteryOk) strings.batterySubtitleAllowed else strings.batterySubtitleNeeded,
                                action = strings.btnOpen,
                            ) {
                                requestIgnoreBatteryOptimizations(context)
                                batteryOk = isIgnoringBatteryOptimizations(context)
                            }
                            RowDivider()
                            ActionRow(
                                title = strings.notificationsTitle,
                                subtitle = strings.notificationsSubtitle,
                                action = strings.btnOpen,
                            ) {
                                openAppNotificationSettings(context)
                            }
                        }
                    }

                    item(key = "network") {
                        SettingsCard(strings.networkCard) {
                            ValueRow(
                                title = strings.deviceNameLabel,
                                value = deviceName,
                                action = strings.btnChange,
                                onClick = { renameOpen = true },
                            )
                        }
                    }

                    item(key = "other") {
                        SettingsCard(strings.otherCard) {
                            ActionRow(
                                title = strings.updateCheckTitle,
                                subtitle = if (updateChecking) {
                                    strings.updateChecking
                                } else {
                                    "${strings.versionLabel} $APP_VERSION"
                                },
                                action = strings.updateCheckAction,
                            ) {
                                viewModel.checkForUpdates()
                            }
                            RowDivider()

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.surfaceContainerHighest, FlatShape)
                                    .flatBorder()
                                    .clickable {
                                        if (developerMode) return@clickable
                                        val now = System.currentTimeMillis()
                                        taps = if (now - lastTapAt > 1_500) 1 else taps + 1
                                        lastTapAt = now
                                        if (taps >= 7) {
                                            taps = 0
                                            viewModel.setDeveloperMode(true)
                                            Toast.makeText(
                                                context,
                                                strings.developerModeEnabled,
                                                Toast.LENGTH_SHORT,
                                            ).show()
                                        } else if (taps >= 4) {
                                            Toast.makeText(context, "${7 - taps}", Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            "OpenBridge",
                                            style = MaterialTheme.typography.bodyLarge,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f),
                                        )
                                        if (developerMode) {
                                            Spacer(Modifier.width(8.dp))
                                            Text(
                                                strings.devBadge,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary,
                                            )
                                        }
                                    }
                                    Text(
                                        "${strings.versionLabel} $APP_VERSION",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        strings.appDescription,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }

                            Spacer(Modifier.height(8.dp))
                            RowDivider()
                            AboutLink(label = strings.aboutCard, url = REPO_URL)
                            AboutLink(label = strings.licenseLabel, url = LICENSE_URL)
                        }
                    }

                    if (PluginUiRegistry.buttons("settings_extra").isNotEmpty()) {
                        item(key = "plugin-extra") {
                            SettingsCard(strings.pluginsLabel) {
                                PluginSlot("settings_extra")
                            }
                        }
                    }

                    if (developerMode) {
                        item(key = "developer") {
                            SettingsCard(strings.developerOptionsTitle) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Rounded.BugReport,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        strings.developerOptionsHint,
                                        style = MaterialTheme.typography.bodyMedium,
                                    )
                                }
                                Spacer(Modifier.height(10.dp))
                                HorizontalDivider()
                                Spacer(Modifier.height(10.dp))
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    FlatSecondaryButton(
                                        text = strings.checkServer,
                                        onClick = { viewModel.checkServer() },
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                    FlatSecondaryButton(
                                        text = strings.saveLogs,
                                        onClick = { viewModel.saveLogs() },
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    FlatSecondaryButton(
                                        text = strings.restartServer,
                                        onClick = { viewModel.restartServer() },
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                    FlatSecondaryButton(
                                        text = strings.statistics,
                                        onClick = { statsOpen = true },
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                FlatSecondaryButton(
                                    text = strings.showLogs,
                                    onClick = { logsOpen = true },
                                    modifier = Modifier.fillMaxWidth(),
                                )
                                Spacer(Modifier.height(10.dp))
                                TextButton(
                                    onClick = {
                                        viewModel.setDeveloperMode(false)
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                ) { Text(strings.hideSection) }
                            }
                        }
                    }
                }
            }
        }
    }

    if (themeOpen) {
        ThemeDialog(
            current = themeMode,
            strings = strings,
            onDismiss = { themeOpen = false },
            onSelect = { mode ->
                viewModel.setThemeMode(mode)
                themeOpen = false
            },
        )
    }

    if (langOpen) {
        LanguageDialog(
            current = appLanguage,
            strings = strings,
            onDismiss = { langOpen = false },
            onSelect = { code ->
                viewModel.setAppLanguage(code)
                langOpen = false
            },
        )
    }

    if (renameOpen) {
        var value by remember(deviceName) { mutableStateOf(deviceName) }
        AlertDialog(
            shape = FlatShape,
            containerColor = FlatSurface,
            onDismissRequest = { renameOpen = false },
            title = { Text(strings.renameDialogTitle) },
            text = {
                OutlinedTextField(
                    value = value,
                    onValueChange = { value = it.take(40) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.setDeviceName(value)
                        renameOpen = false
                    },
                    enabled = value.isNotBlank(),
                ) { Text(strings.btnSave) }
            },
            dismissButton = {
                TextButton(onClick = { renameOpen = false }) { Text(strings.btnCancel) }
            },
        )
    }

    if (logsOpen) {
        LogsDialog(viewModel = viewModel, onDismiss = { logsOpen = false })
    }

    if (statsOpen) {
        AlertDialog(
            shape = FlatShape,
            containerColor = FlatSurface,
            onDismissRequest = { statsOpen = false },
            title = { Text(strings.serverStatsTitle) },
            text = {
                Text(
                    viewModel.serverStats(),
                    style = MaterialTheme.typography.bodySmall,
                )
            },
            confirmButton = {
                TextButton(onClick = { statsOpen = false }) { Text(strings.btnClose) }
            },
        )
    }
}

@Composable
private fun ThemeDialog(
    current: String,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit,
) {
    AlertDialog(
        shape = FlatShape,
        containerColor = FlatSurface,
        onDismissRequest = onDismiss,
        title = { Text(strings.themeCard) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    THEME_DARK to strings.themeDark,
                    THEME_LIGHT to strings.themeLight,
                    THEME_SYSTEM to strings.themeSystem,
                ).forEach { (mode, label) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelect(mode) }
                            .padding(vertical = 10.dp, horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        FlatCheckbox(checked = current == mode)
                        Spacer(Modifier.width(8.dp))
                        Text(label, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(strings.btnCancel) }
        },
    )
}

@Composable
private fun LanguageDialog(
    current: String,
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit,
) {
    AlertDialog(
        shape = FlatShape,
        containerColor = FlatSurface,
        onDismissRequest = onDismiss,
        title = { Text(strings.languageCard) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    "system" to strings.langSystem,
                    "en" to strings.langEn,
                    "ru" to strings.langRu,
                ).forEach { (code, label) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelect(code) }
                            .padding(vertical = 10.dp, horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        FlatCheckbox(checked = current == code)
                        Spacer(Modifier.width(8.dp))
                        Text(label, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(strings.btnCancel) }
        },
    )
}

@Composable
private fun LogsDialog(viewModel: AppViewModel, onDismiss: () -> Unit) {
    val strings = LocalStrings.current
    var text by remember { mutableStateOf(strings.logsReading) }

    LaunchedEffect(Unit) {
        viewModel.logsFlow().collect { lines ->
            text = lines.ifBlank { strings.logsEmpty }
        }
    }

    AlertDialog(
        shape = FlatShape,
        containerColor = FlatSurface,
        onDismissRequest = onDismiss,
        title = { Text(strings.logsTitle) },
        text = {
            Column(
                Modifier
                    .heightIn(max = 360.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                Text(
                    text,
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = FontFamily.Monospace,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(strings.btnClose) }
        },
        dismissButton = {
            TextButton(onClick = { viewModel.saveLogs() }) { Text(strings.saveToFile) }
        },
    )
}

@Composable
private fun SettingsCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    FlatCard {
        SectionHeader(title = title)
        content()
    }
}

@Composable
private fun ValueRow(
    title: String,
    value: String,
    action: String,
    onClick: () -> Unit,
    buttonId: String? = null,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                value,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (buttonId == null) {
            FlatTextAction(text = action, onClick = onClick)
        } else {
            OBButton(id = buttonId, text = action, onClick = onClick, look = OBButtonLook.Text)
        }
    }
}

@Composable
private fun RowDivider() {
    HorizontalDivider(Modifier.padding(vertical = 10.dp))
}

@Composable
private fun GroupLabel(text: String) {
    Text(
        text = labelCase(text),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 2.dp, bottom = 6.dp),
    )
}

@Composable
private fun SwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(12.dp))
        FlatToggle(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun ActionRow(
    title: String,
    subtitle: String,
    action: String,
    onClick: () -> Unit,
) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.width(12.dp))
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = labelCase(action),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = FlatAccent,
                modifier = Modifier
                    .clip(FlatShape)
                    .clickable(onClick = onClick)
                    .padding(horizontal = 6.dp, vertical = 6.dp),
            )
        }
    }
}

@Composable
private fun AboutLink(label: String, url: String) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable {
                runCatching {
                    context.startActivity(
                        Intent(Intent.ACTION_VIEW, Uri.parse(url))
                            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    )
                }
            }
            .padding(horizontal = 6.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        Spacer(Modifier.width(8.dp))
        Icon(
            Icons.Rounded.OpenInNew,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(16.dp),
        )
    }
}

private const val REPO_URL = "https://github.com/TheLuFik1112/OpenBridge"
private const val LICENSE_URL = "https://opensource.org/license/mit"
