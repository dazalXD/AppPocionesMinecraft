package com.example.consumodeapies.api

import com.example.consumodeapies.data.Ingredientes
import com.example.consumodeapies.data.Posion
import retrofit2.http.GET

interface ApiService {
    @GET("potions/ingredients")
    suspend fun getIngredients(): List<Ingredientes>

    @GET("potions/negative")
    suspend fun getNegativePotions(): List<Posion>
    @GET("potions/positive")
    suspend fun getPositivePotions(): List<Posion>

}