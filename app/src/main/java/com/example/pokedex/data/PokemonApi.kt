package com.example.pokedex.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApi {
    @GET("pokemon")
    suspend fun getPokemonPage(@Query("limit") limit: Int = 151, @Query("offset") offset: Int = 0): PokemonListResponse

    @GET("pokemon/{name}")
    suspend fun getPokemon(@Path("name") name: String): PokemonResponse

    @GET("type")
    suspend fun getTypes(): TypeListResponse
}
data class TypeListResponse(val results: List<NamedResource>)
