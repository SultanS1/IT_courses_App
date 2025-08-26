package test.com.presentation_auth.di

import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module
import test.com.presentation_auth.login.LoginViewModel

val authModule = module {
    viewModelOf(::LoginViewModel)

}