package com.example.simplebackgroundservice

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import com.example.simplebackgroundservice.databinding.ActivityBoundBinding

class BoundActivity : AppCompatActivity() {

    private lateinit var serviceConnection: ServiceConnection
    private var myService: SimpleService? = null
    private var isRunning = ObservableField<String>("False")

    lateinit var runnable: Runnable
    private var handler = Handler(Looper.myLooper()!!)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding: ActivityBoundBinding = DataBindingUtil.setContentView(
            this, R.layout.activity_bound)

        serviceConnection = object: ServiceConnection {
            override fun onServiceConnected(className: ComponentName, service: IBinder) {
                Log.d("COMP3018", "Service connected")
                val binder = service as SimpleService.LocalBinder
                myService = binder.getService()
            }

            override fun onServiceDisconnected(arg0: ComponentName) {
                Log.d("COMP3018", "Service disconnected")
            }
        }

        binding.isRunning = isRunning

        runnable = Runnable {
            val count = myService?.getCount().toString()
            binding.counter = "Counter: $count"
            handler.postDelayed(runnable, 500)
        }
        handler.postDelayed(runnable, 0)
    }

    override fun onStart() {
        super.onStart()
        // Bind to LocalService.
        Intent(this, SimpleService::class.java).also { intent ->
            bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)
        }
    }

    override fun onStop() {
        super.onStop()
        unbindService(serviceConnection)
    }

    fun onStartClick(view: View) {
        myService?.start()
        isRunning.set("True")
    }
    fun onStopClick(view: View) {
        myService?.stop()
        isRunning.set("False")
    }


}