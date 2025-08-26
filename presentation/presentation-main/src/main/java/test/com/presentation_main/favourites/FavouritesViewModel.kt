package test.com.presentation_main.favourites

import test.com.core.architecture.BaseViewModel
import test.com.domain_main.useCase.GetFavouritesUseCase
import test.com.domain_main.useCase.ToggleCourseUseCase
import test.com.presentation_main.toCourseItem
import test.com.presentation_main.toCourseModel

class FavouritesViewModel(
    private val getFavouritesUseCase: GetFavouritesUseCase,
    private val toggleCourseUseCase: ToggleCourseUseCase
) : BaseViewModel<FavouritesStates, FavouritesActions>(FavouritesStates.Loading) {
    override fun submitAction(action: FavouritesActions) {
        when (action) {
            is FavouritesActions.Load -> loadFavourites()
            is FavouritesActions.ToggleItem -> {
                launch {
                    try {
                        toggleCourseUseCase.toggleCourse(action.course.toCourseModel())
                    } catch (t: Throwable) {
                        _state.value = FavouritesStates.ShowError(t.localizedMessage)
                    } finally {
                        loadFavourites()
                    }
                }
            }
        }
    }

    private fun loadFavourites() {
        launch {
            try {
                val result = getFavouritesUseCase.laod().map { it.toCourseItem() }
                _state.value = FavouritesStates.ShowData(result)
            } catch (t: Throwable) {
                _state.value = FavouritesStates.ShowError(t.localizedMessage)
            }
        }
    }
}