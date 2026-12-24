
package com.example.booster

import android.app.ActivityManager
import android.content.Context
import android.os.Process
import dev.rikka.shizuku.Shizuku

object BoostManager {
    fun stopBackgroundApps(context: Context) {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val runningApps = activityManager.runningAppProcesses
        runningApps?.forEach { processInfo ->
            if (processInfo.importance > ActivityManager.RunningAppProcessInfo.IMPORTANCE_VISIBLE) {
                try {
                    android.os.Process.killProcess(processInfo.pid)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    fun hasShizukuPermission(): Boolean {
        return Shizuku.pingBinder() && Shizuku.checkSelfPermission() == android.content.pm.PackageManager.PERMISSION_GRANTED
    }
}
