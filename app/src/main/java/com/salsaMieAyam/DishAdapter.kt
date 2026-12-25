package com.salsaMieAyam

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.salsaMieAyam.databinding.ItemDishBinding

/**
 * Adapter for displaying a list of noodle dishes in a RecyclerView
 * Handles the creation and binding of dish items to their views
 */
class DishAdapter(
    private val dishes: List<NoodleDish>,
    private val onItemClick: (NoodleDish) -> Unit
) : RecyclerView.Adapter<DishAdapter.DishViewHolder>() {

    /**
     * ViewHolder that holds references to views for each dish item
     */
    inner class DishViewHolder(private val binding: ItemDishBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(dish: NoodleDish) {
            // Set the dish image
            binding.dishImage.setImageResource(dish.imageResource)
            
            // Set the dish name
            binding.dishName.text = dish.name
            
            // Set the dish price formatted as currency
            binding.dishPrice.text = "Rp ${String.format("%,d", dish.price.toLong())}"
            
            // Set click listener to navigate to detail screen
            binding.root.setOnClickListener {
                onItemClick(dish)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DishViewHolder {
        val binding = ItemDishBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DishViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DishViewHolder, position: Int) {
        holder.bind(dishes[position])
    }

    override fun getItemCount(): Int = dishes.size
}
