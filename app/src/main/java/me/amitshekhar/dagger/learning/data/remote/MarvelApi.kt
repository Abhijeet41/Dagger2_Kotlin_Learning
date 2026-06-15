package me.amitshekhar.dagger.learning.data.remote

import me.amitshekhar.dagger.learning.data.remote.dto.HerosDtoItem
import retrofit2.http.GET



interface MarvelApi {
    @GET("marvel")
    suspend fun getHeroes(): List<HerosDtoItem>

}