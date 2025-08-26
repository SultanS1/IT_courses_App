package test.com.data_main.repository

import test.com.data_main.dto.toCourseEntity
import test.com.data_main.dto.toCourseModel
import test.com.data_main.local.FavouriteCoursesDao
import test.com.data_main.remote.CoursesApi
import test.com.domain_main.model.CourseModel
import test.com.domain_main.repository.CoursesRepository

class CoursesRepositoryImpl(
    private val coursesApi: CoursesApi,
    private val favouritesDao: FavouriteCoursesDao
): CoursesRepository {
    override suspend fun getCourses(): List<CourseModel> {
        return coursesApi.getCourses().courses.map { it.toCourseModel() }
    }

    override suspend fun saveInFavourites(course: CourseModel) {
        favouritesDao.insertCourse(course.toCourseEntity())
    }

    override suspend fun getFromFavourites(): List<CourseModel> {
        return favouritesDao.getFavouriteCourses().map { it.toCourseModel() }
    }

    override suspend fun removeCourseFromFavourites(course: CourseModel) {
        favouritesDao.removeCourse(course.toCourseEntity())
    }
}