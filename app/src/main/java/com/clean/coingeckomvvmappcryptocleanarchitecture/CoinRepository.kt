package com.clean.coingeckomvvmappcryptocleanarchitecture

interface CoinRepository {
    suspend fun getAllCoins(): List<Coin>
}