package com.example.Task.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.task.data.Recipe

@Dao
interface RecipeDao {

    @Insert
    suspend fun insert(recipe: Recipe)

    @Query("SELECT * FROM recipes")
    suspend fun getAll(): List<Recipe>

    @Query("SELECT * FROM recipes WHERE category = :cat")
    suspend fun getByCategory(cat: String): List<Recipe>

    @Query("SELECT DISTINCT category FROM recipes")
    suspend fun getCategories(): List<String>
}
