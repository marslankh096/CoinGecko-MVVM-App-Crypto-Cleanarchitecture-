package com.clean.coingeckomvvmappcryptocleanarchitecture
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val remoteDataSource: CoinRemoteDataSource
) : CoinRepository {

    override suspend fun getAllCoins(): List<Coin> {
        return remoteDataSource.fetchCoins().map { it.toCoin() }
    }
}
