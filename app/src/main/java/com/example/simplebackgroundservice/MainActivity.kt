package com.example.simplebackgroundservice

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.example.simplebackgroundservice.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding: ActivityMainBinding = DataBindingUtil.setContentView(
            this, R.layout.activity_main)

    }


    fun onStartClick(view: View) {
        val intent = Intent(this, SimpleService::class.java)
        startService(intent)
    }
    fun onStopClick(view: View) {
        val intent = Intent(this, SimpleService::class.java)
        stopService(intent)
    }

    fun onStartForeClick(view: View) {
        val intent = Intent(this, DownloadService::class.java)
        startService(intent)
    }
    fun onStopForeClick(view: View) {
        val intent = Intent(this, DownloadService::class.java)
        stopService(intent)
    }

    fun onBoundClick(view: View) {
        val intent = Intent(this, BoundActivity::class.java)
        startActivity(intent)
    }


}