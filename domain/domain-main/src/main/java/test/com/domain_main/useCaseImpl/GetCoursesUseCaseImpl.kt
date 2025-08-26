package test.com.domain_main.useCaseImpl

import test.com.domain_main.model.CourseModel
import test.com.domain_main.repository.CoursesRepository
import test.com.domain_main.useCase.GetCoursesUseCase

class GetCoursesUseCaseImpl(private val repository: CoursesRepository): GetCoursesUseCase {
    override suspend fun laod(sorted: Boolean): List<CourseModel> {
        val remoteCourses = repository.getCourses()
        val favoriteIds = repository.getFromFavourites().map { it.id }.toSet()

        val courses = remoteCourses.map { course ->
            course.copy(isFavourite = course.id in favoriteIds)
        }

        return if (sorted) courses.sortedByDescending { it.publishDate } else courses
    }
}