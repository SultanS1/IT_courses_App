package test.com.data_main.remote

import retrofit2.http.GET
import test.com.data_main.dto.CoursesResponse

interface CoursesApi {
    @GET("u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&export=download")
    suspend fun getCourses(): CoursesResponse
}