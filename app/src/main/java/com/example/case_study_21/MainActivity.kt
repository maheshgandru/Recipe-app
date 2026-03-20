package com.example.recipeapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recipeapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val recipes = listOf(
            Recipe(
                "Pasta",
                R.drawable.recipe1,
                listOf("Pasta", "Salt", "Tomato Sauce"),
                listOf("Boil pasta", "Add sauce", "Serve hot")
            ),
            Recipe(
                "Pancakes",
                R.drawable.recipe2,
                listOf("Flour", "Milk", "Eggs"),
                listOf("Mix ingredients", "Cook on pan", "Serve with syrup")
            )
        )

        binding.recipeRecyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.recipeRecyclerView.adapter =
            RecipeAdapter(recipes)
    }
}