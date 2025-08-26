package test.com.presentation_main.favourites

import test.com.core.architecture.BaseAction
import test.com.presentation_main.CourseItem

sealed interface FavouritesActions : BaseAction {

    data object Load: FavouritesActions

    data class ToggleItem(val course: CourseItem) : FavouritesActions
}