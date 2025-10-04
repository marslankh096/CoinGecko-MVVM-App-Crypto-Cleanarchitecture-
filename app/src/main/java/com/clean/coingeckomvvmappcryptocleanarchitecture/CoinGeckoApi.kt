package com.clean.coingeckomvvmappcryptocleanarchitecture

import retrofit2.http.GET

interface CoinGeckoApi {
    @GET("coins/list")
    suspend fun getCoins(): List<CoinDto>
}
