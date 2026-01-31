package com.example.coffeeshop_mvvm

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CoffeeAdapter(private val list: List<Coffee>) : RecyclerView.Adapter<CoffeeAdapter.ViewHolder>() {
    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val name: TextView = v.findViewById(R.id.tvCoffeeName)
        val price: TextView = v.findViewById(R.id.tvPrice)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int): ViewHolder {
        val view = LayoutInflater.from(p.context).inflate(R.layout.item_coffee, p, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(h: ViewHolder, p: Int) {
        h.name.text = list[p].name
        h.price.text = list[p].price
    }
    override fun getItemCount() = list.size
}