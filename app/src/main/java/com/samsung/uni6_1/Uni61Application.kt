package com.samsung.uni6_1

import android.app.Application
import com.samsung.uni6_1.di.AppContainer

class Uni61Application : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
