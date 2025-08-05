package org.regrv.pstore

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import org.regrv.pstore.di.mainModule

class PixelStoreApp : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@PixelStoreApp)

            modules(mainModule)
        }
    }
}