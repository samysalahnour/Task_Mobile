package com.example.recipeapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.Task.RecipeAdapter
import com.example.Task.data.RecipeDatabase
import com.example.Task.ui.DetailsActivity
import com.example.task.R
import com.example.task.data.Recipe
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    lateinit var db: RecipeDatabase
    lateinit var list: MutableList<Recipe>
    lateinit var adapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = RecipeDatabase.getInstance(this)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etIngredients = findViewById<EditText>(R.id.etIngredients)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnShowAll = findViewById<Button>(R.id.btnShowAll)
        val btnFilter = findViewById<Button>(R.id.btnFilter)
        val spinner = findViewById<Spinner>(R.id.spinnerCategories)
        val listView = findViewById<ListView>(R.id.listRecipes)

        list = mutableListOf()
        adapter = RecipeAdapter(this, list)
        listView.adapter = adapter

        // Add Recipe
        btnAdd.setOnClickListener {
            val recipe = Recipe(
                title = etTitle.text.toString(),
                ingredients = etIngredients.text.toString(),
                category = etCategory.text.toString()
            )

            lifecycleScope.launch(Dispatchers.IO) {
                db.recipeDao().insert(recipe)
                loadCategories(spinner)
                loadAllRecipes()
            }
        }

        // Show All
        btnShowAll.setOnClickListener {
            lifecycleScope.launch { loadAllRecipes() }
        }

        // Filter
        btnFilter.setOnClickListener {
            val cat = spinner.selectedItem.toString()
            lifecycleScope.launch { loadByCategory(cat) }
        }

        // List item click
        listView.setOnItemClickListener { _, view, _, _ ->
            val recipe = view.tag as Recipe
            val i = Intent(this, DetailsActivity::class.java)
            i.putExtra("title", recipe.title)
            i.putExtra("ingredients", recipe.ingredients)
            i.putExtra("category", recipe.category)
            startActivity(i)
        }

        // Initial load
        lifecycleScope.launch { loadCategories(spinner); loadAllRecipes() }
    }

    suspend fun loadAllRecipes() {
        val data = db.recipeDao().getAll()
        withContext(Dispatchers.Main) {
            list.clear()
            list.addAll(data)
            adapter.notifyDataSetChanged()
        }
    }

    suspend fun loadByCategory(cat: String) {
        val data = db.recipeDao().getByCategory(cat)
        withContext(Dispatchers.Main) {
            list.clear()
            list.addAll(data)
            adapter.notifyDataSetChanged()
        }
    }

    suspend fun loadCategories(spinner: Spinner) {
        val data = db.recipeDao().getCategories()
        withContext(Dispatchers.Main) {
            val spinAdapter = ArrayAdapter(this@MainActivity,
                android.R.layout.simple_spinner_item, data)
            spinner.adapter = spinAdapter
        }
    }
}
