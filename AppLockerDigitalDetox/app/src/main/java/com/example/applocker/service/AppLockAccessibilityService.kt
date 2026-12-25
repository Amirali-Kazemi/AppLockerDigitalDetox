package com.example.applocker.service

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.content.Intent
import com.example.applocker.ui.LockScreenActivity

class AppLockAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            val packageName = event.packageName?.toString() ?: return
            
            // جلوگیری از قفل شدن خود برنامه
            if (packageName == "com.example.applocker") return

            checkAndTriggerLock(packageName)
        }
    }

    private fun checkAndTriggerLock(packageName: String) {
        val intent = Intent(this, LockScreenActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            putExtra("LOCKED_PACKAGE", packageName)
        }
        startActivity(intent)
    }

    override fun onInterrupt() {}
}
