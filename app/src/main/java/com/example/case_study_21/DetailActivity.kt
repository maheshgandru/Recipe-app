package com.example.recipeapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recipeapp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get data from intent
        val name = intent.getStringExtra("name")
        val image = intent.getIntExtra("image", 0)
        val ingredients = intent.getStringArrayListExtra("ingredients")
        val steps = intent.getStringArrayListExtra("steps")

        // Set recipe name
        binding.detailName.text = name

        // Set local drawable image
        binding.detailImage.setImageResource(image)

        // Setup Ingredients RecyclerView
        binding.ingredientsRecycler.layoutManager =
            LinearLayoutManager(this)

        binding.ingredientsRecycler.adapter =
            SimpleStringAdapter(ingredients ?: listOf())

        // Setup Steps RecyclerView
        binding.stepsRecycler.layoutManager =
            LinearLayoutManager(this)

        binding.stepsRecycler.adapter =
            SimpleStringAdapter(steps ?: listOf())
    }
}