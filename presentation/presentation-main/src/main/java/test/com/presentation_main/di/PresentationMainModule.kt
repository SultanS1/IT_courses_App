package test.com.presentation_main.di

import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module
import test.com.domain_main.useCase.GetCoursesUseCase
import test.com.domain_main.useCase.GetFavouritesUseCase
import test.com.domain_main.useCase.ToggleCourseUseCase
import test.com.domain_main.useCaseImpl.GetCoursesUseCaseImpl
import test.com.domain_main.useCaseImpl.GetFavouritesUseCaseImpl
import test.com.domain_main.useCaseImpl.ToggleCourseUseCaseImpl
import test.com.presentation_main.favourites.FavouritesViewModel
import test.com.presentation_main.home_main.HomeMainViewModel

val presentationMainModule = module {
    single<GetCoursesUseCase> { GetCoursesUseCaseImpl(get()) }
    single<GetFavouritesUseCase> { GetFavouritesUseCaseImpl(get()) }
    single<ToggleCourseUseCase> { ToggleCourseUseCaseImpl(get()) }
    viewModelOf(::HomeMainViewModel)
    viewModelOf(::FavouritesViewModel)
}