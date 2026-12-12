package com.example.data.questions

/**
 * Puzzle rounds shown after every 5 quiz questions!
 * Includes Word Jumble, Number Sequence, and Match-the-Pair puzzles.
 */
object PuzzleBank {

    val wordJumbles: List<PuzzleChallenge.WordJumble> = listOf(
        PuzzleChallenge.WordJumble(
            id = "wj_1",
            answerWord = "PATNA",
            hintEn = "Capital city of Bihar on the banks of Ganga",
            hintHi = "गंगा किनारे बसी बिहार की राजधानी",
            hintHinglish = "Ganga kinare basi Bihar ki rajdhani"
        ),
        PuzzleChallenge.WordJumble(
            id = "wj_2",
            answerWord = "DHONI",
            hintEn = "India's famous 'Captain Cool' wicketkeeper",
            hintHi = "भारत के मशहूर 'कैप्टन कूल' क्रिकेटर",
            hintHinglish = "India ke famous 'Captain Cool' cricketer"
        ),
        PuzzleChallenge.WordJumble(
            id = "wj_3",
            answerWord = "MARS",
            hintEn = "The Red Planet in our solar system",
            hintHi = "सौरमंडल का 'लाल ग्रह'",
            hintHinglish = "Hamare solar system ka 'Red Planet'"
        ),
        PuzzleChallenge.WordJumble(
            id = "wj_4",
            answerWord = "SHOLAY",
            hintEn = "Classic Bollywood movie with Gabbar & Veeru",
            hintHi = "गब्बर और वीरू वाली मशहूर बॉलीवुड फिल्म",
            hintHinglish = "Gabbar aur Veeru wali classic Bollywood film"
        ),
        PuzzleChallenge.WordJumble(
            id = "wj_5",
            answerWord = "CHHATH",
            hintEn = "Bihar's grand festival dedicated to Surya Dev",
            hintHi = "सूर्य देव को समर्पित बिहार का महापर्व",
            hintHinglish = "Suraj Dev ko dedicated Bihar ka mahaparv"
        ),
        PuzzleChallenge.WordJumble(
            id = "wj_6",
            answerWord = "ISRO",
            hintEn = "India's space agency behind Chandrayaan-3",
            hintHi = "चंद्रयान-3 भेजने वाली भारत की अंतरिक्ष एजेंसी",
            hintHinglish = "Chandrayaan-3 bhejne wali Indian space agency"
        ),
        PuzzleChallenge.WordJumble(
            id = "wj_7",
            answerWord = "KOHLI",
            hintEn = "Indian batting superstar nicknamed 'Cheeku'",
            hintHi = "भारतीय क्रिकेट के 'किंग' बल्लेबाज",
            hintHinglish = "Indian cricket ke 'King' batsman"
        ),
        PuzzleChallenge.WordJumble(
            id = "wj_8",
            answerWord = "NALANDA",
            hintEn = "World-famous ancient university in Bihar",
            hintHi = "बिहार का विश्व प्रसिद्ध प्राचीन विश्वविद्यालय",
            hintHinglish = "Bihar ki world-famous ancient university"
        )
    )

    val numberSequences: List<PuzzleChallenge.NumberSequence> = listOf(
        PuzzleChallenge.NumberSequence(
            id = "ns_1",
            sequenceDisplay = "2, 6, 12, 20, 30, ?",
            promptEn = "Find the missing number in the pattern",
            promptHi = "इस पैटर्न में अगला नंबर खोजें",
            promptHinglish = "Is pattern mein '?' ki jagah kya aayega?",
            options = listOf(38, 40, 42, 44),
            correctIndex = 2
        ),
        PuzzleChallenge.NumberSequence(
            id = "ns_2",
            sequenceDisplay = "5, 11, 23, 47, ?",
            promptEn = "Double and add 1! What comes next?",
            promptHi = "दोगुना करके 1 जोड़ें! अगला नंबर क्या होगा?",
            promptHinglish = "Har baar double + 1! Agla number kya hoga?",
            options = listOf(93, 95, 96, 97),
            correctIndex = 1
        ),
        PuzzleChallenge.NumberSequence(
            id = "ns_3",
            sequenceDisplay = "1, 4, 9, 16, 25, ?",
            promptEn = "Spot the next square number",
            promptHi = "अगली वर्ग (Square) संख्या बताएं",
            promptHinglish = "Agla square number kaun sa hai?",
            options = listOf(32, 34, 36, 49),
            correctIndex = 2
        ),
        PuzzleChallenge.NumberSequence(
            id = "ns_4",
            sequenceDisplay = "3, 9, 27, 81, ?",
            promptEn = "Multiply by 3 each step!",
            promptHi = "हर कदम पर 3 से गुणा करें!",
            promptHinglish = "Har step mein 3 se multiply karo!",
            options = listOf(162, 243, 216, 256),
            correctIndex = 1
        ),
        PuzzleChallenge.NumberSequence(
            id = "ns_5",
            sequenceDisplay = "100, 95, 85, 70, ?",
            promptEn = "Subtract 5, 10, 15... what is next?",
            promptHi = "5, 10, 15 घटाते जाएं... अगला नंबर क्या है?",
            promptHinglish = "5, 10, 15 minus ho raha hai... next number?",
            options = listOf(50, 55, 45, 60),
            correctIndex = 0
        ),
        PuzzleChallenge.NumberSequence(
            id = "ns_6",
            sequenceDisplay = "1, 1, 2, 3, 5, 8, ?",
            promptEn = "Fibonacci magic! Add the last two numbers",
            promptHi = "पिछले दो नंबरों को जोड़ें! अगला क्या होगा?",
            promptHinglish = "Pichhle do numbers jodo! Agla kya hoga?",
            options = listOf(11, 12, 13, 15),
            correctIndex = 2
        )
    )

    val matchPairs: List<PuzzleChallenge.MatchPair> = listOf(
        PuzzleChallenge.MatchPair(
            id = "mp_1",
            titleEn = "Match State to Capital",
            titleHi = "राज्य को राजधानी से मिलाएं",
            titleHinglish = "State ko Capital se match karo",
            pairsEn = listOf(
                "Bihar" to "Patna",
                "Rajasthan" to "Jaipur",
                "Maharashtra" to "Mumbai"
            ),
            pairsHi = listOf(
                "बिहार" to "पटना",
                "राजस्थान" to "जयपुर",
                "महाराष्ट्र" to "मुंबई"
            )
        ),
        PuzzleChallenge.MatchPair(
            id = "mp_2",
            titleEn = "Match Legend to Nickname",
            titleHi = "खिलाड़ी को उपनाम से मिलाएं",
            titleHinglish = "Player ko Nickname se match karo",
            pairsEn = listOf(
                "Sachin" to "Master Blaster",
                "Dhoni" to "Captain Cool",
                "Dravid" to "The Wall"
            ),
            pairsHi = listOf(
                "सचिन" to "मास्टर ब्लास्टर",
                "धोनी" to "कैप्टन कूल",
                "द्रविड़" to "द वॉल"
            )
        ),
        PuzzleChallenge.MatchPair(
            id = "mp_3",
            titleEn = "Match Planet to Trait",
            titleHi = "ग्रह को उसकी खासियत से मिलाएं",
            titleHinglish = "Planet ko uski khasiyat se match karo",
            pairsEn = listOf(
                "Mars" to "Red Planet",
                "Saturn" to "Ringed Planet",
                "Jupiter" to "Largest Planet"
            ),
            pairsHi = listOf(
                "मंगल" to "लाल ग्रह",
                "शनि" to "छल्लों वाला ग्रह",
                "बृहस्पति" to "सबसे बड़ा ग्रह"
            )
        ),
        PuzzleChallenge.MatchPair(
            id = "mp_4",
            titleEn = "Match Bihar Gem to Place",
            titleHi = "बिहार की धरोहर को जगह से मिलाएं",
            titleHinglish = "Bihar ki pehchan ko jagah se match karo",
            pairsEn = listOf(
                "Shahi Litchi" to "Muzaffarpur",
                "Mahabodhi" to "Bodh Gaya",
                "Silk City" to "Bhagalpur"
            ),
            pairsHi = listOf(
                "शाही लीची" to "मुजफ्फरपुर",
                "महाबोधि" to "बोधगया",
                "सिल्क सिटी" to "भागलपुर"
            )
        )
    )

    fun nextPuzzle(roundIndex: Int): PuzzleChallenge {
        val all: List<PuzzleChallenge> = buildList {
            val max = maxOf(wordJumbles.size, numberSequences.size, matchPairs.size)
            for (i in 0 until max) {
                if (i < wordJumbles.size) add(wordJumbles[i])
                if (i < numberSequences.size) add(numberSequences[i])
                if (i < matchPairs.size) add(matchPairs[i])
            }
        }
        return all[roundIndex % all.size]
    }
}
