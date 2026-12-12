package com.example.data.questions

/**
 * ============================================================================
 * DIMAAG KA DAHI - QUESTION BANK
 * Naye sawal add karne ke liye neeche diye gaye category arrays mein item jodein.
 * Har category mein 16 sawal hain (Total: 80 curated sawal).
 * ============================================================================
 */
object QuizQuestionBank {

    // ------------------------------------------------------------------------
    // 1. GENERAL KNOWLEDGE (GK) - 16 Questions
    // ------------------------------------------------------------------------
    val gkQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "gk_1", category = QuizCategory.GK,
            questionEn = "Which is the largest ocean in the world?",
            questionHi = "दुनिया का सबसे बड़ा महासागर कौन सा है?",
            questionHinglish = "Duniya ka sabse bada mahasagar (ocean) kaun sa hai?",
            optionsEn = listOf("Atlantic Ocean", "Indian Ocean", "Pacific Ocean", "Arctic Ocean"),
            optionsHi = listOf("अटलांटिक महासागर", "हिंद महासागर", "प्रशांत महासागर", "आर्कटिक महासागर"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_2", category = QuizCategory.GK,
            questionEn = "Which country is known as the 'Land of the Rising Sun'?",
            questionHi = "किस देश को 'उगते सूरज की भूमि' कहा जाता है?",
            questionHinglish = "Kis desh ko 'Land of the Rising Sun' kaha jata hai?",
            optionsEn = listOf("China", "Japan", "South Korea", "Thailand"),
            optionsHi = listOf("चीन", "जापान", "दक्षिण कोरिया", "थाईलैंड"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "gk_3", category = QuizCategory.GK,
            questionEn = "What is the capital of Australia?",
            questionHi = "ऑस्ट्रेलिया की राजधानी क्या है?",
            questionHinglish = "Australia ki rajdhani (capital) kya hai?",
            optionsEn = listOf("Sydney", "Melbourne", "Canberra", "Perth"),
            optionsHi = listOf("सिडनी", "मेलबर्न", "कैनबरा", "पर्थ"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_4", category = QuizCategory.GK,
            questionEn = "How many continents are there on Earth?",
            questionHi = "पृथ्वी पर कुल कितने महाद्वीप हैं?",
            questionHinglish = "Prithvi par kul kitne continents (mahadweep) hain?",
            optionsEn = listOf("5", "6", "7", "8"),
            optionsHi = listOf("5", "6", "7", "8"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_5", category = QuizCategory.GK,
            questionEn = "Which is the smallest country in the world by area?",
            questionHi = "क्षेत्रफल के हिसाब से दुनिया का सबसे छोटा देश कौन सा है?",
            questionHinglish = "Area ke hisaab se duniya ka sabse chhota desh kaun sa hai?",
            optionsEn = listOf("Monaco", "Vatican City", "Maldives", "San Marino"),
            optionsHi = listOf("मोनाको", "वेटिकन सिटी", "मालदीव", "सैन मारिनो"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "gk_6", category = QuizCategory.GK,
            questionEn = "Who wrote the famous play 'Romeo and Juliet'?",
            questionHi = "प्रसिद्ध नाटक 'रोमियो और जूलियट' किसने लिखा था?",
            questionHinglish = "Famous play 'Romeo and Juliet' kisne likha tha?",
            optionsEn = listOf("Charles Dickens", "William Shakespeare", "Leo Tolstoy", "Mark Twain"),
            optionsHi = listOf("चार्ल्स डिकेंस", "विलियम शेक्सपियर", "लियो टॉल्स्टॉय", "मार्क ट्वेन"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "gk_7", category = QuizCategory.GK,
            questionEn = "Which river is the longest in the world?",
            questionHi = "दुनिया की सबसे लंबी नदी कौन सी है?",
            questionHinglish = "Duniya ki sabse lambi nadi (river) kaun si hai?",
            optionsEn = listOf("Amazon", "Nile", "Ganga", "Mississippi"),
            optionsHi = listOf("अमेज़न", "नील", "गंगा", "मिसिसिपी"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "gk_8", category = QuizCategory.GK,
            questionEn = "What is the currency of Japan?",
            questionHi = "जापान की मुद्रा (Currency) क्या है?",
            questionHinglish = "Japan ki currency kya hai?",
            optionsEn = listOf("Won", "Yuan", "Yen", "Ringgit"),
            optionsHi = listOf("वॉन", "युआन", "येन", "रिंगित"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_9", category = QuizCategory.GK,
            questionEn = "In which year did World War II end?",
            questionHi = "द्वितीय विश्व युद्ध किस वर्ष समाप्त हुआ था?",
            questionHinglish = "Second World War kis saal khatam hua tha?",
            optionsEn = listOf("1942", "1945", "1947", "1950"),
            optionsHi = listOf("1942", "1945", "1947", "1950"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "gk_10", category = QuizCategory.GK,
            questionEn = "Which desert is the largest hot desert in the world?",
            questionHi = "दुनिया का सबसे बड़ा गर्म मरुस्थल (Desert) कौन सा है?",
            questionHinglish = "Duniya ka sabse bada hot desert kaun sa hai?",
            optionsEn = listOf("Thar", "Gobi", "Sahara", "Kalahari"),
            optionsHi = listOf("थार", "गोबी", "सहारा", "कालाहारी"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_11", category = QuizCategory.GK,
            questionEn = "Which animal is known as the 'Ship of the Desert'?",
            questionHi = "किस जानवर को 'रेगिस्तान का जहाज' कहा जाता है?",
            questionHinglish = "Kis janwar ko 'Registaan ka Jahaaj' kaha jata hai?",
            optionsEn = listOf("Horse", "Camel", "Elephant", "Donkey"),
            optionsHi = listOf("घोड़ा", "ऊँट", "हाथी", "गधा"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "gk_12", category = QuizCategory.GK,
            questionEn = "How many players are on a standard Chess board at the start?",
            questionHi = "शतरंज (Chess) की शुरुआत में बोर्ड पर कुल कितने मोहरे होते हैं?",
            questionHinglish = "Chess game start hone par board par kul kitne pieces hote hain?",
            optionsEn = listOf("16", "24", "32", "36"),
            optionsHi = listOf("16", "24", "32", "36"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_13", category = QuizCategory.GK,
            questionEn = "Which mountain peak is the highest in the world?",
            questionHi = "दुनिया की सबसे ऊँची पर्वत चोटी कौन सी है?",
            questionHinglish = "Duniya ki sabse oonchi mountain peak kaun si hai?",
            optionsEn = listOf("K2", "Kanchenjunga", "Mount Everest", "Makalu"),
            optionsHi = listOf("K2", "कंचनजंगा", "माउंट एवरेस्ट", "मकालू"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_14", category = QuizCategory.GK,
            questionEn = "On which date is World Environment Day celebrated?",
            questionHi = "विश्व पर्यावरण दिवस किस तारीख को मनाया जाता है?",
            questionHinglish = "World Environment Day kis date ko manaya jata hai?",
            optionsEn = listOf("22 April", "5 June", "16 September", "11 July"),
            optionsHi = listOf("22 अप्रैल", "5 जून", "16 सितंबर", "11 जुलाई"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "gk_15", category = QuizCategory.GK,
            questionEn = "Which famous monument is located in Agra?",
            questionHi = "आगरा में कौन सा प्रसिद्ध स्मारक स्थित है?",
            questionHinglish = "Agra mein kaun sa famous monument hai?",
            optionsEn = listOf("Qutub Minar", "Hawa Mahal", "Taj Mahal", "Charminar"),
            optionsHi = listOf("कुतुब मीनार", "हवा महल", "ताजमहल", "चारमीनार"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "gk_16", category = QuizCategory.GK,
            questionEn = "Which is the fastest land animal in the world?",
            questionHi = "दुनिया का सबसे तेज दौड़ने वाला स्थलीय जानवर कौन सा है?",
            questionHinglish = "Zameen par sabse tez daudne wala janwar kaun sa hai?",
            optionsEn = listOf("Lion", "Cheetah", "Leopard", "Tiger"),
            optionsHi = listOf("शेर", "चीता", "तेंदुआ", "बाघ"),
            correctIndex = 1
        )
    )

    // ------------------------------------------------------------------------
    // 2. CRICKET - 16 Questions
    // ------------------------------------------------------------------------
    val cricketQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "cr_1", category = QuizCategory.CRICKET,
            questionEn = "Who is known as the 'God of Cricket'?",
            questionHi = "'क्रिकेट के भगवान' के नाम से किसे जाना जाता है?",
            questionHinglish = "'God of Cricket' ke naam se kise jana jata hai?",
            optionsEn = listOf("Virat Kohli", "Sachin Tendulkar", "MS Dhoni", "Kapil Dev"),
            optionsHi = listOf("विराट कोहली", "सचिन तेंदुलकर", "एमएस धोनी", "कपिल देव"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_2", category = QuizCategory.CRICKET,
            questionEn = "In which year did India win its first ODI Cricket World Cup?",
            questionHi = "भारत ने अपना पहला ODI क्रिकेट वर्ल्ड कप किस वर्ष जीता था?",
            questionHinglish = "India ne apna pehla ODI World Cup kis saal jeeta tha?",
            optionsEn = listOf("1979", "1983", "2007", "2011"),
            optionsHi = listOf("1979", "1983", "2007", "2011"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_3", category = QuizCategory.CRICKET,
            questionEn = "Which Indian bowler was the first to take a hat-trick in Test cricket?",
            questionHi = "टेस्ट क्रिकेट में हैट्रिक लेने वाले पहले भारतीय गेंदबाज कौन थे?",
            questionHinglish = "Test cricket mein hat-trick lene wale pehle Indian bowler kaun the?",
            optionsEn = listOf("Anil Kumble", "Harbhajan Singh", "Jasprit Bumrah", "Irfan Pathan"),
            optionsHi = listOf("अनिल कुंबले", "हरभजन सिंह", "जसप्रीत बुमराह", "इरफान पठान"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_4", category = QuizCategory.CRICKET,
            questionEn = "How many balls are bowled in one standard over in cricket?",
            questionHi = "क्रिकेट के एक ओवर में कितनी वैध गेंदें फेंकी जाती हैं?",
            questionHinglish = "Cricket ke ek normal over mein kitni balls hoti hain?",
            optionsEn = listOf("4", "5", "6", "8"),
            optionsHi = listOf("4", "5", "6", "8"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "cr_5", category = QuizCategory.CRICKET,
            questionEn = "Who hit 6 sixes in an over against England in the 2007 T20 World Cup?",
            questionHi = "2007 T20 वर्ल्ड कप में इंग्लैंड के खिलाफ एक ओवर में 6 छक्के किसने लगाए थे?",
            questionHinglish = "2007 T20 World Cup mein ek over mein 6 sixes kisne maare the?",
            optionsEn = listOf("MS Dhoni", "Yuvraj Singh", "Virender Sehwag", "Rohit Sharma"),
            optionsHi = listOf("एमएस धोनी", "युवराज सिंह", "वीरेंद्र सहवाग", "रोहित शर्मा"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_6", category = QuizCategory.CRICKET,
            questionEn = "Which IPL team won the trophy 5 times under MS Dhoni's captaincy?",
            questionHi = "एमएस धोनी की कप्तानी में किस IPL टीम ने 5 बार ट्रॉफी जीती?",
            questionHinglish = "MS Dhoni ki captaincy mein kis IPL team ne 5 baar trophy jeeti?",
            optionsEn = listOf("Mumbai Indians", "Chennai Super Kings", "Kolkata Knight Riders", "Rajasthan Royals"),
            optionsHi = listOf("मुंबई इंडियंस", "चेन्नई सुपर किंग्स", "कोलकाता नाइट राइडर्स", "राजस्थान रॉयल्स"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_7", category = QuizCategory.CRICKET,
            questionEn = "What is the highest individual score in ODI cricket (264 runs) held by?",
            questionHi = "ODI क्रिकेट में सर्वाधिक व्यक्तिगत स्कोर (264 रन) किस खिलाड़ी के नाम है?",
            questionHinglish = "ODI cricket mein sabse bada individual score (264 runs) kisne banaya?",
            optionsEn = listOf("Virat Kohli", "Rohit Sharma", "Chris Gayle", "Martin Guptill"),
            optionsHi = listOf("विराट कोहली", "रोहित शर्मा", "क्रिस गेल", "मार्टिन गुप्टिल"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_8", category = QuizCategory.CRICKET,
            questionEn = "What is the length of a cricket pitch between the two wickets?",
            questionHi = "क्रिकेट पिच की लंबाई दोनों विकेटों के बीच कितनी होती है?",
            questionHinglish = "Cricket pitch ki length dono wickets ke beech kitni hoti hai?",
            optionsEn = listOf("18 yards", "20 yards", "22 yards", "24 yards"),
            optionsHi = listOf("18 गज", "20 गज", "22 गज", "24 गज"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "cr_9", category = QuizCategory.CRICKET,
            questionEn = "Which Indian cricketer is nicknamed 'Captain Cool'?",
            questionHi = "किस भारतीय क्रिकेटर को 'कैप्टन कूल' कहा जाता है?",
            questionHinglish = "Kis Indian cricketer ko 'Captain Cool' kaha jata hai?",
            optionsEn = listOf("Sourav Ganguly", "MS Dhoni", "Rahul Dravid", "Hardik Pandya"),
            optionsHi = listOf("सौरव गांगुली", "एमएस धोनी", "राहुल द्रविड़", "हार्दिक पांड्या"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_10", category = QuizCategory.CRICKET,
            questionEn = "Who is the first Indian batsman to score a triple century in Test cricket?",
            questionHi = "टेस्ट क्रिकेट में तिहरा शतक (300) लगाने वाले पहले भारतीय बल्लेबाज कौन हैं?",
            questionHinglish = "Test cricket mein triple century maarne wale pehle Indian kaun hain?",
            optionsEn = listOf("Sachin Tendulkar", "Virender Sehwag", "Karun Nair", "Sunil Gavaskar"),
            optionsHi = listOf("सचिन तेंदुलकर", "वीरेंद्र सहवाग", "करुण नायर", "सुनील गावस्कर"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_11", category = QuizCategory.CRICKET,
            questionEn = "Which country won the ICC T20 World Cup 2024?",
            questionHi = "ICC T20 वर्ल्ड कप 2024 किस देश ने जीता?",
            questionHinglish = "ICC T20 World Cup 2024 kis desh ne jeeta?",
            optionsEn = listOf("Australia", "South Africa", "India", "England"),
            optionsHi = listOf("ऑस्ट्रेलिया", "दक्षिण अफ्रीका", "भारत", "इंग्लैंड"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "cr_12", category = QuizCategory.CRICKET,
            questionEn = "In which Indian city is Eden Gardens stadium located?",
            questionHi = "ईडन गार्डन्स स्टेडियम भारत के किस शहर में स्थित है?",
            questionHinglish = "Eden Gardens stadium India ke kis shahar mein hai?",
            optionsEn = listOf("Mumbai", "Kolkata", "Chennai", "Delhi"),
            optionsHi = listOf("मुंबई", "कोलकाता", "चेन्नई", "दिल्ली"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_13", category = QuizCategory.CRICKET,
            questionEn = "Who is known as 'The Wall' in Indian cricket?",
            questionHi = "भारतीय क्रिकेट में 'द वॉल' (The Wall) के नाम से किसे जाना जाता है?",
            questionHinglish = "Indian cricket mein 'The Wall' kise kaha jata hai?",
            optionsEn = listOf("VVS Laxman", "Rahul Dravid", "Cheteshwar Pujara", "Gautam Gambhir"),
            optionsHi = listOf("वीवीएस लक्ष्मण", "राहुल द्रविड़", "चेतेश्वर पुजारा", "गौतम गंभीर"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_14", category = QuizCategory.CRICKET,
            questionEn = "Which bowler holds the record for most wickets in Test cricket (800)?",
            questionHi = "टेस्ट क्रिकेट में सर्वाधिक 800 विकेट लेने का रिकॉर्ड किस गेंदबाज के नाम है?",
            questionHinglish = "Test cricket mein sabse zyada 800 wickets kis bowler ne liye hain?",
            optionsEn = listOf("Shane Warne", "Muttiah Muralitharan", "James Anderson", "Anil Kumble"),
            optionsHi = listOf("शेन वॉर्न", "मुथैया मुरलीधरन", "जेम्स एंडरसन", "अनिल कुंबले"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_15", category = QuizCategory.CRICKET,
            questionEn = "Who was the captain of India when they won the 2011 ODI World Cup?",
            questionHi = "2011 ODI वर्ल्ड कप जीतने वाली भारतीय टीम के कप्तान कौन थे?",
            questionHinglish = "2011 ODI World Cup jeetne wali Indian team ke captain kaun the?",
            optionsEn = listOf("Virat Kohli", "MS Dhoni", "Yuvraj Singh", "Gautam Gambhir"),
            optionsHi = listOf("विराट कोहली", "एमएस धोनी", "युवराज सिंह", "गौतम गंभीर"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "cr_16", category = QuizCategory.CRICKET,
            questionEn = "What does 'LBW' stand for in cricket?",
            questionHi = "क्रिकेट में 'LBW' का पूरा नाम क्या है?",
            questionHinglish = "Cricket mein 'LBW' ka full form kya hota hai?",
            optionsEn = listOf("Long Bat Wicket", "Leg Before Wicket", "Left Ball Wide", "Line Behind Wicket"),
            optionsHi = listOf("लॉन्ग बैट विकेट", "लेग बिफोर विकेट", "लेफ्ट बॉल वाइड", "लाइन बिहाइंड विकेट"),
            correctIndex = 1
        )
    )

    // ------------------------------------------------------------------------
    // 3. BOLLYWOOD - 16 Questions
    // ------------------------------------------------------------------------
    val bollywoodQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "bw_1", category = QuizCategory.BOLLYWOOD,
            questionEn = "Who played the iconic role of 'Gabbar Singh' in Sholay?",
            questionHi = "फिल्म 'शोले' में 'गब्बर सिंह' का मशहूर किरदार किसने निभाया था?",
            questionHinglish = "Sholay movie mein 'Gabbar Singh' ka iconic role kisne play kiya tha?",
            optionsEn = listOf("Amrish Puri", "Amjad Khan", "Pran", "Danny Denzongpa"),
            optionsHi = listOf("अमरीश पुरी", "अमजद खान", "प्राण", "डैनी डेन्जोंगपा"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_2", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which movie features the famous character 'Rancho' (Phunsukh Wangdu)?",
            questionHi = "मशहूर किरदार 'रैंचो' (फुंसुक वांगडू) किस फिल्म में है?",
            questionHinglish = "Famous character 'Rancho' (Phunsukh Wangdu) kis movie mein hai?",
            optionsEn = listOf("PK", "3 Idiots", "Dangal", "Taare Zameen Par"),
            optionsHi = listOf("पीके", "3 इडियट्स", "दंगल", "तारे जमीन पर"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_3", category = QuizCategory.BOLLYWOOD,
            questionEn = "Complete the dialogue: 'Mogambo ______ hua!'",
            questionHi = "डायलॉग पूरा करें: 'मोगैम्बो ______ हुआ!'",
            questionHinglish = "Dialogue poora karo: 'Mogambo ______ hua!'",
            optionsEn = listOf("Naraz", "Khush", "Hairaan", "Pagal"),
            optionsHi = listOf("नाराज", "खुश", "हैरान", "पागल"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_4", category = QuizCategory.BOLLYWOOD,
            questionEn = "Who directed the blockbuster movie 'Lagaan'?",
            questionHi = "सुपरहिट फिल्म 'लगान' के निर्देशक (Director) कौन थे?",
            questionHinglish = "Superhit movie 'Lagaan' ke director kaun the?",
            optionsEn = listOf("Rajkumar Hirani", "Ashutosh Gowariker", "Karan Johar", "Yash Chopra"),
            optionsHi = listOf("राजकुमार हिरानी", "आशुतोष गोवारिकर", "करण जौहर", "यश चोपड़ा"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_5", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which actor played 'Munna Bhai' in Munna Bhai M.B.B.S.?",
            questionHi = "मुन्ना भाई M.B.B.S. में 'मुन्ना भाई' का किरदार किसने निभाया?",
            questionHinglish = "Munna Bhai M.B.B.S. mein 'Munna Bhai' ka role kisne kiya tha?",
            optionsEn = listOf("Arshad Warsi", "Sanjay Dutt", "Salman Khan", "Anil Kapoor"),
            optionsHi = listOf("अरशद वारसी", "संजय दत्त", "सलमान खान", "अनिल कपूर"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_6", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which Bollywood singer is known as the 'Nightingale of India'?",
            questionHi = "किस बॉलीवुड गायिका को 'भारत की स्वर कोकिला' कहा जाता है?",
            questionHinglish = "Kis Bollywood singer ko 'Swar Kokila' kaha jata hai?",
            optionsEn = listOf("Asha Bhosle", "Lata Mangeshkar", "Shreya Ghoshal", "Alka Yagnik"),
            optionsHi = listOf("आशा भोसले", "लता मंगेशकर", "श्रेया घोषाल", "अलका याग्निक"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_7", category = QuizCategory.BOLLYWOOD,
            questionEn = "In 'Hera Pheri', what is the famous character name of Paresh Rawal?",
            questionHi = "'हेरा फेरी' में परेश रावल के मशहूर किरदार का नाम क्या है?",
            questionHinglish = "'Hera Pheri' mein Paresh Rawal ke famous character ka naam kya hai?",
            optionsEn = listOf("Raju", "Shyam", "Baburao Ganpatrao Apte", "Kachra Seth"),
            optionsHi = listOf("राजू", "श्याम", "बाबूराव गणपतराव आप्टे", "कचरा सेठ"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "bw_8", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which film won the Oscar for Best Original Song ('Naatu Naatu')?",
            questionHi = "किस भारतीय फिल्म के गाने 'नाटू नाटू' ने ऑस्कर पुरस्कार जीता?",
            questionHinglish = "Kis movie ke gaane 'Naatu Naatu' ne Oscar award jeeta?",
            optionsEn = listOf("Baahubali 2", "RRR", "KGF 2", "Pushpa"),
            optionsHi = listOf("बाहुबली 2", "RRR", "KGF 2", "पुष्पा"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_9", category = QuizCategory.BOLLYWOOD,
            questionEn = "Who is famous for the name 'Raj' and 'Rahul' in romantic hits?",
            questionHi = "रोमांटिक फिल्मों में 'राज' और 'राहुल' नाम से कौन मशहूर है?",
            questionHinglish = "Romantic hits mein 'Raj' aur 'Rahul' naam se kaun superstar famous hai?",
            optionsEn = listOf("Aamir Khan", "Shah Rukh Khan", "Akshay Kumar", "Hrithik Roshan"),
            optionsHi = listOf("आमिर खान", "शाहरुख खान", "अक्षय कुमार", "ऋतिक रोशन"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_10", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which movie has the song 'Chaiyya Chaiyya' shot on top of a train?",
            questionHi = "ट्रेन की छत पर फिल्माया गया गाना 'छैया छैया' किस फिल्म का है?",
            questionHinglish = "Train ke upar shoot hua song 'Chaiyya Chaiyya' kis movie ka hai?",
            optionsEn = listOf("Dil Se", "Dilwale Dulhania Le Jayenge", "Swades", "Veer-Zaara"),
            optionsHi = listOf("दिल से", "दिलवाले दुल्हनिया ले जाएंगे", "स्वदेश", "वीर-ज़ारा"),
            correctIndex = 0
        ),
        QuizQuestion(
            id = "bw_11", category = QuizCategory.BOLLYWOOD,
            questionEn = "Who directed the comedy classic 'Andaz Apna Apna'?",
            questionHi = "कॉमेडी क्लासिक 'अंदाज अपना अपना' किसने डायरेक्ट की थी?",
            questionHinglish = "Comedy classic 'Andaz Apna Apna' kisne direct ki thi?",
            optionsEn = listOf("David Dhawan", "Rajkumar Santoshi", "Priyadarshan", "Rohit Shetty"),
            optionsHi = listOf("डेविड धवन", "राजकुमार संतोषी", "प्रियदर्शन", "रोहित शेट्टी"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_12", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which actor starred as 'Chulbul Pandey' in Dabangg?",
            questionHi = "'दबंग' फिल्म में 'चुलबुल पांडे' का किरदार किसने निभाया?",
            questionHinglish = "Dabangg movie mein 'Chulbul Pandey' ka role kisne kiya?",
            optionsEn = listOf("Ajay Devgn", "Salman Khan", "Ranveer Singh", "Akshay Kumar"),
            optionsHi = listOf("अजय देवगन", "सलमान खान", "रणवीर सिंह", "अक्षय कुमार"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_13", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which actress played 'Geet' in Jab We Met?",
            questionHi = "'जब वी मेट' में 'गीत' का किरदार किस अभिनेत्री ने निभाया?",
            questionHinglish = "'Jab We Met' mein 'Geet' ka role kis actress ne nibhaya?",
            optionsEn = listOf("Priyanka Chopra", "Kareena Kapoor", "Deepika Padukone", "Alia Bhatt"),
            optionsHi = listOf("प्रियंका चोपड़ा", "करीना कपूर", "दीपिका पादुकोण", "आलिया भट्ट"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_14", category = QuizCategory.BOLLYWOOD,
            questionEn = "What was India's first full-length feature film (1913)?",
            questionHi = "भारत की पहली फीचर फिल्म (1913) कौन सी थी?",
            questionHinglish = "India ki pehli full-length feature film (1913) kaun si thi?",
            optionsEn = listOf("Alam Ara", "Raja Harishchandra", "Mother India", "Mughal-e-Azam"),
            optionsHi = listOf("आलम आरा", "राजा हरिश्चंद्र", "मदर इंडिया", "मुगल-ए-आज़म"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_15", category = QuizCategory.BOLLYWOOD,
            questionEn = "Who composed the music for 'Rockstar' and 'Slumdog Millionaire'?",
            questionHi = "'रॉकस्टार' और 'स्लमडॉग मिलियनेयर' का संगीत किसने दिया?",
            questionHinglish = "'Rockstar' aur 'Slumdog Millionaire' ka music kisne compose kiya?",
            optionsEn = listOf("Pritam", "A.R. Rahman", "Vishal-Shekhar", "Amit Trivedi"),
            optionsHi = listOf("प्रीतम", "ए.आर. रहमान", "विशाल-शेखर", "अमित त्रिवेदी"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bw_16", category = QuizCategory.BOLLYWOOD,
            questionEn = "Which movie is famous for the character 'Pushpa Raj'?",
            questionHi = "मशहूर किरदार 'पुष्पा राज' किस फिल्म से जुड़ा है?",
            questionHinglish = "Famous character 'Pushpa Raj' kis movie se hai?",
            optionsEn = listOf("Pushpa: The Rise", "Kantara", "Vikram", "Jawan"),
            optionsHi = listOf("पुष्पा: द राइज", "कांतारा", "विक्रम", "जवान"),
            correctIndex = 0
        )
    )

    // ------------------------------------------------------------------------
    // 4. SCIENCE - 16 Questions
    // ------------------------------------------------------------------------
    val scienceQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "sc_1", category = QuizCategory.SCIENCE,
            questionEn = "Which planet is known as the 'Red Planet'?",
            questionHi = "किस ग्रह को 'लाल ग्रह' (Red Planet) कहा जाता है?",
            questionHinglish = "Kis planet ko 'Red Planet' kaha jata hai?",
            optionsEn = listOf("Venus", "Mars", "Jupiter", "Saturn"),
            optionsHi = listOf("शुक्र", "मंगल", "बृहस्पति", "शनि"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_2", category = QuizCategory.SCIENCE,
            questionEn = "What is the chemical formula of water?",
            questionHi = "पानी का रासायनिक सूत्र (Chemical Formula) क्या है?",
            questionHinglish = "Paani (water) ka chemical formula kya hota hai?",
            optionsEn = listOf("CO2", "H2O", "O2", "NaCl"),
            optionsHi = listOf("CO2", "H2O", "O2", "NaCl"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_3", category = QuizCategory.SCIENCE,
            questionEn = "How many bones are there in an adult human body?",
            questionHi = "एक वयस्क मानव शरीर में कितनी हड्डियाँ होती हैं?",
            questionHinglish = "Ek adult human body mein kul kitni haddiyan (bones) hoti hain?",
            optionsEn = listOf("196", "206", "216", "226"),
            optionsHi = listOf("196", "206", "216", "226"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_4", category = QuizCategory.SCIENCE,
            questionEn = "Which gas do plants absorb during photosynthesis?",
            questionHi = "प्रकाश संश्लेषण (Photosynthesis) के दौरान पौधे कौन सी गैस लेते हैं?",
            questionHinglish = "Photosynthesis ke dauran ped-paudhe kaun si gas absorb karte hain?",
            optionsEn = listOf("Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"),
            optionsHi = listOf("ऑक्सीजन", "नाइट्रोजन", "कार्बन डाइऑक्साइड", "हाइड्रोजन"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "sc_5", category = QuizCategory.SCIENCE,
            questionEn = "Which is the hardest natural substance on Earth?",
            questionHi = "पृथ्वी पर सबसे कठोर प्राकृतिक पदार्थ कौन सा है?",
            questionHinglish = "Earth par sabse hard natural substance kaun sa hai?",
            optionsEn = listOf("Gold", "Iron", "Diamond", "Platinum"),
            optionsHi = listOf("सोना", "लोहा", "हीरा", "प्लैटिनम"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "sc_6", category = QuizCategory.SCIENCE,
            questionEn = "Which vitamin is produced in the human body when exposed to sunlight?",
            questionHi = "सूरज की रोशनी से मानव शरीर में कौन सा विटामिन बनता है?",
            questionHinglish = "Dhoop (sunlight) se hamari body mein kaun sa vitamin banta hai?",
            optionsEn = listOf("Vitamin A", "Vitamin C", "Vitamin D", "Vitamin B12"),
            optionsHi = listOf("विटामिन A", "विटामिन C", "विटामिन D", "विटामिन B12"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "sc_7", category = QuizCategory.SCIENCE,
            questionEn = "What is the largest organ of the human body?",
            questionHi = "मानव शरीर का सबसे बड़ा अंग कौन सा है?",
            questionHinglish = "Human body ka sabse bada organ kaun sa hai?",
            optionsEn = listOf("Liver", "Brain", "Skin", "Heart"),
            optionsHi = listOf("यकृत (लिवर)", "मस्तिष्क", "त्वचा (Skin)", "हृदय"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "sc_8", category = QuizCategory.SCIENCE,
            questionEn = "Which planet is the largest in our Solar System?",
            questionHi = "हमारे सौरमंडल का सबसे बड़ा ग्रह कौन सा है?",
            questionHinglish = "Hamare Solar System ka sabse bada planet kaun sa hai?",
            optionsEn = listOf("Saturn", "Jupiter", "Uranus", "Neptune"),
            optionsHi = listOf("शनि", "बृहस्पति", "अरुण", "वरुण"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_9", category = QuizCategory.SCIENCE,
            questionEn = "What is the boiling point of pure water at sea level?",
            questionHi = "समुद्र तल पर शुद्ध पानी कितने डिग्री सेल्सियस पर उबलता है?",
            questionHinglish = "Pure paani kitne degree Celsius par boil hota hai?",
            optionsEn = listOf("80°C", "90°C", "100°C", "120°C"),
            optionsHi = listOf("80°C", "90°C", "100°C", "120°C"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "sc_10", category = QuizCategory.SCIENCE,
            questionEn = "Which part of a plant makes food using sunlight?",
            questionHi = "पौधे का कौन सा भाग सूरज की रोशनी से भोजन बनाता है?",
            questionHinglish = "Paudhe ka kaun sa hissa dhoop se khana banata hai?",
            optionsEn = listOf("Root", "Stem", "Leaf", "Flower"),
            optionsHi = listOf("जड़", "तना", "पत्ता", "फूल"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "sc_11", category = QuizCategory.SCIENCE,
            questionEn = "What is the powerhouse of the cell?",
            questionHi = "कोशिका (Cell) का 'पावरहाउस' किसे कहा जाता है?",
            questionHinglish = "Cell ka 'powerhouse' kise kaha jata hai?",
            optionsEn = listOf("Nucleus", "Mitochondria", "Ribosome", "Golgi body"),
            optionsHi = listOf("केंद्रक", "माइटोकॉन्ड्रिया", "राइबोसोम", "गॉल्जी बॉडी"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_12", category = QuizCategory.SCIENCE,
            questionEn = "Which metal is liquid at room temperature?",
            questionHi = "कौन सी धातु कमरे के तापमान पर तरल (Liquid) अवस्था में रहती है?",
            questionHinglish = "Kaun sa metal room temperature par liquid hota hai?",
            optionsEn = listOf("Sodium", "Mercury", "Copper", "Aluminium"),
            optionsHi = listOf("सोडियम", "पारा (Mercury)", "तांबा", "एल्युमीनियम"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_13", category = QuizCategory.SCIENCE,
            questionEn = "Who discovered gravity after seeing a falling apple?",
            questionHi = "गिरते हुए सेब को देखकर गुरुत्वाकर्षण (Gravity) की खोज किसने की?",
            questionHinglish = "Girte hue seb ko dekhkar Gravity ki khoj kisne ki?",
            optionsEn = listOf("Albert Einstein", "Isaac Newton", "Galileo Galilei", "Nikola Tesla"),
            optionsHi = listOf("अल्बर्ट आइंस्टीन", "आइजैक न्यूटन", "गैलीलियो गैलीली", "निकोला टेस्ला"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_14", category = QuizCategory.SCIENCE,
            questionEn = "Which blood group is called the 'Universal Donor'?",
            questionHi = "किस ब्लड ग्रुप को 'यूनिवर्सल डोनर' (सर्वदाता) कहा जाता है?",
            questionHinglish = "Kis blood group ko 'Universal Donor' kaha jata hai?",
            optionsEn = listOf("AB+", "O-", "A+", "B-"),
            optionsHi = listOf("AB+", "O-", "A+", "B-"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "sc_15", category = QuizCategory.SCIENCE,
            questionEn = "Which Indian space mission successfully landed near the Moon's South Pole in 2023?",
            questionHi = "2023 में चंद्रमा के दक्षिणी ध्रुव के पास सफल लैंडिंग करने वाला भारतीय मिशन कौन सा था?",
            questionHinglish = "2023 mein Chand ke South Pole par land karne wala Indian mission kaun sa tha?",
            optionsEn = listOf("Chandrayaan-1", "Mangalyaan", "Chandrayaan-3", "Aditya-L1"),
            optionsHi = listOf("चंद्रयान-1", "मंगलयान", "चंद्रयान-3", "आदित्य-L1"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "sc_16", category = QuizCategory.SCIENCE,
            questionEn = "How long does light take to travel from the Sun to Earth (approx)?",
            questionHi = "सूर्य से पृथ्वी तक प्रकाश पहुँचने में लगभग कितना समय लगता है?",
            questionHinglish = "Suraj se Prithvi tak light aane mein lagbhag kitna time lagta hai?",
            optionsEn = listOf("8 seconds", "8 minutes", "8 hours", "1 minute"),
            optionsHi = listOf("8 सेकंड", "8 मिनट", "8 घंटे", "1 मिनट"),
            correctIndex = 1
        )
    )

    // ------------------------------------------------------------------------
    // 5. BIHAR & INDIA GK - 16 Questions
    // ------------------------------------------------------------------------
    val biharIndiaQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "bi_1", category = QuizCategory.BIHAR_INDIA,
            questionEn = "What is the capital city of Bihar?",
            questionHi = "बिहार की राजधानी क्या है?",
            questionHinglish = "Bihar ki rajdhani (capital) kya hai?",
            optionsEn = listOf("Gaya", "Patna", "Muzaffarpur", "Bhagalpur"),
            optionsHi = listOf("गया", "पटना", "मुजफ्फरपुर", "भागलपुर"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_2", category = QuizCategory.BIHAR_INDIA,
            questionEn = "In which district of Bihar is the famous Mahabodhi Temple located?",
            questionHi = "प्रसिद्ध महाबोधि मंदिर बिहार के किस जिले में स्थित है?",
            questionHinglish = "Famous Mahabodhi Temple Bihar ke kis district mein hai?",
            optionsEn = listOf("Nalanda", "Gaya", "Vaishali", "Rohtas"),
            optionsHi = listOf("नालंदा", "गया", "वैशाली", "रोहतास"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_3", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Which ancient university in Bihar was a world-famous center of learning?",
            questionHi = "बिहार का कौन सा प्राचीन विश्वविद्यालय दुनिया भर में शिक्षा का केंद्र था?",
            questionHinglish = "Bihar ki kaun si ancient university duniya bhar mein famous thi?",
            optionsEn = listOf("Takshashila", "Nalanda", "Kashi", "Ujjain"),
            optionsHi = listOf("तक्षशिला", "नालंदा", "काशी", "उज्जैन"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_4", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Who was the first President of independent India, born in Bihar?",
            questionHi = "स्वतंत्र भारत के पहले राष्ट्रपति कौन थे, जिनका जन्म बिहार में हुआ था?",
            questionHinglish = "Independent India ke pehle President kaun the, jo Bihar se the?",
            optionsEn = listOf("Dr. S. Radhakrishnan", "Dr. Rajendra Prasad", "Jayaprakash Narayan", "Karpoori Thakur"),
            optionsHi = listOf("डॉ. एस. राधाकृष्णन", "डॉ. राजेंद्र प्रसाद", "जयप्रकाश नारायण", "कर्पूरी ठाकुर"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_5", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Which famous festival of Bihar is dedicated to the Sun God?",
            questionHi = "सूर्य देव को समर्पित बिहार का सबसे प्रसिद्ध महापर्व कौन सा है?",
            questionHinglish = "Suraj Dev ko dedicated Bihar ka sabse famous festival kaun sa hai?",
            optionsEn = listOf("Pongal", "Chhath Puja", "Baisakhi", "Onam"),
            optionsHi = listOf("पोंगल", "छठ पूजा", "बैसाखी", "ओणम"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_6", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Which traditional folk painting style originated in the Mithila region of Bihar?",
            questionHi = "बिहार के मिथिला क्षेत्र से कौन सी प्रसिद्ध लोक चित्रकला शैली जुड़ी है?",
            questionHinglish = "Bihar ke Mithila region ki kaun si folk painting world famous hai?",
            optionsEn = listOf("Warli", "Madhubani", "Pattachitra", "Kalamkari"),
            optionsHi = listOf("वरली", "मधुबनी", "पट्टचित्र", "कलमकारी"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_7", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Which river is known as the 'Sorrow of Bihar' due to frequent floods?",
            questionHi = "बार-बार आने वाली बाढ़ के कारण किस नदी को 'बिहार का शोक' कहा जाता है?",
            questionHinglish = "Baadh ke karan kis nadi ko 'Bihar ka Shok' (Sorrow of Bihar) kehte hain?",
            optionsEn = listOf("Son", "Kosi", "Gandak", "Punpun"),
            optionsHi = listOf("सोन", "कोसी", "गंडक", "पुनपुन"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_8", category = QuizCategory.BIHAR_INDIA,
            questionEn = "What is the famous traditional dish of Bihar made of roasted gram flour balls & mashed brinjal?",
            questionHi = "सत्तू भरी बाटी और बैंगन-आलू के भर्ते वाली बिहार की मशहूर डिश कौन सी है?",
            questionHinglish = "Bihar ki sabse famous dish kaun si hai?",
            optionsEn = listOf("Dhokla", "Litti Chokha", "Vada Pav", "Dal Baati"),
            optionsHi = listOf("ढोकला", "लिट्टी चोखा", "वड़ा पाव", "दाल बाटी"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_9", category = QuizCategory.BIHAR_INDIA,
            questionEn = "How many states are there in India currently?",
            questionHi = "वर्तमान में भारत में कुल कितने राज्य (States) हैं?",
            questionHinglish = "Abhi India mein kul kitne states (rajya) hain?",
            optionsEn = listOf("27", "28", "29", "30"),
            optionsHi = listOf("27", "28", "29", "30"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_10", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Who is known as the 'Mountain Man' of Bihar for carving a road through a hill?",
            questionHi = "पहाड़ काटकर रास्ता बनाने वाले बिहार के 'माउंटेन मैन' कौन हैं?",
            questionHinglish = "Pahaad kaat kar rasta banane wale Bihar ke 'Mountain Man' kaun hain?",
            optionsEn = listOf("Dashrath Manjhi", "Anand Kumar", "Veer Kunwar Singh", "Bismillah Khan"),
            optionsHi = listOf("दशरथ मांझी", "आनंद कुमार", "वीर कुंवर सिंह", "बिस्मिल्लाह खान"),
            correctIndex = 0
        ),
        QuizQuestion(
            id = "bi_11", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Which is the largest state in India by area?",
            questionHi = "क्षेत्रफल के हिसाब से भारत का सबसे बड़ा राज्य कौन सा है?",
            questionHinglish = "Area ke hisaab se India ka sabse bada state kaun sa hai?",
            optionsEn = listOf("Madhya Pradesh", "Maharashtra", "Rajasthan", "Uttar Pradesh"),
            optionsHi = listOf("मध्य प्रदेश", "महाराष्ट्र", "राजस्थान", "उत्तर प्रदेश"),
            correctIndex = 2
        ),
        QuizQuestion(
            id = "bi_12", category = QuizCategory.BIHAR_INDIA,
            questionEn = "What was the ancient name of Patna?",
            questionHi = "पटना का प्राचीन नाम क्या था?",
            questionHinglish = "Patna ka purana (ancient) naam kya tha?",
            optionsEn = listOf("Indraprastha", "Pataliputra", "Ujjayini", "Avantika"),
            optionsHi = listOf("इंद्रप्रस्थ", "पाटलिपुत्र", "उज्जयिनी", "अवंतिका"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_13", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Who wrote India's National Anthem 'Jana Gana Mana'?",
            questionHi = "भारत का राष्ट्रगान 'जन गण मन' किसने लिखा था?",
            questionHinglish = "India ka National Anthem 'Jana Gana Mana' kisne likha?",
            optionsEn = listOf("Bankim Chandra Chatterjee", "Rabindranath Tagore", "Sarojini Naidu", "Subhash Chandra Bose"),
            optionsHi = listOf("बंकिम चंद्र चटर्जी", "रवींद्रनाथ टैगोर", "सरोजिनी नायडू", "सुभाष चंद्र बोस"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_14", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Muzaffarpur in Bihar is famous across India for which fruit?",
            questionHi = "बिहार का मुजफ्फरपुर शहर किस फल के लिए पूरे भारत में प्रसिद्ध है?",
            questionHinglish = "Bihar ka Muzaffarpur shahar kis fal (fruit) ke liye famous hai?",
            optionsEn = listOf("Mango", "Shahi Litchi", "Banana", "Guava"),
            optionsHi = listOf("आम", "शाही लीची", "केला", "अमरूद"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_15", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Which national park is located in West Champaran district of Bihar?",
            questionHi = "बिहार के पश्चिमी चंपारण जिले में कौन सा राष्ट्रीय उद्यान (National Park) है?",
            questionHinglish = "Bihar ke West Champaran mein kaun sa National Park hai?",
            optionsEn = listOf("Jim Corbett", "Valmiki National Park", "Kaziranga", "Kanha"),
            optionsHi = listOf("जिम कॉर्बेट", "वाल्मीकि राष्ट्रीय उद्यान", "काजीरंगा", "कान्हा"),
            correctIndex = 1
        ),
        QuizQuestion(
            id = "bi_16", category = QuizCategory.BIHAR_INDIA,
            questionEn = "Which Indian city is known as the 'Silicon Valley of India'?",
            questionHi = "भारत के किस शहर को 'सिलिकॉन वैली ऑफ इंडिया' कहा जाता है?",
            questionHinglish = "India ke kis shahar ko 'Silicon Valley of India' kaha jata hai?",
            optionsEn = listOf("Hyderabad", "Pune", "Bengaluru", "Gurugram"),
            optionsHi = listOf("हैदराबाद", "पुणे", "बेंगलुरु", "गुरुग्राम"),
            correctIndex = 2
        )
    )

    fun questionsForCategory(category: QuizCategory): List<QuizQuestion> = when (category) {
        QuizCategory.ALL_LEVEL -> (gkQuestions + cricketQuestions + bollywoodQuestions + scienceQuestions + biharIndiaQuestions).shuffled()
        QuizCategory.GK -> gkQuestions.shuffled()
        QuizCategory.CRICKET -> cricketQuestions.shuffled()
        QuizCategory.BOLLYWOOD -> bollywoodQuestions.shuffled()
        QuizCategory.SCIENCE -> scienceQuestions.shuffled()
        QuizCategory.BIHAR_INDIA -> biharIndiaQuestions.shuffled()
    }
}
