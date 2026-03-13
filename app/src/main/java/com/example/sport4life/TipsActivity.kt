package com.example.sport4life

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class TipsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tips)
    }

    fun onNextClick(view: View) {
        val intent = Intent(this, NutritionActivity::class.java)
        startActivity(intent)
    }
}