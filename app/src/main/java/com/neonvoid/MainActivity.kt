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
import androidx.compose.material.icons.rounded.CalendarMonth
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val bg = Color(0xFF09090C)
private val panel = Color(0xFF17171D)
private val ink = Color(0xFFF5F4F7)
private val secondary = Color(0xFFA5A3AD)
private val line = Color(0xFF45434D)
private val silver = Color(0xFFD5D3DC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { NeonVoidApp() } }
    }
}

@Composable
private fun NeonVoidApp() {
    var page by remember { mutableStateOf("Главная") }
    var chosenTheme by remember { mutableStateOf("Liquid Glass") }
    val themes = listOf("Liquid Glass", "Obsidian", "Classic Silver")

    Surface(Modifier.fillMaxSize(), color = bg) {
        Column(Modifier.fillMaxSize()) {
            Column(
                Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState())
                    .background(Brush.verticalGradient(listOf(Color(0xFF202027), bg, Color(0xFF101014))))
                    .padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 22.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("NEON VOID", color = ink, fontSize = 26.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                        Text("DARK GLASS EXPERIENCE", color = secondary, fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                    Text("0.3.0", color = secondary, fontSize = 11.sp)
                }
                when (page) {
                    "Главная" -> HomePage(chosenTheme, onThemes = { page = "Темы" }, onWidgets = { page = "Виджеты" })
                    "Темы" -> ThemesPage(themes, chosenTheme) { chosenTheme = it }
                    "Виджеты" -> WidgetsPage()
                    else -> SettingsPage()
                }
            }
            Row(
                Modifier.fillMaxWidth().background(Color(0xFF111115)).padding(horizontal = 4.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavItem("Главная", Icons.Rounded.Home, page == "Главная") { page = "Главная" }
                NavItem("Темы", Icons.Rounded.Palette, page == "Темы") { page = "Темы" }
                NavItem("Виджеты", Icons.Rounded.Widgets, page == "Виджеты") { page = "Виджеты" }
                NavItem("Настройки", Icons.Rounded.Settings, page == "Настройки") { page = "Настройки" }
            }
        }
    }
}

@Composable
private fun NavItem(label: String, icon: ImageVector, selected: Boolean, onClick: () -> Unit) {
    Column(
        Modifier.width(88.dp).clickable(onClick = onClick).padding(vertical = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Icon(icon, contentDescription = label, tint = if (selected) ink else secondary)
        Text(label, color = if (selected) ink else secondary, fontSize = 10.sp)
    }
}

@Composable
private fun HomePage(theme: String, onThemes: () -> Unit, onWidgets: () -> Unit) {
    Text("ТВОЁ ПРОСТРАНСТВО", color = secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text("ПРЕДПРОСМОТР", color = secondary, fontSize = 10.sp, letterSpacing = 2.sp)
        Text("09:41", color = ink, fontSize = 58.sp, fontWeight = FontWeight.Light)
        Text("Пятница  ·  26 декабря", color = secondary, fontSize = 13.sp)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf("✦", "◈", "◉", "⌁").forEach { symbol ->
                Box(Modifier.weight(1f).height(54.dp).background(Color(0xFF292830), RoundedCornerShape(15.dp))
                    .border(1.dp, line, RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) {
                    Text(symbol, color = silver, fontSize = 23.sp)
                }
            }
        }
    }
    Text("ТЕКУЩАЯ ТЕМА", color = secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text(theme, color = ink, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Text("Выбранный стиль предпросмотра", color = secondary, fontSize = 12.sp)
        OutlinedButton(onClick = onThemes, modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = ink)) { Text("Выбрать другую тему") }
    }
    Text("БЫСТРЫЙ ДОСТУП", color = secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    ActionCard(Icons.Rounded.Palette, "Темы оформления", "Переключение между тремя стилями", onThemes)
    ActionCard(Icons.Rounded.Widgets, "Виджеты", "Макеты часов и календаря", onWidgets)
    Text("NEON VOID пока работает как приложение-предпросмотр. Оно ещё не устанавливает системные темы HyperOS и не меняет рабочий стол автоматически.",
        color = secondary, fontSize = 11.sp, lineHeight = 17.sp)
}

@Composable
private fun ThemesPage(themes: List<String>, selected: String, onSelect: (String) -> Unit) {
    Text("ВЫБЕРИ СВОЙ СТИЛЬ", color = secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    themes.forEachIndexed { index, theme ->
        val description = when (index) {
            0 -> "Полупрозрачное стекло и мягкие серебряные грани"
            1 -> "Глубокий чёрный цвет и строгие поверхности"
            else -> "Светлые серебряные акценты и классический вид"
        }
        GlassPanel {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(58.dp).background(
                    when (index) {
                        0 -> Brush.linearGradient(listOf(Color(0xFF55545E), Color(0xFF222229)))
                        1 -> Brush.linearGradient(listOf(Color(0xFF29292D), Color(0xFF050506)))
                        else -> Brush.linearGradient(listOf(Color(0xFFB9B8C0), Color(0xFF55545E)))
                    }, RoundedCornerShape(15.dp)
                ).border(1.dp, line, RoundedCornerShape(15.dp)))
                Column(Modifier.weight(1f).padding(start = 14.dp)) {
                    Text(theme, color = ink, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Text(description, color = secondary, fontSize = 11.sp, lineHeight = 15.sp)
                }
                RadioButton(selected == theme, onClick = { onSelect(theme) },
                    colors = RadioButtonDefaults.colors(selectedColor = silver, unselectedColor = secondary))
            }
            if (selected == theme) Text("ВЫБРАНО", color = silver, fontSize = 10.sp, letterSpacing = 2.sp)
            Button(onClick = { onSelect(theme) }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF393840), contentColor = ink)) {
                Text(if (selected == theme) "Выбрано" else "Выбрать тему")
            }
        }
    }
    Text("Выбор меняет оформление предпросмотра внутри приложения. Применение к системному лаунчеру HyperOS будет добавлено отдельно после реализации совместимого пакета темы.",
        color = secondary, fontSize = 11.sp, lineHeight = 17.sp)
}

@Composable
private fun WidgetsPage() {
    Text("МАКЕТЫ ДЛЯ РАБОЧЕГО СТОЛА", color = secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text("ЧАСЫ 4 × 4", color = ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text("09:41", color = ink, fontSize = 48.sp, fontWeight = FontWeight.Light)
        Text("Минималистичные часы в стиле Liquid Glass", color = secondary, fontSize = 11.sp)
    }
    GlassPanel {
        Text("КАЛЕНДАРЬ 4 × 4", color = ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text("ДЕКАБРЬ 2026", color = secondary, fontSize = 11.sp, letterSpacing = 2.sp)
        Text("ПН   ВТ   СР   ЧТ   ПТ   СБ   ВС", color = secondary, fontSize = 10.sp)
        Text("  1    2    3    4    5    6    7", color = ink, fontSize = 14.sp)
        Text("  8    9   10   11   12   13   14", color = ink, fontSize = 14.sp)
        Text("15   16   17   18   19   20   21", color = ink, fontSize = 14.sp)
        Text("22   23   24   25   26   27   28", color = ink, fontSize = 14.sp)
        Text("29   30   31", color = ink, fontSize = 14.sp)
    }
    GlassPanel {
        Text("ПАПКИ И ИКОНКИ", color = ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text("Подготовка стеклянных иконок и вариантов папок разных размеров.", color = secondary, fontSize = 11.sp)
    }
    Text("Сейчас это визуальные макеты. Настоящие виджеты Android и установка иконок/темы HyperOS требуют отдельной реализации и проверки на устройстве.",
        color = secondary, fontSize = 11.sp, lineHeight = 17.sp)
}

@Composable
private fun SettingsPage() {
    Text("О ПРИЛОЖЕНИИ", color = secondary, fontSize = 11.sp, letterSpacing = 2.sp)
    GlassPanel {
        Text("NEON VOID", color = ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Версия 0.3.0", color = secondary, fontSize = 12.sp)
        Text("Тёмный компаньон оформления для POCO и Xiaomi HyperOS.", color = secondary, fontSize = 12.sp)
    }
    GlassPanel {
        Text("СОВМЕСТИМОСТЬ", color = ink, fontWeight = FontWeight.SemiBold)
        Text("Приложение запускается на Android 8.0 и новее. Изменение системного рабочего стола зависит от возможностей лаунчера и движка тем HyperOS.",
            color = secondary, fontSize = 11.sp, lineHeight = 17.sp)
    }
}

@Composable
private fun ActionCard(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(panel, RoundedCornerShape(17.dp))
        .border(1.dp, line.copy(alpha = .7f), RoundedCornerShape(17.dp))
        .clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = silver, modifier = Modifier.size(25.dp))
        Column(Modifier.padding(start = 14.dp)) {
            Text(title, color = ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = secondary, fontSize = 11.sp)
        }
    }
}

@Composable
private fun GlassPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth()
        .background(Brush.linearGradient(listOf(Color(0xFF292830), Color(0xFF17171D), Color(0xFF222128))), RoundedCornerShape(22.dp))
        .border(1.dp, line, RoundedCornerShape(22.dp))
        .padding(18.dp), verticalArrangement = Arrangement.spacedBy(11.dp), content = content)
}
