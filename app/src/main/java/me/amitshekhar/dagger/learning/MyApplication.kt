package me.amitshekhar.dagger.learning

import android.app.Application
import me.amitshekhar.dagger.learning.di.component.ApplicationComponent
import me.amitshekhar.dagger.learning.di.component.DaggerApplicationComponent
import me.amitshekhar.dagger.learning.di.module.ApplicationModule
import me.amitshekhar.dagger.learning.di.module.NetworkModule

class MyApplication : Application() {

    lateinit var applicationComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()
        getDependencies()
    }

    private fun getDependencies() {
        applicationComponent = DaggerApplicationComponent
            .builder()
            .applicationModule(ApplicationModule(this))
            .networkModule(NetworkModule())
            .build()
        applicationComponent.inject(this)
    }
}
