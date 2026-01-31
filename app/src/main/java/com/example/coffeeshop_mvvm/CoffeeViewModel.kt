package com.example.coffeeshop_mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CoffeeViewModel : ViewModel() {
    private val _coffeeList = MutableLiveData<List<Coffee>>()
    val coffeeList: LiveData<List<Coffee>> = _coffeeList

    init {
        // Diri nimo ibutang ang imong listahan sa kape
        _coffeeList.value = listOf(
            Coffee("Spanish Latte", "₱150"),
            Coffee("Caramel Macchiato", "₱165"),
            Coffee("Cold Brew", "₱130"),
            Coffee("Barako", "₱100")
        )
    }
}