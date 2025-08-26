package test.com.data_main.dto

import androidx.room.Entity
import androidx.room.PrimaryKey
import test.com.domain_main.model.CourseModel

@Entity(tableName = "favourite_courses")
class CourseEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String
)

fun CourseModel.toCourseEntity(): CourseEntity {
    return CourseEntity(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate
    )
}

fun CourseEntity.toCourseModel(): CourseModel {
    return CourseModel(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate,
        isFavourite = true
    )
}