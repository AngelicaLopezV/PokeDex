package com.example.pokedex.data

import kotlinx.coroutines.flow.Flow
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PokemonRepository(private val dao: PokemonDao) {
    private val api: PokemonApi = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/api/v2/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PokemonApi::class.java)

    fun observePokemon(): Flow<List<PokemonEntity>> = dao.observeAll()

    suspend fun loadInitialData(forceRefresh: Boolean = false) {
        val cached = dao.getById(1)
        if (cached != null && !forceRefresh) return
        val list = api.getPokemonPage(limit = 151).results
        val details = list.mapNotNull { item ->
            runCatching { api.getPokemon(item.name).toEntity() }.getOrNull()
        }
        if (details.isNotEmpty()) dao.insertAll(details)
    }

    suspend fun refresh() {
        val list = api.getPokemonPage(limit = 151).results
        val details = list.mapNotNull { item ->
            runCatching { api.getPokemon(item.name).toEntity() }.getOrNull()
        }
        if (details.isNotEmpty()) dao.insertAll(details)
    }

    suspend fun getTypes(): List<String> =
        api.getTypes().results.map { it.name }.filterNot { it == "unknown" || it == "shadow" }.sorted()

    suspend fun getPokemon(id: Int): PokemonEntity? {
        dao.getById(id)?.let { return it }
        return runCatching { api.getPokemon(id.toString()).toEntity() }.getOrNull()
    }
}
