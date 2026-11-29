package com.example.data

import com.example.model.BookCategory
import com.example.model.BookSection
import com.example.model.Chapter
import com.example.model.ReflectionOption
import com.example.model.SelfReflectionQuestion

object PsychologyBookPartThree {

    const val bookForewordTitle = "Muqaddama: Yeh Kitab Kyun Likhi Gayi?"
    const val bookForewordBody =
        "Insan ne samandaron ki gehraiyan naap lein aur sitaron tak qadam rakh diya, magar apne hi seene ke andar dhadakte hue dil aur sar mein chalte hue khayalon ki duniya aaj bhi uske liye ek paheli hai.\n\n" +
            "Hum aksar kisi ke ruth jane par pareshan hote hain, raat ko chhat ki taraf dekh kar overthinking mein uljhe rehte hain, ya chah kar bhi apni ek chhoti si buri aadat nahi chhod paate — magar humein yeh koi nahi sikhata ke hamara dimagh aakhir kaam kaise karta hai.\n\n" +
            "'Zehn Nama' kisi bhaari-bharkam medical textbook ka tarjuma nahi, balki rozmarra ki zindagi mein insani nafsiyat ko samajhne ka ek dostana aaina hai. Is mukammal kitab ke 12 abwab aapko batayenge ke hum wohi kyun karte hain jo hum karte hain, aur aage behtari ke liye kya qadam uthana chahiye."

    const val bookEpilogueTitle = "Khatima: Agla Qadam Aapka Hai"
    const val bookEpilogueBody =
        "Kitaab padhna sirf pehla marhala hai; asli tabdeeli us waqt shuru hoti hai jab aap kisi ek usool ko apni rozmarra zindagi mein utarte hain. Agar aapne is kitab se sirf itna bhi seekh liya ke apne jazbaat par foran ilzam lagane ke bajaye thoda ruk kar 'kyun' poochna hai, toh aapka safar kamyab ho chuka hai. Sawal poochte rahein, narmi ikhtiyar karein, aur apni zehni sehat ko rozana waqt dein."

    val chapters: List<Chapter> = listOf(
        Chapter(
            id = 11,
            romanNumber = "Baab 11",
            title = "Bachpan Ke Zakhm Aur Inner Child",
            englishTitle = "Childhood Imprints & Inner Child Healing",
            subtitle = "Jab hamare andar ka masoom bachha aaj ke bade faislon ko chala raha hota hai",
            category = BookCategory.EMOTIONS,
            readingMinutes = 8,
            sections = listOf(
                BookSection(
                    heading = "Umar Badh Jati Hai, Zakhm Purane Rehte Hain",
                    body = "Kya kabhi aisa hua hai ke aap ek samajhdar, baligh aur kamyab insan hon, magar jab koi aapse sakht lehje mein baat kare ya nazar-andaz kare, toh aap andar se bilkul ek 7 saal ke sahme hue bachhe ki tarah mehsoos karne lagein?\n\nNafsiyat mein ise 'Inner Child Activation' kehte hain. Hum mein se har shakhs ke andar uska bachpan zinda rehta hai — uski khushiyan, uski masoomiyat, aur woh dard bhi jo use waqt par samajh nahi aaya tha.",
                    pullQuote = "Bachpan mein humein jo pyar ya tahaffuz nahi mila, aksar hum sari umar baahar ki duniya se uski bheek mangte rehte hain."
                ),
                BookSection(
                    heading = "Bachpan Ke Teen Gehre Naqsh",
                    body = "1. Shartia Mohabbat (Conditional Love): Agar bachpan mein tareef sirf achhe number lane ya chup rehne par milti thi, toh bada ho kar insan 'People Pleaser' ban jata hai — use lagta hai ke agar main sab ko khush nahi rakhunga toh koi mujhe pasand nahi karega.\n\n2. Jazbati Nazar-Andazi (Emotional Neglect): Agar rone par kaha gaya ke 'Ladke rote nahi' ya 'Itni si baat par munh mat banao', toh insan apne jazbaat ko chhupana seekh leta hai aur baad mein kisi se dil ki baat nahi keh pata.\n\n3. Ghair-Yaqeeni Mahol: Jis ghar mein gussa ya ladai achanak phat padti ho, wahan bada ho kar insan har waqt logon ke chehre ke ta'assurat padhta rehta hai (Hypervigilance) taake khatre ka pehle se andaza laga sake."
                ),
                BookSection(
                    heading = "Inner Child Ko Samajhna, Ilzam Dena Nahi",
                    body = "Apne bachpan ke zakhmon ko samajhne ka maqsad walidain ya parvarish karne walon ko mujrim thehrana nahi hai. Aksar woh log bhi apni samajh aur apne zakhmon ke mutabiq hi parvarish kar rahe thay. Yeh ilm humein shikaayat karne ke bajaye 'Khud ki Parvarish' (Reparenting) karne ki zimmedari deta hai."
                ),
                BookSection(
                    heading = "Reparenting: Khud Apna Sahara Banna",
                    body = "Jab aaj aapko ghabrahat ho ya koi dil tod de, toh apne andar ke us bachhe se wahi baatein kahein jo aap chahte thay ke koi aapse kahe: 'Tum mehfooz ho', 'Ghalti ho jana normal hai', 'Main tumhare saath hoon'. Jab aap apni jazbati zaroorat khud poori karne lagte hain, toh doosron par aapki be-chain inhisari khatam ho jati hai."
                )
            ),
            keyTakeaways = listOf(
                "Aaj ke zaroorat se zyada tez jazbaati rad-e-amal aksar bachpan ke kisi an-sune zakhm se jude hote hain.",
                "People-pleasing aur perfectionism aksar bachpan mein pyar aur qubuliyat paane ki purani tarkeebein hoti hain.",
                "Reparenting ka matlab khud se woh narmi, tahaffuz aur izzat dena hai jo shayad maazi mein kam mili ho."
            ),
            practicalExerciseTitle = "Amli Mashq: Apne Bachpan Ko Khat",
            practicalExerciseSteps = listOf(
                "Ek khamosh jagah par apni bachpan ki koi tasweer ya yaad zehn mein laayein jab aap khud ko tanha ya dara hua mehsoos karte thay.",
                "Apne us chhote roop ke naam 4-5 satrein likhein: uski mehnat ki tareef karein aur use yaqeen dilayein ke ab aap bade ho gaye hain aur uski hifazat kar sakte hain.",
                "Agli baar jab aap 'Nahi' kehne se darein, toh dil mein kahein: 'Yeh aaj ka faisla hai, purana darr nahi'."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Bachpan ki kaun si aadat aaj bhi aapke rishton ya kaam mein nazar aati hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Sab ko khush rakhne ki koshish aur 'Nahi' na keh pana",
                        insight = "Yeh bachpan ki 'Fawn Response' ho sakti hai jahan sukoon rakhne ke liye aap apni khwahish piche rakhte thay. Ab aapki apni zaroorat bhi utni hi aham hai."
                    ),
                    ReflectionOption(
                        label = "Har kaam mein 100% perfection ki zid aur ghalti par sharmindagi",
                        insight = "Aksar yeh tab banta hai jab qadr sirf kamyabi par milti thi. Yaad rakhein: aapki qadr aapke nateeje se nahi, aapke wujood se hai."
                    ),
                    ReflectionOption(
                        label = "Kisi par bharosa karne aur madad mangne mein hichkichahat",
                        insight = "Jaldi khud-mukhtari seekh lene wale bachhe aksar madad mangne ko kamzori samajhte hain. Bharosemand logon se sahara lena taqat hai."
                    )
                )
            )
        ),
        Chapter(
            id = 12,
            romanNumber = "Baab 12",
            title = "Gusse, Hasad Aur Maafi Ki Nafsiyat",
            englishTitle = "Anger, Envy & The Psychology of Forgiveness",
            subtitle = "Dil ke bhaari patthar utar kar apne liye azaadi kaise haasil karein?",
            category = BookCategory.RELATIONSHIPS,
            readingMinutes = 7,
            sections = listOf(
                BookSection(
                    heading = "Gussa Ek Dhakkan Hai, Asal Aag Neeche Hoti Hai",
                    body = "Nafsiyat mein gusse ko 'Secondary Emotion' kaha jata hai. Iske neeche aksar koi aur jazba chhupa hota hai: be-izzati, khauf, mayoosi, ya be-basi. Jab kisi ka dil dukhta hai aur woh apni kamzori nahi dikha sakta, toh dimagh foran gusse ka kawach pehn leta hai kyunke gussa kamzori se zyada taqatwar mehsoos hota hai.",
                    pullQuote = "Gusse aur nafrat ko pakad kar rakhna aisa hai jaise aap khud zehar pi kar yeh umeed karein ke doosra shakhs mar jaye."
                ),
                BookSection(
                    heading = "Hasad (Envy) Ko Ishare Ki Tarah Padhein",
                    body = "Jab humein kisi ki tarakki ya khushi dekh kar dil mein jalan mehsoos ho, toh hum sharminda ho jate hain. Magar agar is par ghour karein toh hasad humein ek raaz batata hai: woh cheez jo aap khud apne liye chahte hain magar abhi us par kaam nahi kar rahe.\n\nManfi hasad chahta hai ke doosre se chhin jaye; musbat rashk (Benign Envy) aapko yeh pehchan karwata hai ke aapki apni asli khwahish kya hai aur aapko kis simt mein mehnat karni hai."
                ),
                BookSection(
                    heading = "Maafi Ki Asal Tareef",
                    body = "Maaf karne ka matlab yeh bilkul nahi ke samne wale ne jo zulm ya ghalti ki woh sahi thi, aur na hi iska matlab yeh hai ke aapko us shakhs ko dobara apni zindagi mein wapas lana zaroori hai.\n\nMaafi ek androoni faisla hai — jis mein aap maazi ko badalne ki na-mumkin khwahish chhod dete hain aur us ghum ka kiraya apne dil mein rehne dene se inkar kar dete hain. Maafi samne wale ke liye nahi, aapke apne sukoon ke liye hoti hai."
                ),
                BookSection(
                    heading = "Ghusse Se Aage Ka Rasta",
                    body = "Jab dil mein kadwahat jama ho, toh pehle apne jazbe ko kagaz par bina roke likh lein (unsent letter), phir samjhein ke aapki hadd kahan tooti thi, aur aakhir mein tay karein ke mustaqbil mein apni hifazat kaise karni hai. Is tarah aap maazi ke qaidi ke bajaye haal ke malik ban jate hain."
                )
            ),
            keyTakeaways = listOf(
                "Gussa aksar ek upari parda hota hai jiske neeche dard, khauf ya be-basi chhupi hoti hai.",
                "Hasad ko sharm ke bajaye ek compass samjhein jo aapki apni dabi hui khwahishon ki taraf ishara karta hai.",
                "Maafi ka matlab ghalat ko sahi kehna nahi, balki apni zehni azaadi wapas lena hai — bina dobara rishta jode bhi maafi mumkin hai."
            ),
            practicalExerciseTitle = "Amli Mashq: Na-Bheja Hua Khat (Unsent Letter)",
            practicalExerciseSteps = listOf(
                "Kisi ek aisi baat ya shakhs ko sochein jis par aapke dil mein abhi bhi bojh ya narazgi hai.",
                "Ek safhe par apna poora ghussa, dard aur shikaayat khul kar likh dein — yaad rakhein, yeh khat kisi ko bhejna nahi hai.",
                "Likhne ke baad us safhe ko phaad dein ya delete karein aur dil mein kahein: 'Ab is dard ko aage utha kar le jane ki zaroorat nahi'."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Jab aapko kisi par bahut zyada gussa aata hai, toh gusse ke neeche asal ehsaas aksar kya hota hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Mujhe lagta hai ke meri izzat ya mehnat ko nazar-andaz kiya gaya",
                        insight = "Yahan asal chot 'Qadr-dani ki kami' par lagi hai. Gusse mein cheekhne ke bajaye apni baat izzat aur sakoon se kehna zyada asardar hota hai."
                    ),
                    ReflectionOption(
                        label = "Andar se be-basi mehsoos hoti hai ke halaat mere control mein nahi",
                        insight = "Be-basi ko chhupane ke liye dimagh gussa paida karta hai. Jab aap us hisse par focus karte hain jo aapke ikhtiyar mein hai, toh gussa kam hone lagta hai."
                    ),
                    ReflectionOption(
                        label = "Kisi purane bharose ke tootne ka dard taaza ho jata hai",
                        insight = "Purane dard par naya waqia namak ki tarah lagta hai. Apne us purane zakhm ko tasalli dena aaj ke rishton ko bacha lega."
                    )
                )
            )
        )
    )
}
