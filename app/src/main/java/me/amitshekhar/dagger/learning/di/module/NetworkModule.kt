package me.amitshekhar.dagger.learning.di.module

import android.content.Context
import com.bumptech.glide.integration.ktx.ExperimentGlideFlows
import dagger.Module
import dagger.Provides
import me.amitshekhar.dagger.learning.data.remote.MarvelApi
import me.amitshekhar.dagger.learning.data.repository.HerosRepositoryImpl
import me.amitshekhar.dagger.learning.di.ApplicationContext
import me.amitshekhar.dagger.learning.di.BaseUrl
import me.amitshekhar.dagger.learning.domain.HerosRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@OptIn(ExperimentGlideFlows::class)
@Module
class NetworkModule {

    @BaseUrl
    @Provides
    fun provideBaseUrl(): String = "https://simplifiedcoding.net/demos/"
    @Singleton
    @Provides
    fun provideOkhttp(
        @ApplicationContext context: Context
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(10, TimeUnit.SECONDS)
            .build()
    }

    @Singleton
    @Provides
    fun provideGson(): GsonConverterFactory {
        return GsonConverterFactory.create()
    }

    @Singleton
    @Provides
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        gsonConverterFactory: GsonConverterFactory,
       @BaseUrl baseUrl: String
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(gsonConverterFactory)
            .build()
    }

    @Singleton
    @Provides
    fun provideApiService(
        retrofit: Retrofit
    ): MarvelApi {
        return retrofit.create(MarvelApi::class.java)
    }

    @Singleton
    @Provides
    fun provideHeroRepository(
        api: MarvelApi,
        @ApplicationContext context: Context
    ) : HerosRepository {
        return HerosRepositoryImpl(
            api = api,
            context = context
        )
    }

}