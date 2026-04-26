package com.example.pokeindex.network

import com.example.pokeindex.network.models.PokemonListWrapper
import retrofit2.http.GET

interface ApiService {
    @GET("pokemon/")
    suspend fun getPokemons() : PokemonListWrapper
}