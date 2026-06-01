package com.ai.advent.challenge.di

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ai.advent.challenge.BuildConfig
import com.ai.advent.challenge.data.dto.ChatRepository
import com.ai.advent.challenge.data.dto.OpenRouterApi
import com.ai.advent.challenge.presentation.MainViewModel
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

internal fun mainDIComponent(): MainDIComponent = MainDIComponentImpl()

internal interface MainDIComponent {

    fun vmFactory(): ViewModelProvider.Factory
}

internal class MainDIComponentImpl(
    private val module: MainDIModule = MainDIModuleImpl(),
) : MainDIComponent {

    override fun vmFactory(): ViewModelProvider.Factory {
        return viewModelFactory {
            addInitializer(MainViewModel::class) {
                MainViewModel(chatRepository = module.chatRepository())
            }
        }
    }
}

internal interface MainDIModule {

    fun chatRepository(): ChatRepository
}

internal class MainDIModuleImpl : MainDIModule {

    override fun chatRepository(): ChatRepository {
        val okHttpClient = provideOkHttpClient()
        val retrofit = provideRetrofit(okHttpClient)
        val api = provideApi(retrofit)
        return ChatRepository(api = api)
    }

    fun provideApi(retrofit: Retrofit): OpenRouterApi {
        return retrofit.create(OpenRouterApi::class.java)
    }

    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer ${BuildConfig.OPENROUTER_API_KEY}")
                    .addHeader("Content-Type", "application/json")
                    .build()

                chain.proceed(request)
            }
            .addInterceptor(
                HttpLoggingInterceptor()
                    .apply { level = HttpLoggingInterceptor.Level.BODY }
            )
            .build()
    }

    fun provideRetrofit(client: OkHttpClient): Retrofit {
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
        return Retrofit.Builder()
            .baseUrl("https://openrouter.ai/api/v1/")
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }
}