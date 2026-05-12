package com.guyi.class25b_sem_1.movie

import com.google.gson.GsonBuilder
import com.guy.class26b_sem_1.Movie
import com.guy.class26b_sem_1.MoviesApi
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MoviesController {

    interface MyCallBack<T> {
        fun onSuccess(t: T)
        fun onError(message: String?)
    }

    private val BASE_URL = "https://pastebin.com/"

    private fun getMoviesApi(): MoviesApi {
        val gson = GsonBuilder()
            .setLenient()
            .create()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

        return retrofit.create(MoviesApi::class.java)
    }

    fun getMovie(movieID: String, myCallBack: MyCallBack<Movie>?) {
        if (myCallBack == null) {
            return
        }

        val call: Call<Movie> = getMoviesApi().loadMovieByKey(movieID)

        call.enqueue(object : Callback<Movie> {
            override fun onResponse(call: Call<Movie>, response: Response<Movie>) {
                val movie: Movie? = response.body()

                if (movie == null) {
                    myCallBack.onError("Something went wrong")
                    return
                }

                myCallBack.onSuccess(movie)
            }

            override fun onFailure(call: Call<Movie>, throwable: Throwable) {
                myCallBack.onError(throwable.message)
            }
        })
    }

    fun getAllMovies(myCallBack: MyCallBack<ArrayList<Movie>>?) {
        if (myCallBack == null) {
            return
        }

        val call: Call<ArrayList<Movie>> = getMoviesApi().loadMovies()

        call.enqueue(object : Callback<ArrayList<Movie>> {
            override fun onResponse(
                call: Call<ArrayList<Movie>>,
                response: Response<ArrayList<Movie>>
            ) {
                if (!response.isSuccessful) {
                    myCallBack.onError(response.message())
                    return
                }

                val movies: ArrayList<Movie>? = response.body()

                if (movies == null) {
                    myCallBack.onError("Something went wrong")
                    return
                }

                myCallBack.onSuccess(movies)
            }

            override fun onFailure(call: Call<ArrayList<Movie>>, throwable: Throwable) {
                myCallBack.onError(throwable.message)
            }
        })
    }
}