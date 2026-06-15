package me.amitshekhar.dagger.learning.di.module

import android.content.Context
import dagger.Module
import dagger.Provides
import me.amitshekhar.dagger.learning.MyApplication
import me.amitshekhar.dagger.learning.di.ApplicationContext
import me.amitshekhar.dagger.learning.di.BaseUrl
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton


@Module
class ApplicationModule (
    private val application: MyApplication
) {

    @ApplicationContext
    @Provides
    fun provideContext(): Context {
        return application
    }



}