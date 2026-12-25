package com.example.applocker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.applocker.ui.theme.*

@Composable
fun SettingsScreen(
    isDarkMode: Boolean,
    onToggleDarkMode: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Soil
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "تنظیمات برنامه",
                    color = Bone,
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.titleLarge
                )
                Button(
                    onClick = onBack,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = Moss, contentColor = Bone)
                ) {
                    Text(text = "بازگشت")
                }
            }

            // بخش تنظیم تم
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Moss,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "حالت تیره (Dark Theme)", color = Bone, fontSize = 16.sp)
                        Text(text = "سازگار با دیزاین سیستم مینیمال خاکستری و خاکی", color = Lilac, fontSize = 12.sp)
                    }
                    Switch(
                        checked = isDarkMode,
                        onCheckedChange = onToggleDarkMode,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Soil,
                            checkedTrackColor = Chartreuse,
                            uncheckedThumbColor = Bone,
                            uncheckedTrackColor = Hairline
                        )
                    )
                }
            }

            // اطلاعات نسخه
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Moss,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "درباره دیجیتال‌دیتاکس", color = Bone, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "نسخه ۱.۰.۰ — ساخته شده با Jetpack Compose و Kotlin", color = Lilac, fontSize = 12.sp)
                }
            }
        }
    }
}
