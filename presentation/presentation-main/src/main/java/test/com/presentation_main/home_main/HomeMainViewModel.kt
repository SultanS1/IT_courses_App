package test.com.presentation_main.home_main

import test.com.core.architecture.BaseViewModel
import test.com.domain_main.useCase.GetCoursesUseCase
import test.com.domain_main.useCase.ToggleCourseUseCase
import test.com.presentation_main.CourseItem
import test.com.presentation_main.toCourseItem
import test.com.presentation_main.toCourseModel

class HomeMainViewModel(
    private val getCoursesUseCase: GetCoursesUseCase,
    private val toggleCourseUseCase: ToggleCourseUseCase
) : BaseViewModel<HomeMainStates, HomeMainActions>(HomeMainStates.Loading) {

    override fun submitAction(action: HomeMainActions) {
        when(action) {
            is HomeMainActions.LoadData -> getCourses()
            is HomeMainActions.SaveToFavourites -> {}
            is HomeMainActions.GetSortedData -> getCourses(true)
            is HomeMainActions.SaveCourseInFavourites -> saveInFavourites(action.course)
        }
    }

    private fun saveInFavourites(course: CourseItem) {
        launch {
            try {
                toggleCourseUseCase.toggleCourse(course.toCourseModel())
            } catch (t: Throwable) {
                _state.value = HomeMainStates.ShowError(t.localizedMessage.toString())
            } finally {
                getCourses()
            }
        }
    }

    private fun getCourses(sorted: Boolean = false) {
        launch {
            try {
                val result = getCoursesUseCase.laod(sorted).map { it.toCourseItem() }
                _state.value = HomeMainStates.ShowData(result)
            } catch (e: Exception) {
                _state.value = HomeMainStates.ShowError(e.localizedMessage.toString())
            }
        }
    }

}