package com.example.pokeindex.network.models

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokemonListWrapper(
    val results: List<PokemonInfo>
)

@JsonClass(generateAdapter = true)
data class PokemonInfo(
    val name: String,
    val url: String
)