package com.example.pokedex.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

data class PokemonListResponse(val results: List<PokemonListItem>)
data class PokemonListItem(val name: String, val url: String)
data class PokemonTypeResponse(val pokemon: List<PokemonSlot>)
data class PokemonSlot(val pokemon: PokemonListItem)

data class PokemonResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val sprites: Sprites,
    val types: List<TypeSlot>,
    val stats: List<StatSlot>,
    val abilities: List<AbilitySlot>
)
data class Sprites(val front_default: String?)
data class TypeSlot(val type: NamedResource)
data class NamedResource(val name: String)
data class StatSlot(val base_stat: Int, val stat: NamedResource)
data class AbilitySlot(val ability: NamedResource)

@Entity(tableName = "pokemon")
data class PokemonEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val imageUrl: String?,
    val types: String,
    val height: Int,
    val weight: Int,
    val stats: String,
    val abilities: String,
    val updatedAt: Long = System.currentTimeMillis()
)

fun PokemonResponse.toEntity() = PokemonEntity(
    id = id,
    name = name.replaceFirstChar { it.uppercase() },
    imageUrl = sprites.front_default,
    types = types.joinToString(",") { it.type.name },
    height = height,
    weight = weight,
    stats = stats.joinToString(",") { "${it.stat.name}:${it.base_stat}" },
    abilities = abilities.joinToString(",") { it.ability.name }
)
