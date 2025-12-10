package com.example.mbtitestapp.ui

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.mbtitestapp.R
import com.example.mbtitestapp.model.Question
import com.example.mbtitestapp.utils.Constants
import com.example.mbtitestapp.utils.LanguageManager   // ⭐ import language manager

class QuestionsActivity : AppCompatActivity(), View.OnClickListener {

    // UI elements
    private lateinit var textViewQuestion: TextView
    private lateinit var imgQuestion: ImageView
    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView
    private lateinit var nextButton: Button

    // Data
    private lateinit var userName: String
    private lateinit var questionsList: MutableList<Question>
    private lateinit var currentQuestion: Question
    private var currentQuestionIndex = 1

    // Option text views for easy resetting
    private val optionViews by lazy {
        listOf(textViewOptionOne, textViewOptionTwo, textViewOptionThree, textViewOptionFour)
    }

    private var selectedOptionValue: Char? = null      // MBTI letter for selected option
    private val mbtiCount = mutableMapOf<Char, Int>()  // Accumulated MBTI counts

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_questions)

        // Bind all views
        imgQuestion = findViewById(R.id.question_image)
        nextButton = findViewById(R.id.button_next)
        progressBar = findViewById(R.id.progressBar)
        textViewProgress = findViewById(R.id.text_view_progress)

        textViewQuestion = findViewById(R.id.question_text_view)
        textViewOptionOne = findViewById(R.id.text_view_option_one)
        textViewOptionTwo = findViewById(R.id.text_view_option_two)
        textViewOptionThree = findViewById(R.id.text_view_option_three)
        textViewOptionFour = findViewById(R.id.text_view_option_four)

        // Set listeners for options and next button
        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)
        nextButton.setOnClickListener(this)

        // Load question list
        questionsList = Constants.getQuestions()
        progressBar.max = questionsList.size

        Log.d("QuestionSize", "${questionsList.size}")

        // Load first question
        setQuestion()

        // Load username from Intent
        intent.getStringExtra(Constants.USER_NAME)?.let {
            userName = it
        }
    }

    /**
     * Loads question data into UI depending on selected language.
     */
    private fun setQuestion() {

        // Case: still within question list
        if (currentQuestionIndex < questionsList.size) {
            nextButton.text = if (LanguageManager.currentLanguage == "cn") "下一题" else "NEXT"

            currentQuestion = questionsList[currentQuestionIndex - 1]

            // Image and progress
            imgQuestion.setImageResource(currentQuestion.image)
            progressBar.progress = currentQuestionIndex
            textViewProgress.text = "$currentQuestionIndex/${progressBar.max}"

            // ⭐ Load English or Chinese text depending on language
            if (LanguageManager.currentLanguage == "cn") {
                textViewQuestion.text = currentQuestion.questionCn
                textViewOptionOne.text = currentQuestion.optionOneCn
                textViewOptionTwo.text = currentQuestion.optionTwoCn
                textViewOptionThree.text = currentQuestion.optionThreeCn
                textViewOptionFour.text = currentQuestion.optionFourCn
            } else {
                textViewQuestion.text = currentQuestion.questionEn
                textViewOptionOne.text = currentQuestion.optionOneEn
                textViewOptionTwo.text = currentQuestion.optionTwoEn
                textViewOptionThree.text = currentQuestion.optionThreeEn
                textViewOptionFour.text = currentQuestion.optionFourEn
            }

        } else {
            // Last screen → go to result
            nextButton.text = if (LanguageManager.currentLanguage == "cn") "完成" else "FINISH"

            val mbtiResult: String = getMbtiResult()

            Intent(this, ResultActivity::class.java).also {
                it.putExtra(Constants.USER_NAME, userName)
                it.putExtra(Constants.MBTI, mbtiResult)
                startActivity(it)
            }
        }

        resetOptionBg()
        selectedOptionValue = null
    }

    /**
     * Handles option selection visuals and stores selected MBTI letter.
     */
    private fun selectedOption(textView: TextView, optionIndex: Int) {
        resetOptionBg()

        textView.setTextColor(ContextCompat.getColor(this, R.color.option_selected_text))
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(this, R.drawable.selected_option_bg)

        selectedOptionValue = when (optionIndex) {
            1 -> currentQuestion.optionOneValue
            2 -> currentQuestion.optionTwoValue
            3 -> currentQuestion.optionThreeValue
            4 -> currentQuestion.optionFourValue
            else -> null
        }
    }

    /**
     * Resets all options to unselected style.
     */
    private fun resetOptionBg() {
        optionViews.forEach { option ->
            option.setTextColor(ContextCompat.getColor(this, R.color.option_default_text))
            option.typeface = Typeface.DEFAULT
            option.background =
                ContextCompat.getDrawable(this, R.drawable.default_option_bg)
        }
    }

    /**
     * Handles click events for all clickable UI elements.
     */
    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.text_view_option_one -> selectedOption(v as TextView, 1)
            R.id.text_view_option_two -> selectedOption(v as TextView, 2)
            R.id.text_view_option_three -> selectedOption(v as TextView, 3)
            R.id.text_view_option_four -> selectedOption(v as TextView, 4)

            R.id.button_next -> {
                if (selectedOptionValue == null) {
                    val msg = if (LanguageManager.currentLanguage == "cn")
                        "请选择一个选项"
                    else
                        "Please select an option"

                    Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
                } else {
                    updateMbtiCount(selectedOptionValue!!)
                    currentQuestionIndex++
                    setQuestion()
                }
            }
        }
    }

    /**
     * Tracks MBTI letter count across all questions.
     */
    private fun updateMbtiCount(letter: Char) {
        mbtiCount[letter] = (mbtiCount[letter] ?: 0) + 1
    }

    /**
     * Determines final MBTI type from recorded counts.
     */
    private fun getMbtiResult(): String {
        val first = if ((mbtiCount['E'] ?: 0) >= (mbtiCount['I'] ?: 0)) 'E' else 'I'
        val second = if ((mbtiCount['S'] ?: 0) >= (mbtiCount['N'] ?: 0)) 'S' else 'N'
        val third = if ((mbtiCount['T'] ?: 0) >= (mbtiCount['F'] ?: 0)) 'T' else 'F'
        val fourth = if ((mbtiCount['J'] ?: 0) >= (mbtiCount['P'] ?: 0)) 'J' else 'P'

        return "$first$second$third$fourth"
    }
}
