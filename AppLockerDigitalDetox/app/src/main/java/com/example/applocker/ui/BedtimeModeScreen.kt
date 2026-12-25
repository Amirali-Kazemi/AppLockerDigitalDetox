package com.example.applocker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.applocker.ui.theme.*

@Composable
fun BedtimeModeScreen(
    isBedtimeActive: Boolean,
    onToggleBedtime: (Boolean) -> Unit,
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
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "حالت خواب (Bedtime Mode)",
                        color = Bone,
                        fontSize = 20.sp,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Button(
                        onClick = onBack,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Moss,
                            contentColor = Bone
                        )
                    ) {
                        Text(text = "بازگشت")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Moss,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "استراحت شبانه ذهن",
                            color = Lilac,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "با فعال کردن این حالت، از ساعت ۱۱ شب تا ۷ صبح تمام برنامه‌های حواس‌پرت‌کن به صورت خودکار قفل می‌شوند تا خواب باکیفیتی داشته باشید.",
                            color = Bone,
                            fontSize = 14.sp
                        )
                    }
                }
            }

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
                        Text(
                            text = "وضعیت حالت خواب",
                            color = Bone,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isBedtimeActive) "فعال و محافظت‌شده" else "غیرفعال",
                            color = Lilac,
                            fontSize = 12.sp
                        )
                    }
                    Switch(
                        checked = isBedtimeActive,
                        onCheckedChange = onToggleBedtime,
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
