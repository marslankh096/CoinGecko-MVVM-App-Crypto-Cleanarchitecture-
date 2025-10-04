package com.clean.coingeckomvvmappcryptocleanarchitecture

import javax.inject.Inject

class CoinRemoteDataSource @Inject constructor(
    private val api: CoinGeckoApi
) {
    suspend fun fetchCoins(): List<CoinDto> = api.getCoins()
}
