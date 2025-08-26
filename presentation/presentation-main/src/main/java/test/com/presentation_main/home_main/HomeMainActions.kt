package test.com.presentation_main.home_main

import test.com.core.architecture.BaseAction
import test.com.presentation_main.CourseItem

sealed interface HomeMainActions: BaseAction {

    data object LoadData : HomeMainActions

    data object SaveToFavourites : HomeMainActions

    data object GetSortedData : HomeMainActions

    data class SaveCourseInFavourites(val course: CourseItem) : HomeMainActions
}