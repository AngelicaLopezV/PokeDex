package com.example.pokedex.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.pokedex.data.PokemonDatabase
import com.example.pokedex.data.PokemonEntity
import com.example.pokedex.data.PokemonRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class PokemonViewModel(app: Application) : AndroidViewModel(app) {
    private val db = Room.databaseBuilder(app, PokemonDatabase::class.java, "pokedex_cache.db").build()
    private val repository = PokemonRepository(db.pokemonDao())

    val pokemon = repository.observePokemon().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    private val _types = MutableStateFlow(listOf("Todos"))
    val types = _types.asStateFlow()
    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()
    private val _message = MutableStateFlow<String?>(null)
    val message = _message.asStateFlow()
    private val _selectedPokemon = MutableStateFlow<PokemonEntity?>(null)
    val selectedPokemon = _selectedPokemon.asStateFlow()

    init {
        viewModelScope.launch {
            _loading.value = true
            runCatching {
                repository.loadInitialData()
                _types.value = listOf("Todos") + repository.getTypes()
            }.onFailure {
                _message.value = "Sin conexión. Se muestran los datos guardados, si existen."
            }
            _loading.value = false
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _loading.value = true
            runCatching {
                repository.refresh()
                _types.value = listOf("Todos") + repository.getTypes()
                _message.value = "Pokédex actualizada."
            }.onFailure {
                _message.value = "No se pudo actualizar. Revisa tu conexión."
            }
            _loading.value = false
        }
    }

    fun openPokemon(id: Int) {
        viewModelScope.launch { _selectedPokemon.value = repository.getPokemon(id) }
    }

    fun closeDetail() { _selectedPokemon.value = null }
    fun dismissMessage() { _message.value = null }
}
