package test.com.domain_main.useCaseImpl

import test.com.domain_main.model.CourseModel
import test.com.domain_main.repository.CoursesRepository
import test.com.domain_main.useCase.ToggleCourseUseCase

class ToggleCourseUseCaseImpl(
    private val coursesRepository: CoursesRepository
) : ToggleCourseUseCase {
    override suspend fun toggleCourse(course: CourseModel) {
        if (course.isFavourite) {
            coursesRepository.removeCourseFromFavourites(course)
        } else {
            coursesRepository.saveInFavourites(course)
        }
    }
}