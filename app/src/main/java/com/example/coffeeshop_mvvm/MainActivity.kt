package com.example.coffeeshop_mvvm

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val viewModel: CoffeeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.rvCoffee)
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.coffeeList.observe(this) { list ->
            recyclerView.adapter = CoffeeAdapter(list)
        }
    }
}