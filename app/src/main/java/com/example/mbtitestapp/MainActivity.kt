package com.example.mbtitestapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mbtitestapp.ui.QuestionsActivity
import com.example.mbtitestapp.utils.Constants
import com.example.mbtitestapp.utils.LanguageManager
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var titleText: TextView
    private lateinit var welcomeText: TextView
    private lateinit var hintText: TextView
    private lateinit var startButton: Button
    private lateinit var buttonEn: Button
    private lateinit var buttonCn: Button
    private lateinit var editTextName: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Bind UI elements from XML
        titleText = findViewById(R.id.quiz_app_title)
        welcomeText = findViewById(R.id.welcome_text)
        hintText = findViewById(R.id.hint_text)
        startButton = findViewById(R.id.button_start)
        editTextName = findViewById<TextInputEditText>(R.id.name)
        buttonEn = findViewById(R.id.button_en)
        buttonCn = findViewById(R.id.button_cn)

        // Apply current language settings to all UI text
        applyLanguage()

        // Switch to English
        buttonEn.setOnClickListener {
            LanguageManager.currentLanguage = "en"
            applyLanguage()
        }
        // 转换中文
        buttonCn.setOnClickListener {
            LanguageManager.currentLanguage = "cn"
            applyLanguage()
        }


        // Start button logic
        startButton.setOnClickListener {
            // Check if user entered a name
            if (editTextName.text.toString().isNotBlank()) {
                // Navigate to QuestionsActivity with username passed via Intent
                Intent(this, QuestionsActivity::class.java).also {
                    it.putExtra(Constants.USER_NAME, editTextName.text.toString())
                    startActivity(it)
                    finish()
                }
            } else {
                // Show message based on current language
                val msg = if (LanguageManager.currentLanguage == "en")
                    "Please enter your name"
                else
                    "请输入你的名字"

                Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
            }
        }
    }

    // Applies text values to UI components based on selected language
    private fun applyLanguage() {
        val lang = LanguageManager.currentLanguage

        if (lang == "en") {
            titleText.text = getString(R.string.mbti_test)
            welcomeText.text = getString(R.string.welcome)
            hintText.text = getString(R.string.please_enter_your_name)
            startButton.text = getString(R.string.start)
            editTextName.hint = getString(R.string.name)
            // Highlight selected language button
            buttonEn.alpha = 1.0f
            buttonCn.alpha = 0.5f
        } else {
            titleText.text = "MBTI 性格测试"
            welcomeText.text = "欢迎"
            hintText.text = "请输入你的名字"
            startButton.text = "开始"
            editTextName.hint = "名字"
            buttonEn.alpha = 0.5f
            buttonCn.alpha = 1.0f
        }
    }
}
