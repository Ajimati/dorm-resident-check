package com.example.dorm.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("dorm-resident-check", "engine ready=$ok ($message)") }
    }
}
