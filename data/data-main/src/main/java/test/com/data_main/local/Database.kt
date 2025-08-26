package test.com.data_main.local

import androidx.room.Database
import androidx.room.RoomDatabase
import test.com.data_main.dto.CourseEntity

@Database(entities = [CourseEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun courseDao(): FavouriteCoursesDao
}