package com.anondo.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.anondo.quizapp.databinding.ActivityMain2Binding
import com.anondo.quizapp.databinding.ActivityMainBinding

class MainActivity2 : AppCompatActivity() {
    private val viewModel : PlayVIewModel by viewModels()
    lateinit var binding: ActivityMain2Binding
    var ans : Int = 0
    var score = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        setQues()

    }

    fun setQues(){

        binding.radio.setOnCheckedChangeListener(null)

        var quiz = viewModel.getCurrentQues()

        binding.question.text = quiz.question

        binding.fristOption.text = quiz.options[0]
        binding.secondOption.text = quiz.options[1]
        binding.thirdOption.text = quiz.options[2]
        binding.fourthOption.text = quiz.options[3]
        binding.radio.clearCheck()

        ans = quiz.answer

        binding.radio.setOnCheckedChangeListener { group , checkedId ->

            var checkIdNum =( binding.radio.indexOfChild(findViewById(binding.radio.checkedRadioButtonId))) +1

            if (checkIdNum == ans){

                score++

                setNextQues()

            }
            else{
                resultIntent()
            }

        }

    }

    fun setNextQues(){

        val nextQues = viewModel.getNextQuestion()

        if (nextQues!=null){
            setQues()
        } else{
            resultIntent()
        }

    }

    fun resultIntent(){
        val resultIntents = Intent(this , ResultActivity::class.java)
        resultIntents.putExtra("score" , score)
        startActivity(resultIntents)
        finish()

    }

}