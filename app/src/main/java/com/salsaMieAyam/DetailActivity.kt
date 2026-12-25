package com.salsaMieAyam

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.salsaMieAyam.databinding.ActivityDetailBinding

/**
 * DetailActivity - Shows detailed information about a selected dish
 * Displays full image, name, price, and complete description
 */
class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize view binding
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Enable back button in action bar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        
        // Get the dish ID from intent extras
        val dishId = intent.getIntExtra("dish_id", -1)
        
        // Find the dish in the repository
        val dish = DishRepository.getDishById(dishId)
        
        if (dish != null) {
            // Set the dish details in the views
            binding.detailDishImage.setImageResource(dish.imageResource)
            binding.detailDishName.text = dish.name
            binding.detailDishPrice.text = "Rp ${String.format("%,d", dish.price.toLong())}"
            binding.detailDishDescription.text = dish.description
            
            // Set the action bar title to the dish name
            supportActionBar?.title = dish.name
        } else {
            // If dish not found, show error
            supportActionBar?.title = "Dish Not Found"
        }
    }

    // Handle back button press
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
