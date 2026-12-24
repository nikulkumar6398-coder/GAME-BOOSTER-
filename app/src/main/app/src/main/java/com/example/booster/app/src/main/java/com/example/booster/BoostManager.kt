package com.example.booster

import android.app.ActivityManager
import android.content.Context
import android.os.Process

object BoostManager {
    fun stopBackgroundApps(context: Context) {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val runningApps = activityManager.runningAppProcesses—
