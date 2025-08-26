package test.com.data_main.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import test.com.data_main.dto.CourseEntity

@Dao
interface FavouriteCoursesDao {
    @Query("SELECT * FROM favourite_courses")
    suspend fun getFavouriteCourses(): List<CourseEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourse(courses: CourseEntity)

    @Delete
    suspend fun removeCourse(courses: CourseEntity)
}