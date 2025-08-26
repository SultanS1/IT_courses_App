package test.com.presentation_main

import com.test.core.adapterDelegate.DelegateAdapterItem
import test.com.domain_main.model.CourseModel

data class CourseItem(
    val id: Int,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String,
    var isFavourite: Boolean
) : DelegateAdapterItem {
    override fun id(): Any {
        return id
    }

    override fun content(): Any {
        return text
    }
}


fun CourseModel.toCourseItem(): CourseItem {
    return CourseItem(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate,
        isFavourite = isFavourite
    )
}

fun CourseItem.toCourseModel(): CourseModel {
    return CourseModel(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate,
        isFavourite = isFavourite
    )
}