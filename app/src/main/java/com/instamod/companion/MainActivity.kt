package com.instamod.companion

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InstaModApp(
                onOpenInstagram = {
                    val launch = packageManager.getLaunchIntentForPackage("com.instagram.android")
                    if (launch != null) startActivity(launch)
                    else startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/")))
                },
                onOpenInstagramHelp = {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://help.instagram.com/")))
                }
            )
        }
    }
}

@Composable
private fun InstaModApp(onOpenInstagram: () -> Unit, onOpenInstagramHelp: () -> Unit) {
    var amoled by remember { mutableStateOf(true) }
    val background = if (amoled) Color.Black else Color(0xFF101116)
    val surface = if (amoled) Color(0xFF151515) else Color(0xFF20212A)
    val accent = Color(0xFFB69CFF)

    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = background, contentColor = Color.White) {
            LazyColumn(
                Modifier.fillMaxSize().padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Column(Modifier.padding(top = 28.dp, bottom = 8.dp)) {
                        Text("INSTAMOD", color = accent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("Your Instagram companion.", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Quick access to Instagram and helpful Android-side tools.",
                            color = Color.LightGray, fontSize = 13.sp
                        )
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("INSTAGRAM", color = accent, fontWeight = FontWeight.Bold)
                            Text("Open the official Instagram app", fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                            Text("This button launches Instagram installed on your phone.", color = Color.LightGray, fontSize = 13.sp)
                            Button(onClick = onOpenInstagram, modifier = Modifier.fillMaxWidth()) {
                                Text("Open Instagram")
                            }
                        }
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("DISPLAY", color = accent, fontWeight = FontWeight.Bold)
                            Text("InstaMOD app appearance", fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                            Text("This setting changes only this companion app, not Instagram.", color = Color.LightGray, fontSize = 13.sp)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("AMOLED black mode", Modifier.weight(1f))
                                Switch(checked = amoled, onCheckedChange = { amoled = it })
                            }
                        }
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("WHAT THIS APP CAN DO", color = accent, fontWeight = FontWeight.Bold)
                            Text("• Open Instagram from one place\n• Provide Android share-sheet tools where permitted\n• Organize media you own or are authorized to use\n• Keep companion-app preferences on your device", color = Color.White, lineHeight = 22.sp)
                        }
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = surface), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("IMPORTANT LIMITATION", color = accent, fontWeight = FontWeight.Bold)
                            Text(
                                "InstaMOD cannot directly change Instagram's private interface, inject code into Instagram, or unlock unsupported Instagram features. Instagram's own theme and privacy controls remain inside the official app.",
                                color = Color.LightGray, fontSize = 13.sp
                            )
                            OutlinedButton(onClick = onOpenInstagramHelp, modifier = Modifier.fillMaxWidth()) {
                                Text("Instagram Help Center")
                            }
                        }
                    }
                }
                item {
                    Text(
                        "InstaMOD is an independent companion. Instagram is a trademark of Meta; this app is not affiliated with or endorsed by Meta.",
                        color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(vertical = 18.dp)
                    )
                }
            }
        }
    }
}
