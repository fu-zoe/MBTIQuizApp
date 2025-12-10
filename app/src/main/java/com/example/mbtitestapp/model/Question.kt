package com.example.mbtitestapp.model

/**
 * Data model for a bilingual MBTI question.
 * Each option contains English text, Chinese text, and its MBTI dimension value.
 */
data class Question(
    val id: Int,
    val image: Int,

    // Question text in English and Chinese
    val questionEn: String,
    val questionCn: String,

    // Option 1
    val optionOneEn: String,
    val optionOneCn: String,
    val optionOneValue: Char,

    // Option 2
    val optionTwoEn: String,
    val optionTwoCn: String,
    val optionTwoValue: Char,

    // Option 3
    val optionThreeEn: String,
    val optionThreeCn: String,
    val optionThreeValue: Char,

    // Option 4
    val optionFourEn: String,
    val optionFourCn: String,
    val optionFourValue: Char
)
