package com.collins.simba_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


//        finding ID's using finf view byiD from the layout
//        create a variable to store the button
        val recipe=findViewById<Button>(R.id.recipes)
//        set On Click listener
        recipe.setOnClickListener {
//            enable our intent
            val recipeIntent= Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(recipeIntent)

        }


//        Nutrition intent
        val nutrition=findViewById<Button>(R.id.advice)
        nutrition.setOnClickListener {
            val adviceIntent= Intent(applicationContext, NutritionalAdvice::class.java)
            startActivity(adviceIntent)
        }


//        meditation
        val meditation=findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val meditationIntent= Intent(applicationContext,Meditation::class.java )
        startActivity(meditationIntent)
        }

    }
}