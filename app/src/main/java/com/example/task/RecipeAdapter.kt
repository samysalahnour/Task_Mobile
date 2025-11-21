package com.example.Task

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.task.R
import com.example.task.data.Recipe

class RecipeAdapter(context: Context, recipes: List<Recipe>) :
    ArrayAdapter<Recipe>(context, 0, recipes) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val recipe = getItem(position)!!
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.list_item_recipe, parent, false)

        view.findViewById<TextView>(R.id.tvTitle).text = recipe.title
        view.findViewById<TextView>(R.id.tvCategory).text = recipe.category

        view.tag = recipe
        return view
    }
}
