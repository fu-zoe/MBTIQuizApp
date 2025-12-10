package com.example.mbtitestapp.model

data class MbtiProfile(
    val titleEn: String,
    val titleCn: String,
    val descriptionEn: String,
    val descriptionCn: String,
    val strengthsEn: List<String>,
    val strengthsCn: List<String>,
    val weaknessesEn: List<String>,
    val weaknessesCn: List<String>,
    val bestMatchEn: String,
    val bestMatchCn: String,
    val imageRes: Int
)
