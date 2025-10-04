package com.clean.coingeckomvvmappcryptocleanarchitecture

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CoinsAdapter : RecyclerView.Adapter<CoinsAdapter.CoinViewHolder>() {

    private var coins: List<Coin> = emptyList()

    fun setCoins(list: List<Coin>) {
        coins = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CoinViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_coin, parent, false)
        return CoinViewHolder(view)
    }

    override fun onBindViewHolder(holder: CoinViewHolder, position: Int) {
        val coin = coins[position]
        holder.name.text = coin.name
        holder.symbol.text = coin.symbol
    }

    override fun getItemCount(): Int = coins.size

    class CoinViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.coin_name)
        val symbol: TextView = itemView.findViewById(R.id.coin_symbol)
    }
}
