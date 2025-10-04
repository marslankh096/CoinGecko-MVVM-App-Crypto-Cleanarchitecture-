package com.clean.coingeckomvvmappcryptocleanarchitecture

import javax.inject.Inject

class GetCoinsUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    suspend operator fun invoke(): List<Coin> = repository.getAllCoins()
}
