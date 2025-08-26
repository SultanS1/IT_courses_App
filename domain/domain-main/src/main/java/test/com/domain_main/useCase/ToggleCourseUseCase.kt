package test.com.domain_main.useCase

import test.com.domain_main.model.CourseModel

interface ToggleCourseUseCase {
    suspend fun toggleCourse(course :CourseModel)
}