package com.anondo.quizapp

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat.startActivity
import androidx.lifecycle.ViewModel

class PlayVIewModel : ViewModel() {

    private var dataList = QuestionBank.question.shuffled()
    private var currentIndex = 0

    fun getCurrentQues() : Quiz{

        return dataList[currentIndex]

    }

    fun getNextQuestion() : Quiz?{
        currentIndex++

        return if (currentIndex < dataList.size){
            dataList[currentIndex]
        }else{
            null
        }

    }

}