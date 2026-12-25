package com.salsaMieAyam

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.salsaMieAyam.databinding.ActivityMainBinding

/**
 * MainActivity - Main screen showing list of noodle dishes
 * Displays a RecyclerView with all available dishes
 * Clicking an item navigates to DetailActivity
 */
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize view binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Set the app title
        supportActionBar?.title = "SALSA MIE AYAM"
        
        // Get list of dishes from repository
        val dishes = DishRepository.getDishes()
        
        // Set up RecyclerView with LinearLayoutManager
        binding.dishesRecyclerView.layoutManager = LinearLayoutManager(this)
        
        // Create and set adapter with click listener
        val adapter = DishAdapter(dishes) { dish ->
            // Navigate to detail screen when item is clicked
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("dish_id", dish.id)
            }
            startActivity(intent)
        }
        binding.dishesRecyclerView.adapter = adapter
    }
}
