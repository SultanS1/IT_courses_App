package test.com.presentation_main.favourites

import test.com.core.architecture.BaseState
import test.com.presentation_main.CourseItem

sealed interface FavouritesStates : BaseState {

    data object Loading: FavouritesStates

    data class ShowData(val favourites: List<CourseItem>) : FavouritesStates

    data class ShowError(val message: String) : FavouritesStates
}