package com.example.simplebackgroundservice

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class SimpleService : Service() {
    private val TAG = "COMP3018 - Service"
    private val INTERVAL: Long = 1000

    private var counter: Counter? = null

    override fun onCreate() {
        super.onCreate()
        if (counter == null) {
            counter = Counter(INTERVAL)
            Log.d(TAG, "Counter created")
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        counter?.start()
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        counter?.stop()
        counter = null
    }

    override fun onBind(intent: Intent): IBinder? {
        Log.d(TAG, "Binder")
        return null
    }
}