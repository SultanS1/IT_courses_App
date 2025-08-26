package test.com.domain_main.repository

import test.com.domain_main.model.CourseModel

interface CoursesRepository {

    suspend fun getCourses(): List<CourseModel>

    suspend fun saveInFavourites(course: CourseModel)

    suspend fun getFromFavourites(): List<CourseModel>

    suspend fun removeCourseFromFavourites(course: CourseModel)
}