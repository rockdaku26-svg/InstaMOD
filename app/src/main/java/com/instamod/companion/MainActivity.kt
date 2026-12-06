package com.instamod.companion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { InstaModApp() } }
}

private data class Feature(val title: String, val subtitle: String)
private val features = listOf(
    Feature("Themes", "Explore 56 starter theme presets"),
    Feature("Custom fonts", "Choose typography for InstaMOD"),
    Feature("Media manager", "Organize media you own or may use"),
    Feature("App lock", "Biometric app lock — planned"),
    Feature("Privacy dashboard", "Review this app's privacy settings"),
    Feature("Notifications", "Customize InstaMOD notifications"),
    Feature("Icons & animations", "Personalize the app experience"),
    Feature("Backup & restore", "Encrypted settings backup — planned")
)

@Composable
private fun InstaModApp() {
    var amoled by rememberSaveable { mutableStateOf(true) }
    var selected by rememberSaveable { mutableStateOf("Home") }
    val background = if (amoled) Color.Black else Color(0xFF101116)
    val surface = if (amoled) Color(0xFF121212) else Color(0xFF1B1D25)
    val accent = Color(0xFFB69CFF)
    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = background, contentColor = Color.White) {
            LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item {
                    Column(Modifier.padding(top = 28.dp, bottom = 8.dp)) {
                        Text("INSTAMOD", color = accent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("Your style. Your settings.", fontSize = 27.sp, fontWeight = FontWeight.Bold)
                        Text("Independent Android customization companion", color = Color.LightGray, fontSize = 13.sp)
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.fillMaxWidth().padding(18.dp)) {
                            Text("AMOLED BLACK", color = accent, fontWeight = FontWeight.Bold)
                            Text("Deep black theme preview", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Enable AMOLED mode", Modifier.weight(1f))
                                Switch(checked = amoled, onCheckedChange = { amoled = it })
                            }
                        }
                    }
                }
                item { Text("FEATURES", color = accent, fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                items(features) { feature ->
                    Card(Modifier.fillMaxWidth().clickable { selected = feature.title }, colors = CardDefaults.cardColors(containerColor = surface), shape = RoundedCornerShape(16.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Text(feature.title, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                            Text(feature.subtitle, color = Color.LightGray, fontSize = 13.sp)
                        }
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Selected: $selected", color = accent, fontWeight = FontWeight.Bold)
                            Text("Feature screens will be implemented in upcoming commits.", color = Color.LightGray)
                            Button(onClick = { selected = "Home" }) { Text("Back to home") }
                        }
                    }
                }
                item { Text("InstaMOD is independent and does not modify or access private Instagram systems.", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(vertical = 18.dp)) }
            }
        }
    }
}
