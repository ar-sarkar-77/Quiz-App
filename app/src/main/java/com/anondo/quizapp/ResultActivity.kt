package com.anondo.quizapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.anondo.quizapp.databinding.ActivityMainBinding
import com.anondo.quizapp.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var score = intent.getIntExtra("score" , 0)

        binding.scores.text = "Your score : "+ score.toString()

    }

    override fun onBackPressed() {
        startActivity(Intent(this , MainActivity::class.java))
        finish()
    }
}