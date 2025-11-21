package com.example.Task.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.task.R

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.details)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val tvIngredients = findViewById<TextView>(R.id.tvIngredients)

        tvTitle.text = intent.getStringExtra("title")
        tvCategory.text = intent.getStringExtra("category")
        tvIngredients.text = intent.getStringExtra("ingredients")
    }
}
