package com.clean.coingeckomvvmappcryptocleanarchitecture

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoinsViewModel @Inject constructor(
    private val getCoinsUseCase: GetCoinsUseCase
) : ViewModel() {

    private val _coins = MutableLiveData<List<Coin>>()
    val coins: LiveData<List<Coin>> = _coins

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadCoins() {
        viewModelScope.launch {
            try {
                _coins.value = getCoinsUseCase()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}
