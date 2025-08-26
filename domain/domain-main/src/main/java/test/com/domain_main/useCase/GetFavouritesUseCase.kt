package test.com.domain_main.useCase

import test.com.domain_main.model.CourseModel

interface GetFavouritesUseCase {
    suspend fun laod(): List<CourseModel>
}