package me.amitshekhar.dagger.learning.di.component

import android.content.Context
import dagger.Component
import me.amitshekhar.dagger.learning.MyApplication
import me.amitshekhar.dagger.learning.di.ApplicationContext
import me.amitshekhar.dagger.learning.di.BaseUrl
import me.amitshekhar.dagger.learning.di.module.ApplicationModule
import me.amitshekhar.dagger.learning.di.module.NetworkModule
import me.amitshekhar.dagger.learning.ui.main.MainActivity
import javax.inject.Singleton

@Singleton
@Component(modules = [ApplicationModule::class, NetworkModule::class])
interface ApplicationComponent {
    fun inject(application: MyApplication)
    fun inject(activity: MainActivity)

    @ApplicationContext
    fun getContext(): Context

    /*@BaseUrl
    fun getBaseurl(): String*/
}