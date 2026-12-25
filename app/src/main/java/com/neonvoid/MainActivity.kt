package com.neonvoid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val bg = Color(0xFF0B0A0F)
private val white = Color(0xFFF4F3F6)
private val muted = Color(0xFFA6A4AE)
private val edge = Color(0xFF777680)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { NeonVoidHome() } }
    }
}

@Composable
private fun NeonVoidHome() {
    var selected by remember { mutableStateOf("Liquid Glass") }
    val themes = listOf("Liquid Glass", "Obsidian", "Classic Silver")
    Surface(Modifier.fillMaxSize(), color = bg) {
        Column(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFF191820), bg, Color(0xFF121116)))
            ).padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text("NEON VOID", color = white, fontSize = 27.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Text("GLASS EDITION  ·  0.1.0", color = muted, fontSize = 11.sp, letterSpacing = 2.sp)
            GlassCard(Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("ПРЕДПРОСМОТР", color = muted, fontSize = 10.sp, letterSpacing = 2.sp)
                    Text("00:41", color = white, fontSize = 54.sp, fontWeight = FontWeight.Light)
                    Text("Суббота · 26 декабря", color = muted, fontSize = 13.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        listOf("✦", "◈", "◉", "⌁").forEach { GlassTile(it) }
                    }
                }
            }
            Text("ВЫБОР ТЕМЫ", color = muted, fontSize = 11.sp, letterSpacing = 2.sp)
            themes.forEach { theme ->
                Row(
                    Modifier.fillMaxWidth().background(Color.White.copy(alpha = 0.045f), RoundedCornerShape(16.dp))
                        .border(1.dp, if (selected == theme) edge else Color.White.copy(alpha = .10f), RoundedCornerShape(16.dp))
                        .padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected == theme, onClick = { selected = theme }, colors = RadioButtonDefaults.colors(selectedColor = white))
                    Text(theme, color = white, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Text("ВИДЖЕТЫ", color = muted, fontSize = 11.sp, letterSpacing = 2.sp)
            Feature(Icons.Rounded.Schedule, "Классические часы 4×4", "Макет виджета для рабочего стола")
            Feature(Icons.Rounded.CalendarMonth, "Тёмный календарь 4×4", "Стеклянная панель с датой и сеткой месяца")
            Feature(Icons.Rounded.GridView, "Папки любого размера", "План поддержки разных форматов HyperOS")
            Feature(Icons.Rounded.Palette, "Выбрано: $selected", "Нейтральное стекло без фиолетовой подсветки")
            Spacer(Modifier.weight(1f))
            Text("Прототип приложения-компаньона. Системная тема HyperOS требует отдельной интеграции.", color = muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier.background(
        Brush.linearGradient(listOf(Color(0x6644444D), Color(0x33222229), Color(0x6652525B))),
        RoundedCornerShape(26.dp)
    ).border(1.dp, edge.copy(alpha = .58f), RoundedCornerShape(26.dp)).padding(19.dp), content = content)
}

@Composable
private fun GlassTile(symbol: String) {
    Box(Modifier.size(52.dp).background(Color(0xCC292830), RoundedCornerShape(15.dp))
        .border(1.dp, edge.copy(alpha = .55f), RoundedCornerShape(15.dp)), contentAlignment = Alignment.Center) {
        Text(symbol, color = white, fontSize = 24.sp)
    }
}

@Composable
private fun Feature(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Row(Modifier.fillMaxWidth().background(Color.White.copy(alpha = .045f), RoundedCornerShape(15.dp))
        .border(1.dp, Color.White.copy(alpha = .09f), RoundedCornerShape(15.dp)).padding(13.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = white, modifier = Modifier.size(23.dp))
        Column(Modifier.padding(start = 13.dp)) {
            Text(title, color = white, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = muted, fontSize = 10.sp)
        }
    }
}
