package ru.alexeyivannikov.lab23.network

import retrofit2.http.GET
import retrofit2.http.Query
import ru.alexeyivannikov.lab23.network.pojo.SearchResponseDto


interface ApiService {
    @GET("search/repositories")
    suspend fun searchRepositories(
        @Query("q") query: String
    ): SearchResponseDto
}