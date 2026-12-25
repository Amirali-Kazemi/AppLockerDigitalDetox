package com.example.applocker.ui

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.applocker.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppLockerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Soil
                ) {
                    MainDashboardScreen(
                        onOpenAccessibilitySettings = {
                            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MainDashboardScreen(onOpenAccessibilitySettings: () -> Unit) {
    val appList = listOf(
        AppItem("اینستاگرام", "com.instagram.android", true, "قفل کامل"),
        AppItem("یوتیوب", "com.google.android.youtube", false, "سهمیه ۳۰ دقیقه"),
        AppItem("تلگرام", "org.telegram.messenger", false, "قفل آهنین")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Moss,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "داشبورد دیجیتال‌دیتاکس",
                        color = Lilac,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "🔥 ۳ روز متوالی موفقیت در کنترل عادت",
                        color = Bone,
                        fontSize = 18.sp,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Button(
                        onClick = onOpenAccessibilitySettings,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Chartreuse,
                            contentColor = Soil
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "فعال‌سازی مجوز نظارت (Accessibility)")
                    }
                }
            }
        }

        item {
            Text(
                text = "برنامه‌های تحت مراقبت",
                color = Bone,
                fontSize = 16.sp,
                style = MaterialTheme.typography.titleSmall
            )
        }

        items(appList) { app ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Moss,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = app.name, color = Bone, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = app.lockDescription, color = Lilac, fontSize = 12.sp)
                    }
                    
                    Switch(
                        checked = app.isLocked,
                        onCheckedChange = { },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Soil,
                            checkedTrackColor = Chartreuse,
                            uncheckedThumbColor = Bone,
                            uncheckedTrackColor = Hairline
                        )
                    )
                }
            }
        }
    }
}

data class AppItem(
    val name: String,
    val packageName: String,
    val isLocked: Boolean,
    val lockDescription: String
)
