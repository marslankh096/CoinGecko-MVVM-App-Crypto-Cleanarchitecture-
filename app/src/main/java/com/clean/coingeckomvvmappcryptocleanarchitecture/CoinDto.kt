package com.clean.coingeckomvvmappcryptocleanarchitecture

import com.google.gson.annotations.SerializedName

data class CoinDto(
    @SerializedName("id") val id: String,
    @SerializedName("symbol") val symbol: String,
    @SerializedName("name") val name: String
) {
    fun toCoin(): Coin {
        return Coin(id, symbol, name)
    }
}
