package com.example.mbtitestapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mbtitestapp.MainActivity
import com.example.mbtitestapp.R
import com.example.mbtitestapp.utils.Constants
import com.example.mbtitestapp.utils.LanguageManager

class ResultActivity : AppCompatActivity() {

    // UI components
    private lateinit var imageResult: ImageView
    private lateinit var textMbtiTitle: TextView
    private lateinit var textMbtiDescription: TextView
    private lateinit var textStrengths: TextView
    private lateinit var textStrengthsTitle: TextView
    private lateinit var textWeaknesses: TextView
    private lateinit var textWeaknessesTitle: TextView

    private lateinit var textBestMatch: TextView
    private lateinit var textBestMatchTitle: TextView

    private lateinit var finishButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // Bind UI elements from XML
        imageResult = findViewById(R.id.image_result)
        textMbtiTitle = findViewById(R.id.text_mbti_title)
        textMbtiDescription = findViewById(R.id.text_mbti_description)
        textStrengths = findViewById(R.id.text_strengths)
        textStrengthsTitle = findViewById(R.id.text_strengths_title)
        textWeaknesses = findViewById(R.id.text_weaknesses)
        textWeaknessesTitle = findViewById(R.id.text_weaknesses_title)
        textBestMatch = findViewById(R.id.text_best_match)
        textBestMatchTitle = findViewById(R.id.text_best_match_title)
        finishButton = findViewById(R.id.button_finish)

        // Retrieve computed MBTI type from QuestionsActivity
        val mbtiType = intent.getStringExtra(Constants.MBTI) ?: return

        // Retrieve MBTI profile data from Constants
        val profile = Constants.mbtiProfiles[mbtiType]!!

        // Determine language from LanguageManager
        val isChinese = LanguageManager.currentLanguage == "cn"

        // --- Populate UI based on language ---
        textMbtiTitle.text = if (isChinese) profile.titleCn else profile.titleEn
        textMbtiDescription.text = if (isChinese) profile.descriptionCn else profile.descriptionEn

        textStrengths.text = if (isChinese)
            profile.strengthsCn.joinToString("\n• ", prefix = "• ")
        else
            profile.strengthsEn.joinToString("\n• ", prefix = "• ")

        textWeaknesses.text = if (isChinese)
            profile.weaknessesCn.joinToString("\n• ", prefix = "• ")
        else
            profile.weaknessesEn.joinToString("\n• ", prefix = "• ")

        textBestMatch.text = if (isChinese) profile.bestMatchCn else profile.bestMatchEn

        // Set MBTI result image
        imageResult.setImageResource(profile.imageRes)

        // Finish button returns to MainActivity
        finishButton.text = if (isChinese) "返回首页" else "FINISH"
        textStrengthsTitle.text = if (isChinese) "优势" else "Strengths"
        textWeaknessesTitle.text = if (isChinese) "劣势" else "Weaknesses"
        textBestMatchTitle.text = if (isChinese) "最佳匹配" else "Best Match"

        finishButton.setOnClickListener {
            Intent(this, MainActivity::class.java).also {
                startActivity(it)
                finish()
            }
        }
    }
}
