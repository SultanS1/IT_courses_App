package test.com.domain_main.useCaseImpl

import test.com.domain_main.model.CourseModel
import test.com.domain_main.repository.CoursesRepository
import test.com.domain_main.useCase.GetFavouritesUseCase

class GetFavouritesUseCaseImpl(private val repository: CoursesRepository) : GetFavouritesUseCase {
    override suspend fun laod(): List<CourseModel> {
        return repository.getFromFavourites()
    }
}