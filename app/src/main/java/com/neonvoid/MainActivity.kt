package com.neonvoid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class NeonPalette(
    val background: Color, val panel: Color, val ink: Color,
    val secondary: Color, val line: Color, val accent: Color,
    val previewTop: Color
)

private val LiquidGlass = NeonPalette(
    Color(0xFF09090C), Color(0xFF17171D), Color(0xFFF5F4F7),
    Color(0xFFA5A3AD), Color(0xFF45434D), Color(0xFFD5D3DC), Color(0xFF292830)
)
private val Obsidian = NeonPalette(
    Color(0xFF030405), Color(0xFF101216), Color(0xFFF4F6F8),
    Color(0xFF8D949E), Color(0xFF303640), Color(0xFF70D6C5), Color(0xFF1A2228)
)
private val ClassicSilver = NeonPalette(
    Color(0xFF17191E), Color(0xFF292D35), Color(0xFFF8F8FA),
    Color(0xFFB9BEC8), Color(0xFF626A78), Color(0xFFE2E5EC), Color(0xFF414957)
)
private val LocalPalette = compositionLocalOf { LiquidGlass }
private fun paletteFor(name: String) = when (name) {
    "Obsidian" -> Obsidian
    "Classic Silver" -> ClassicSilver
    else -> LiquidGlass
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { NeonVoidApp() } }
    }
}

@Composable
private fun NeonVoidApp() {
    val context = LocalContext.current
    val preferences = remember { context.getSharedPreferences("neon_void_settings", android.content.Context.MODE_PRIVATE) }
    var page by remember { mutableStateOf("Главная") }
    var chosenTheme by remember { mutableStateOf(preferences.getString("theme", "Liquid Glass") ?: "Liquid Glass") }
    val themes = listOf("Liquid Glass", "Obsidian", "Classic Silver")
    val palette = paletteFor(chosenTheme)

    CompositionLocalProvider(LocalPalette provides palette) {
        Surface(Modifier.fillMaxSize(), color = palette.background) {
            Column(Modifier.fillMaxSize()) {
                Column(
                    Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState())
                        .background(Brush.verticalGradient(listOf(palette.previewTop, palette.background, palette.panel)))
                        .padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 22.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("NEON VOID", color = palette.ink, fontSize = 26.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                            Text("DARK GLASS EXPERIENCE", color = palette.secondary, fontSize = 10.sp, letterSpacing = 2.sp)
                        }
                        Text("0.4.0", color = palette.secondary, fontSize = 11.sp)
                    }
                    when (page) {
                        "Главная" -> HomePage(chosenTheme, { page = "Темы" }, { page = "Виджеты" })
                        "Темы" -> ThemesPage(themes, chosenTheme) {
                            chosenTheme = it
                            preferences.edit().putString("theme", it).apply()
                        }
                        "Виджеты" -> WidgetsPage()
                        else -> SettingsPage()
                    }
                }
                Row(
                    Modifier.fillMaxWidth().background(palette.panel).padding(horizontal = 4.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically
                ) {
                    NavItem("Главная", Icons.Rounded.Home, page == "Главная") { page = "Главная" }
                    NavItem("Темы", Icons.Rounded.Palette, page == "Темы") { page = "Темы" }
                    NavItem("Виджеты", Icons.Rounded.Widgets, page == "Виджеты") { page = "Виджеты" }
                    NavItem("Настройки", Icons.Rounded.Settings, page == "Настройки") { page = "Настройки" }
                }
            }
        }
    }
}

@Composable
private fun NavItem(label: String, icon: ImageVector, selected: Boolean, onClick: () -> Unit) {
    val p = LocalPalette.current
    Column(Modifier.width(88.dp).clickable(onClick = onClick).padding(vertical = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Icon(icon, contentDescription = label, tint = if (selected) p.accent else p.secondary)
        Text(label, color = if (selected) p.ink else p.secondary, fontSize = 10.sp)
    }
}

@Composable
private fun HomePage(theme: String, onThemes: () -> Unit, onWidgets: () -> Unit) {
    val p = LocalPalette.current
    Text("ТВОЁ ПРОСТРАНСТВО", color = p.secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text("ПРЕДПРОСМОТР", color = p.secondary, fontSize = 10.sp, letterSpacing = 2.sp)
        Text("09:41", color = p.ink, fontSize = 58.sp, fontWeight = FontWeight.Light)
        Text("Пятница  ·  26 декабря", color = p.secondary, fontSize = 13.sp)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf("✦", "◈", "◉", "⌁").forEach { symbol ->
                Box(Modifier.weight(1f).height(54.dp).background(p.previewTop, RoundedCornerShape(15.dp))
                    .border(1.dp, p.line, RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) {
                    Text(symbol, color = p.accent, fontSize = 23.sp)
                }
            }
        }
    }
    Text("ТЕКУЩАЯ ТЕМА", color = p.secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text(theme, color = p.ink, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Text("Тема применяется ко всему интерфейсу NEON VOID", color = p.secondary, fontSize = 12.sp)
        OutlinedButton(onClick = onThemes, modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = p.accent)) { Text("Выбрать другую тему") }
    }
    Text("БЫСТРЫЙ ДОСТУП", color = p.secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    ActionCard(Icons.Rounded.Palette, "Темы оформления", "Смена внешнего вида приложения", onThemes)
    ActionCard(Icons.Rounded.Widgets, "Виджеты", "Макеты часов и календаря", onWidgets)
    Text("Выбранная тема сохраняется на устройстве и автоматически включается при следующем запуске.",
        color = p.secondary, fontSize = 11.sp, lineHeight = 17.sp)
}

@Composable
private fun ThemesPage(themes: List<String>, selected: String, onSelect: (String) -> Unit) {
    val p = LocalPalette.current
    Text("ВЫБЕРИ СВОЙ СТИЛЬ", color = p.secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    themes.forEachIndexed { index, theme ->
        val description = when (index) {
            0 -> "Полупрозрачное стекло и мягкие серебряные грани"
            1 -> "Глубокий чёрный цвет и бирюзовые акценты"
            else -> "Стальной графит и светлые серебряные акценты"
        }
        val swatch = when (index) {
            0 -> listOf(Color(0xFF55545E), Color(0xFF222229))
            1 -> listOf(Color(0xFF1A3435), Color(0xFF050708))
            else -> listOf(Color(0xFFB9BEC8), Color(0xFF414957))
        }
        GlassPanel {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(58.dp).background(Brush.linearGradient(swatch), RoundedCornerShape(15.dp))
                    .border(1.dp, p.line, RoundedCornerShape(15.dp)))
                Column(Modifier.weight(1f).padding(start = 14.dp)) {
                    Text(theme, color = p.ink, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Text(description, color = p.secondary, fontSize = 11.sp, lineHeight = 15.sp)
                }
                RadioButton(selected == theme, onClick = { onSelect(theme) },
                    colors = RadioButtonDefaults.colors(selectedColor = p.accent, unselectedColor = p.secondary))
            }
            if (selected == theme) Text("ВЫБРАНО", color = p.accent, fontSize = 10.sp, letterSpacing = 2.sp)
            Button(onClick = { onSelect(theme) }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = p.previewTop, contentColor = p.ink)) {
                Text(if (selected == theme) "Выбрано" else "Применить тему")
            }
        }
    }
    Text("Тема меняет фон, карточки, текст, границы и акцентные цвета всего приложения. Настройка сохраняется автоматически.",
        color = p.secondary, fontSize = 11.sp, lineHeight = 17.sp)
}

@Composable
private fun WidgetsPage() {
    val p = LocalPalette.current
    Text("МАКЕТЫ ДЛЯ РАБОЧЕГО СТОЛА", color = p.secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text("ЧАСЫ 4 × 4", color = p.ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text("09:41", color = p.ink, fontSize = 48.sp, fontWeight = FontWeight.Light)
        Text("Минималистичные часы в стиле Liquid Glass", color = p.secondary, fontSize = 11.sp)
    }
    GlassPanel {
        Text("КАЛЕНДАРЬ 4 × 4", color = p.ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text("ДЕКАБРЬ 2026", color = p.secondary, fontSize = 11.sp, letterSpacing = 2.sp)
        Text("ПН   ВТ   СР   ЧТ   ПТ   СБ   ВС", color = p.secondary, fontSize = 10.sp)
        Text("  1    2    3    4    5    6    7", color = p.ink, fontSize = 14.sp)
        Text("  8    9   10   11   12   13   14", color = p.ink, fontSize = 14.sp)
        Text("15   16   17   18   19   20   21", color = p.ink, fontSize = 14.sp)
        Text("22   23   24   25   26   27   28", color = p.ink, fontSize = 14.sp)
        Text("29   30   31", color = p.ink, fontSize = 14.sp)
    }
    GlassPanel {
        Text("ПАПКИ И ИКОНКИ", color = p.ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text("Подготовка стеклянных иконок и вариантов папок разных размеров.", color = p.secondary, fontSize = 11.sp)
    }
    Text("Это пока макеты внутри приложения, а не установленные системные виджеты HyperOS.", color = p.secondary, fontSize = 11.sp)
}

@Composable
private fun SettingsPage() {
    val p = LocalPalette.current
    Text("О ПРИЛОЖЕНИИ", color = p.secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text("NEON VOID", color = p.ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Версия 0.4.0", color = p.secondary, fontSize = 12.sp)
        Text("Тёмное приложение-компаньон оформления для POCO и Xiaomi HyperOS.", color = p.secondary, fontSize = 12.sp)
    }
    GlassPanel {
        Text("СОВМЕСТИМОСТЬ", color = p.ink, fontWeight = FontWeight.SemiBold)
        Text("Собственные темы NEON VOID меняют интерфейс приложения. Для изменения рабочего стола, системных иконок и панели HyperOS нужен отдельный совместимый пакет темы.",
            color = p.secondary, fontSize = 11.sp, lineHeight = 17.sp)
    }
}

@Composable
private fun ActionCard(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    val p = LocalPalette.current
    Row(Modifier.fillMaxWidth().background(p.panel, RoundedCornerShape(17.dp))
        .border(1.dp, p.line.copy(alpha = .7f), RoundedCornerShape(17.dp))
        .clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = p.accent, modifier = Modifier.size(25.dp))
        Column(Modifier.padding(start = 14.dp)) {
            Text(title, color = p.ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = p.secondary, fontSize = 11.sp)
        }
    }
}

@Composable
private fun GlassPanel(content: @Composable ColumnScope.() -> Unit) {
    val p = LocalPalette.current
    Column(Modifier.fillMaxWidth()
        .background(Brush.linearGradient(listOf(p.previewTop, p.panel, p.background)), RoundedCornerShape(22.dp))
        .border(1.dp, p.line, RoundedCornerShape(22.dp))
        .padding(18.dp), verticalArrangement = Arrangement.spacedBy(11.dp), content = content)
}
