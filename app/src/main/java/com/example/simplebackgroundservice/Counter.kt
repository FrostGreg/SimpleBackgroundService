package com.example.simplebackgroundservice

import android.os.Binder
import android.util.Log

class Counter(private val intervalMillis: Long) {
    private var count: Int = 0
    private var isRunning: Boolean = false
    private val TAG = "COMP3018"

    fun start() {
        isRunning = true
        Thread {
            while (isRunning) {
                try {
                    Thread.sleep(intervalMillis)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
                count++
                Log.d(TAG, "Counter incremented... $count")
            }
        }.start()
    }

    fun stop() {
        isRunning = false
    }

    fun getCount(): Int {
        return count
    }
}