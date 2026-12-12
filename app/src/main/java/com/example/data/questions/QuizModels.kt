package com.example.data.questions

import com.example.data.local.AppLanguage

enum class QuizCategory(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val titleHinglish: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val subtitleHinglish: String
) {
    ALL_LEVEL(
        id = "level_mode",
        titleEn = "Level Mode (1–999)",
        titleHi = "लेवल मोड (1–999)",
        titleHinglish = "Level Mode (1–999)",
        subtitleEn = "Mix of all categories + rank up",
        subtitleHi = "सभी विषयों के सवाल + लेवल अप",
        subtitleHinglish = "Sabhi topics + level up"
    ),
    GK(
        id = "gk",
        titleEn = "General Knowledge",
        titleHi = "सामान्य ज्ञान",
        titleHinglish = "General Knowledge",
        subtitleEn = "World & smart trivia",
        subtitleHi = "दुनिया और रोचक तथ्य",
        subtitleHinglish = "Duniya aur smart facts"
    ),
    CRICKET(
        id = "cricket",
        titleEn = "Cricket",
        titleHi = "क्रिकेट",
        titleHinglish = "Cricket Dhamaka",
        subtitleEn = "IPL, World Cup & legends",
        subtitleHi = "आईपीएल, वर्ल्ड कप और रिकॉर्ड्स",
        subtitleHinglish = "IPL, World Cup & legends"
    ),
    BOLLYWOOD(
        id = "bollywood",
        titleEn = "Bollywood",
        titleHi = "बॉलीवुड",
        titleHinglish = "Bollywood Masala",
        subtitleEn = "Movies, songs & dialogues",
        subtitleHi = "फिल्में, गाने और डायलॉग",
        subtitleHinglish = "Movies, gaane aur dialogues"
    ),
    SCIENCE(
        id = "science",
        titleEn = "Science",
        titleHi = "विज्ञान",
        titleHinglish = "Science & Tech",
        subtitleEn = "Space, body & discoveries",
        subtitleHi = "अंतरिक्ष, शरीर और खोज",
        subtitleHinglish = "Space, body aur khoj"
    ),
    BIHAR_INDIA(
        id = "bihar_india",
        titleEn = "Bihar & India GK",
        titleHi = "बिहार और भारत GK",
        titleHinglish = "Bihar & India GK",
        subtitleEn = "History, heritage & states",
        subtitleHi = "इतिहास, संस्कृति और राज्य",
        subtitleHinglish = "Itihaas, virasat aur rajya"
    );

    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> titleEn
        AppLanguage.HINDI -> titleHi
        AppLanguage.HINGLISH -> titleHinglish
    }

    fun subtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> subtitleEn
        AppLanguage.HINDI -> subtitleHi
        AppLanguage.HINGLISH -> subtitleHinglish
    }
}

/**
 * Single quiz question with English, Hindi, and Hinglish text.
 * Aap aasani se naye QuizQuestion objects QuizQuestionBank.kt ke arrays mein add kar sakte hain.
 */
data class QuizQuestion(
    val id: String,
    val category: QuizCategory,
    val questionEn: String,
    val questionHi: String,
    val questionHinglish: String,
    val optionsEn: List<String>,
    val optionsHi: List<String>,
    val optionsHinglish: List<String> = optionsEn,
    val correctIndex: Int
) {
    fun text(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> questionEn
        AppLanguage.HINDI -> questionHi
        AppLanguage.HINGLISH -> questionHinglish
    }

    fun options(lang: AppLanguage): List<String> = when (lang) {
        AppLanguage.ENGLISH -> optionsEn
        AppLanguage.HINDI -> optionsHi
        AppLanguage.HINGLISH -> optionsHinglish
    }
}

sealed class PuzzleChallenge {
    abstract val id: String

    data class WordJumble(
        override val id: String,
        val answerWord: String, // Uppercase A-Z letters only
        val hintEn: String,
        val hintHi: String,
        val hintHinglish: String
    ) : PuzzleChallenge() {
        fun hint(lang: AppLanguage): String = when (lang) {
            AppLanguage.ENGLISH -> hintEn
            AppLanguage.HINDI -> hintHi
            AppLanguage.HINGLISH -> hintHinglish
        }
    }

    data class NumberSequence(
        override val id: String,
        val sequenceDisplay: String,
        val promptEn: String,
        val promptHi: String,
        val promptHinglish: String,
        val options: List<Int>,
        val correctIndex: Int
    ) : PuzzleChallenge() {
        fun prompt(lang: AppLanguage): String = when (lang) {
            AppLanguage.ENGLISH -> promptEn
            AppLanguage.HINDI -> promptHi
            AppLanguage.HINGLISH -> promptHinglish
        }
    }

    data class MatchPair(
        override val id: String,
        val titleEn: String,
        val titleHi: String,
        val titleHinglish: String,
        val pairsEn: List<Pair<String, String>>,
        val pairsHi: List<Pair<String, String>>
    ) : PuzzleChallenge() {
        fun title(lang: AppLanguage): String = when (lang) {
            AppLanguage.ENGLISH -> titleEn
            AppLanguage.HINDI -> titleHi
            AppLanguage.HINGLISH -> titleHinglish
        }

        fun pairs(lang: AppLanguage): List<Pair<String, String>> = when (lang) {
            AppLanguage.ENGLISH -> pairsEn
            AppLanguage.HINDI -> pairsHi
            AppLanguage.HINGLISH -> pairsEn
        }
    }
}
