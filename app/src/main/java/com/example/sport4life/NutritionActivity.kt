package com.example.sport4life

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class NutritionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nutrition)
    }

    fun onBackClick(view: View) {
        val intent = Intent(this, TipsActivity::class.java)
        startActivity(intent)
    }
}