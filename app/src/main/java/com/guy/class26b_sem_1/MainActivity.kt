package com.guy.class26b_sem_1

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.GsonBuilder
import com.guyi.class25b_sem_1.movie.MoviesController
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val moviesController = MoviesController()


        moviesController.getAllMovies(object : MoviesController.MyCallBack<ArrayList<Movie>> {
            override fun onSuccess(movies: ArrayList<Movie>) {
                for (movie in movies) {
                    Log.d("pttt", "A: $movie")
                }
                val x = 9
            }

            override fun onError(message: String?) {
                Log.d("pttt", message.toString())
                val x = 9
            }
        })

        Log.d("pttt", "- - - - - - - - - - - - - - - - ")


        moviesController.getMovie("uWcaqqs9", object : MoviesController.MyCallBack<Movie> {
            override fun onSuccess(movie: Movie) {
                Log.d("pttt", "B: $movie")
            }

            override fun onError(message: String?) {
                Log.d("pttt", message.toString())
            }
        })
    }


}