package test.com.it_courses.application

import android.app.Application
import com.github.terrakok.cicerone.Cicerone
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import test.com.data_main.di.dataMainModule
import test.com.it_courses.di.mainModule
import test.com.presentation_auth.di.authModule
import test.com.presentation_main.di.presentationMainModule

/**
 * Application class for managing global application state and dependencies.
 */
class MainApplication : Application(){

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MainApplication)
            modules(mainModule, authModule, presentationMainModule, dataMainModule)
        }
    }
}