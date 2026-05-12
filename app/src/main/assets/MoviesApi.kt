package com.guy.class26b_sem_1


import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path


interface MoviesApi {

    @GET("raw/tY5Q7Bv6")
    fun loadMovies(): Call<ArrayList<Movie>>

    @GET("raw/{movieKey}")
    fun loadMovieByKey(@Path(value = "movieKey", encoded = true) movie_key: String): Call<Movie>
}