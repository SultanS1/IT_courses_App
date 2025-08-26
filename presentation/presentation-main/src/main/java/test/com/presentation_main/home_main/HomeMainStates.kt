package test.com.presentation_main.home_main

import test.com.core.architecture.BaseState
import test.com.presentation_main.CourseItem

sealed interface HomeMainStates: BaseState {

    data class ShowData(val data: List<CourseItem>) : HomeMainStates

    data class ShowError(val message: String) : HomeMainStates

    data object Loading : HomeMainStates
}