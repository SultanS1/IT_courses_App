package test.com.data_main.dto

import test.com.domain_main.model.CourseModel

data class CourseDto(
    val id: Int,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String
)

data class CoursesResponse(
    val courses: List<CourseDto>
)

fun CourseDto.toCourseModel(): CourseModel {
    return CourseModel(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate,
        isFavourite = false
    )
}