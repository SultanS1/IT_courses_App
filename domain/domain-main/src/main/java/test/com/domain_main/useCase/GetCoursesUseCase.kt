package test.com.domain_main.useCase

import test.com.domain_main.model.CourseModel

interface GetCoursesUseCase {
    suspend fun laod(sorted: Boolean = false): List<CourseModel>
}