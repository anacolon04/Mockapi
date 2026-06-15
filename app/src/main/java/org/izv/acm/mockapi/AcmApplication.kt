package org.izv.acm.mockapi

import android.app.Application
import org.izv.acm.mockapi.data.AppContainer
import org.izv.acm.mockapi.data.DefaultAppContainer

class AcmApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}