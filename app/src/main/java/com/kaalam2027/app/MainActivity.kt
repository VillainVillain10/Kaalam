package com.kaalam2027.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kaalam2027.app.engine.TamilCalendarEngine
import com.kaalam2027.app.model.*
import com.kaalam2027.app.ui.theme.KaalamTheme
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var language by remember { mutableStateOf(AppLanguage.TAMIL) }
            var preset by remember { mutableStateOf(GlassPreset.LIQUID) }
            var accent by remember { mutableStateOf(AccentTheme.GOLD_TEAL) }
            var darkTheme by remember { mutableStateOf(true) }
            var mode by remember { mutableStateOf(UserMode.FAMILY) }
            var selectedDistrict by remember { mutableStateOf("Chennai (சென்னை)") }
            var nativeDistrict by remember { mutableStateOf("Madurai (மதுரை)") }
            var customVillage by remember { mutableStateOf("") }

            KaalamTheme(darkTheme = darkTheme, accent = accent) {
                var tab by remember { mutableIntStateOf(0) }
                val today = LocalDate.of(2027, 1, 2)
                val info = TamilCalendarEngine.calculateTamilDate(today)

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            val labels = when (language) {
                                AppLanguage.TAMIL -> listOf("இன்று", "மாதம்", "என் பகுதி", "அமைப்பு")
                                AppLanguage.ENGLISH -> listOf("Today", "Month", "My Area", "Settings")
                                AppLanguage.TANGLISH -> listOf("Inaikku", "Maatham", "En Paguthi", "Amaippu")
                            }
                            val icons = listOf(Icons.Default.Today, Icons.Default.CalendarMonth, Icons.Default.LocationOn, Icons.Default.Settings)
                            labels.forEachIndexed { i, title ->
                                NavigationBarItem(
                                    selected = tab == i,
                                    onClick = { tab = i },
                                    icon = { Icon(icons[i], contentDescription = title) },
                                    label = { Text(title) }
                                )
                            }
                        }
                    }
                ) { pad ->
                    LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(pad).padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        when (tab) {
                            0 -> {
                                item {
                                    Card {
                                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text("காலம் 2027 • $selectedDistrict", fontWeight = FontWeight.Bold)
                                            Text("${info.masamTa} ${info.dayOfMonth} • ${info.tamilYearTa} (TV ${info.thiruvalluvarYear})")
                                            Text("நல்ல நேரம்: ${info.nallaNeram} | ராகு: ${info.rahuKalam}")
                                            Text("திதி: ${info.tithiTa} | நட்சத்திரம்: ${info.nakshatraTa}")
                                            if (customVillage.isNotBlank()) Text("கிராமம்/பகுதி: $customVillage")
                                        }
                                    }
                                }
                                item {
                                    OutlinedButton(onClick = {
                                        selectedDistrict = if (selectedDistrict.startsWith("Chennai")) nativeDistrict else "Chennai (சென்னை)"
                                    }) {
                                        Text("Swap Work ↔ Native ($nativeDistrict)")
                                    }
                                }
                            }
                            1 -> {
                                item {
                                    Text("2027 Full Year + 1950–2050 Engine", fontWeight = FontWeight.Bold)
                                    Text("Thai 1: ${TamilCalendarEngine.resolve2027MonthStart(1)}")
                                    Text("Chithirai 1: ${TamilCalendarEngine.resolve2027MonthStart(4)}")
                                }
                            }
                            2 -> {
                                item {
                                    Text("விலை நிலவரம் (Last Updated: 2027-01-02 07:30 IST)", fontWeight = FontWeight.Bold)
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(listOf("காய்கறிகள்", "பழங்கள்", "பூக்கள்", "தங்கம்", "பெட்ரோல்", "முட்டை/மீன்", "மளிகை")) { cat ->
                                            FilterChip(selected = false, onClick = {}, label = { Text(cat) })
                                        }
                                    }
                                }
                                item {
                                    Card {
                                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text("TNPSC Group 4 Open: 2027-09-22 (Exam: 2027-12-11)")
                                            Text("IMD Alert Engine: Yellow >64.5mm, Orange >115.6mm, Red >204.4mm")
                                            Text("Helplines: Minnagam 94987 94987 • CM 1100 • Flood 1077")
                                        }
                                    }
                                }
                            }
                            else -> {
                                item {
                                    Text("Language / Preset / Manual Location", fontWeight = FontWeight.Bold)
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        items(AppLanguage.entries) { lang ->
                                            FilterChip(
                                                selected = language == lang,
                                                onClick = { language = lang },
                                                label = { Text(lang.label) }
                                            )
                                        }
                                    }
                                    OutlinedTextField(
                                        value = customVillage,
                                        onValueChange = { customVillage = it },
                                        label = { Text("Manual Village / Street (Optional)") },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Text("Glass: ${preset.label} • Accent: ${accent.label} • Mode: ${mode.label}")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
