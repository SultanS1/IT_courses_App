package test.com.it_courses.di

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import test.com.common.navigation.NavigationManager
import test.com.common.utils.Constants
import test.com.it_courses.appNavigation.NavigationManagerImpl
import java.util.concurrent.TimeUnit

val mainModule = module {
    single { getRetrofit() }
    single<NavigationManager> { NavigationManagerImpl() }
}

fun getRetrofit(): Retrofit {
    // Logger
    val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // OkHttpClient with timeouts + logger
    val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .addInterceptor(logging)
        .build()

    return Retrofit.Builder()
        .baseUrl(Constants.BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}