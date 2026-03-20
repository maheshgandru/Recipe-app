package com.example.recipeapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recipeapp.databinding.ItemRecipeBinding

class RecipeAdapter(private val recipeList: List<Recipe>) :
    RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    class RecipeViewHolder(val binding: ItemRecipeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val binding = ItemRecipeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RecipeViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return recipeList.size
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {

        val recipe = recipeList[position]

        // Set recipe name
        holder.binding.recipeName.text = recipe.name

        // Set local drawable image
        holder.binding.recipeImage.setImageResource(recipe.image)

        // Click → Open DetailActivity
        holder.itemView.setOnClickListener {

            val intent = Intent(holder.itemView.context, DetailActivity::class.java)

            intent.putExtra("name", recipe.name)
            intent.putExtra("image", recipe.image)
            intent.putStringArrayListExtra(
                "ingredients",
                ArrayList(recipe.ingredients)
            )
            intent.putStringArrayListExtra(
                "steps",
                ArrayList(recipe.steps)
            )

            holder.itemView.context.startActivity(intent)
        }
    }
}