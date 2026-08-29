package com.example.myapplication

import android.app.Application
import com.example.myapplication.data.ServiceLocator

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        ServiceLocator.init(
            context = this,
            enableLogging = BuildConfig.DEBUG,
        )
    }
}
