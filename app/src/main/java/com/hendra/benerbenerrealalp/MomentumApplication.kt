package com.hendra.benerbenerrealalp

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.hendra.benerbenerrealalp.data.container.AppContainer

class MomentumApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        // Pass 'this' (Application Context) agar aman
        container = AppContainer(this)

        // Buat Notification Channel Global di sini agar siap dipakai
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val todoChannel = NotificationChannel(
                "TODO_CHANNEL",
                "To-Do Reminder",
                NotificationManager.IMPORTANCE_HIGH
            )
            todoChannel.description = "Notifikasi pengingat tugas"

            val alarmChannel = NotificationChannel(
                "ALARM_CHANNEL",
                "Alarm Bangun",
                NotificationManager.IMPORTANCE_HIGH
            )
            alarmChannel.setSound(null, null) // Suara dihandle oleh Service

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(todoChannel)
            manager.createNotificationChannel(alarmChannel)
        }
    }
}