package test.com.data_main.di

import androidx.room.Room
import org.koin.dsl.module
import retrofit2.Retrofit
import test.com.data_main.local.AppDatabase
import test.com.data_main.remote.CoursesApi
import test.com.data_main.repository.CoursesRepositoryImpl
import test.com.domain_main.repository.CoursesRepository

val dataMainModule = module {
    single { getCoursesApi(get()) }
    single {
        Room.databaseBuilder(
            get(),
            AppDatabase::class.java,
            "app_database"
        ).build()
    }
    single { get<AppDatabase>().courseDao() }
    single <CoursesRepository>{ CoursesRepositoryImpl(get(), get()) }

}

fun getCoursesApi(retrofit: Retrofit): CoursesApi {
    return retrofit.create(CoursesApi::class.java)
}