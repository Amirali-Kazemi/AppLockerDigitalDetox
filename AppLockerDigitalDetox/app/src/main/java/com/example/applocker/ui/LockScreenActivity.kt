package com.example.applocker.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.applocker.ui.theme.*

class LockScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val lockedPackage = intent.getStringExtra("LOCKED_PACKAGE") ?: "این برنامه"

        setContent {
            AppLockerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Soil
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // کارت اصلی اطلاع‌رسانی (Moss) با گوشه 20dp و بدون سایه
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            color = Moss,
                            tonalElevation = 0.dp,
                            shadowElevation = 0.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "توقف آگاهانه",
                                    color = Lilac,
                                    fontSize = 14.sp,
                                    style = MaterialTheme.typography.labelMedium
                                )
                                
                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = "آیا واقعاً الان به $lockedPackage نیاز داری؟",
                                    color = Bone,
                                    fontSize = 20.sp,
                                    style = MaterialTheme.typography.titleLarge
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Text(
                                    text = "امروز ۵ بار این برنامه را باز کرده‌ای.\nکل زمان استفاده از گوشی: ۳ ساعت و ۲۰ دقیقه.\n🔥 ۳ روز متوالی در کنترل خودت موفق بودی!",
                                    color = Bone,
                                    fontSize = 14.sp,
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Spacer(modifier = Modifier.height(24.dp))

                                // دکمه بازگشت به خانه (کپسولی کامل با رنگ Chartreuse)
                                Button(
                                    onClick = { finishAffinity() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp),
                                    shape = RoundedCornerShape(50),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Chartreuse,
                                        contentColor = Soil
                                    ),
                                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
                                ) {
                                    Text(
                                        text = "بازگشت به صفحه اصلی",
                                        fontSize = 15.sp,
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
