package com.guy.class26b_sem_1

class Movie {
    enum class GENRE {
        ACTION,
        HORROR,
        DRAMA,
        ANIMA,
        KIDS,
        COMEDY
    }

    var duration: Int = 0
    var actor: String? = null
    var genre: GENRE? = null
    var image: String? = null
    var isInNetflix: Boolean = false
    var rating: Double = 0.0
    var title: String? = null

    fun setDuration(duration: Int): Movie {
        this.duration = duration
        return this
    }

    fun setActor(actor: String?): Movie {
        this.actor = actor
        return this
    }

    fun setGenre(genre: GENRE?): Movie {
        this.genre = genre
        return this
    }

    fun setImage(image: String?): Movie {
        this.image = image
        return this
    }

    fun setInNetflix(inNetflix: Boolean): Movie {
        this.isInNetflix = inNetflix
        return this
    }

    fun setRating(rating: Double): Movie {
        this.rating = rating
        return this
    }

    fun setTitle(title: String?): Movie {
        this.title = title
        return this
    }

    override fun toString(): String {
        return "Movie(duration=$duration, actor=$actor, genre=$genre, image=$image, isInNetflix=$isInNetflix, rating=$rating, title=$title)"
    }


}