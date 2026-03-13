package com.example.sport4life

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainMenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)
    }

    // Обработчики для каждого пункта меню
    fun onClickExercises(view: View) {
        val intent = Intent(this, ExercisePlankActivity::class.java)
        startActivity(intent)
    }

    fun onClickStatistics(view: View) {
        val intent = Intent(this, StatsActivity::class.java)
        startActivity(intent)
    }

    fun onClickCoachHelp(view: View) {
        val intent = Intent(this, CoachHelpActivity::class.java)
        startActivity(intent)
    }

    fun onClickTips(view: View) {
        val intent = Intent(this, TipsActivity::class.java)
        startActivity(intent)
    }

    fun onClickProfile(view: View) {
        val intent = Intent(this, ProfileActivity::class.java)
        startActivity(intent)
    }
}