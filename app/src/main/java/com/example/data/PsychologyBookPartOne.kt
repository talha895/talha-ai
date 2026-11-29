package com.example.data

import com.example.model.BookCategory
import com.example.model.BookSection
import com.example.model.Chapter
import com.example.model.ReflectionOption
import com.example.model.SelfReflectionQuestion

object PsychologyBookPartOne {
    val chapters: List<Chapter> = listOf(
        Chapter(
            id = 1,
            romanNumber = "Baab 01",
            title = "Insani Zehn Aur La-Shaoor",
            englishTitle = "The Conscious & Unconscious Mind",
            subtitle = "Samandar ke neeche chhupa woh barf ka pahad jo hamari zindagi chalata hai",
            category = BookCategory.MIND,
            readingMinutes = 6,
            sections = listOf(
                BookSection(
                    heading = "Aghaz: Hum Khud Ko Kitna Jaante Hain?",
                    body = "Aksar hum yeh samajhte hain ke hum apni har baat, har faisle aur har pasand ke khud malik hain. Hum subah kya pehn'na hai se lekar zindagi ke bade rishton aur career tak sab kuch soch samajh kar tay karte hain — kam az kam humein aisa hi lagta hai.\n\nLekin jadeed nafsiyat ek hairat-angez haqeeqat batati hai: hamare rozmarra ke taqreeban 90 se 95 feesad khayalat, rad-e-amal aur aadatein hamare shaoor (conscious mind) ke bajaye hamare la-shaoor (unconscious mind) se chal rahi hoti hain.",
                    pullQuote = "Shaoor sirf ek chhota sa chiragh hai; asal samandar uski roshni se bahar, la-shaoor ki gehraiyon mein behta hai."
                ),
                BookSection(
                    heading = "Iceberg Model: Zehn Ke Teen Hisse",
                    body = "Mashhoor maahir-e-nafsiyat Sigmund Freud ne insani zehn ko samandar mein tairte hue barf ke ek bade pahad (Iceberg) se tashbeeh di. Jo hissa paani ke upar nazar aata hai, woh hamara Shaoor (Conscious) hai — yani woh khayalat jin se hum is waqt waqif hain.\n\nPaani ki satah ke bilkul neeche Neem-Shaoor (Subconscious) hota hai, jahan hamari yaadein aur maaloomat mehfooz hoti hain jinhein zaroorat padne par yaad kiya ja sakta hai. Lekin sab se bada hissa — gehra samandar — hamara La-Shaoor (Unconscious) hai. Yahan bachpan ke tajurbat, dabe hue khauf, purane zakhm, aur woh yaqeen (beliefs) baste hain jo humein bataye baghair hamari shakhsiyat ko chalate hain."
                ),
                BookSection(
                    heading = "Rozmarra Zindagi Mein Misal",
                    body = "Sochiye, kabhi kisi naye shakhs se milte hi aapko bina kisi wajah ke ek ajib si be-chaini ya khushi mehsoos hui ho? Ya kisi ki ek chhoti si baat par aapko zaroorat se zyada ghussa aa gaya ho? Yeh ittefaq nahi hota. Aapke la-shaoor ne us shakhs ke lehje, chehre ya us lamhe ko aapke maazi ke kisi purane tajurbe se joda hota hai.\n\nIsi tarah jab aap gaadi chalate hue ya ghar ka darwaza band karte hue doosri baatein soch rahe hote hain aur haath khud ba khud kaam kar lete hain, toh yeh subconscious autopilot ki taqat hai."
                ),
                BookSection(
                    heading = "Khud-Agahi Ka Pehla Qadam",
                    body = "La-shaoor ko badalne ka sab se pehla usool 'Mushahida' (Observation) hai. Jab aap apne ghusse, darr ya kisi khaas aadat par fauran rad-e-amal dene ke bajaye do second ruk kar khud se poochte hain ke 'Mujhe yeh itna bura kyun laga?', toh aap la-shaoor ki ek chhupi hui file ko shaoor ki roshni mein le aate hain. Jis cheez ko aap dekh lete hain, uska aap par andha qabza khatam ho jata hai."
                )
            ),
            keyTakeaways = listOf(
                "Hamare rozmarra faislon ka bada hissa la-shaoor aur purane patterns se chalta hai.",
                "Bina soche aane wale tez jazbaati rad-e-amal aksar maazi ke kisi dabe hue tajurbe ki taraf ishara karte hain.",
                "Khud-agahi (Self-awareness) ka matlab khud ko ilzam dena nahi, balki ek gawah ki tarah apne khayalat ko samajhna hai."
            ),
            practicalExerciseTitle = "Aaj Ki Amli Mashq: 'Kyun' Ki Tehqeeq",
            practicalExerciseSteps = listOf(
                "Aaj din bhar mein jab bhi aapko kisi baat par achanak tezi se ghussa, hasad ya udasi mehsoos ho, toh foran jawab na dein.",
                "Apne zehn mein 3 gehri saansein lein aur sirf yeh sawal sochein: 'Kya yeh reaction abhi ke waqie ka hai, ya kisi purane zakhm ya darr ka?'",
                "Raat sone se pehle us ek lamhe ko apne zehn mein dohra kar us pattern ko naam dein (maslan: 'Nazar-andaz hone ka khauf')."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Jab koi aapki baat ka jawab der se deta hai, toh aapke zehn mein pehla khayal kya aata hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Shayad woh kisi kaam mein masroof honge",
                        insight = "Yeh ek mutawazan (secure) zehni rujhan hai jahan la-shaoor ghalat-fehmi ke bajaye haqeeqat ko tarjeeh deta hai."
                    ),
                    ReflectionOption(
                        label = "Lagta hai woh mujh se naraz hain ya mujhe ahmiyat nahi dete",
                        insight = "Yeh la-shaoor mein maujood 'Rejection Sensitivity' ki taraf ishara karta hai, jo aksar maazi mein nazar-andaz hone ke tajurbe se judi hoti hai."
                    ),
                    ReflectionOption(
                        label = "Main ne hi zaroor koi ghalat baat keh di hogi",
                        insight = "Ise 'Over-responsibility' kehte hain — hamara zehn har pareshani ka zimma khud par le kar control mehsoos karne ki koshish karta hai."
                    )
                )
            )
        ),
        Chapter(
            id = 2,
            romanNumber = "Baab 02",
            title = "Jazbaat Ki Science",
            englishTitle = "Emotional Intelligence & Regulation",
            subtitle = "Ghusse, khauf aur udasi ke peeche dimagh ki asli kahani",
            category = BookCategory.EMOTIONS,
            readingMinutes = 7,
            sections = listOf(
                BookSection(
                    heading = "Jazbaat Dushman Nahi, Paigham-Rasan Hain",
                    body = "Hamare muashre mein aksar sikhaya jata hai ke mazboot insan woh hai jo jazbaat nahi dikhata — khas taur par rona ya darr mehsoos karna kamzori samjha jata hai. Magar nafsiyat kehti hai ke jazbaat ko dabana ek pressure cooker ka dhakkan band rakhne jaisa hai; bhaap andar jama hoti rehti hai aur phir kisi chhoti si baat par phat padti hai.\n\nHar jazba ek paigham lekar aata hai. Ghussa batata hai ke hamari kisi hadd (boundary) ko paar kiya gaya hai. Khauf humein khatre se bachane aata hai. Aur udasi humein ruk kar kisi nuqsan ko hazam karne ka waqt deti hai.",
                    pullQuote = "Jazbaat barish ki tarah hote hain; aap unhein aane se rok nahi sakte, magar chatri kholna ya bheegna aapke ikhtiyar mein hota hai."
                ),
                BookSection(
                    heading = "Amygdala Hijack: Jab Dimagh Band Ho Jata Hai",
                    body = "Hamare dimagh ke andar ek chhota sa badam jaisa hissa hota hai jise 'Amygdala' kehte hain. Yeh hamare dimagh ka khatre ka alarm hai. Iske muqable mein hamare mathe ke bilkul peeche 'Prefrontal Cortex' hota hai jo mantaq, sabr aur samajhdari se faisle karta hai.\n\nJab koi humein sakht baat kehta hai ya achanak khatra aata hai, toh Amygdala foran Prefrontal Cortex ka control chheen leta hai — ise nafsiyat mein 'Amygdala Hijack' kehte hain. Yahi wajah hai ke sakht ghusse mein hum woh alfaaz bol dete hain jin par baad mein saalon pachtawa hota hai."
                ),
                BookSection(
                    heading = "EQ (Emotional Quotient) Ki Ahmiyat",
                    body = "Research sabit karti hai ke zindagi aur rishton mein kamyabi sirf IQ (kitabi zahanat) se nahi milti, balki EQ yani jazbati zahanat se milti hai. EQ ke chaar sutoon hain: apne jazbaat ko pehchanna, unhein sambhalna (regulate karna), doosron ke jazbaat ko samajhna (empathy), aur rishton ko behtar tareeqe se chalana.\n\nJazbaati taur par samajhdar insan woh nahi jise ghussa nahi aata, balki woh hai jo ghusse ki haalat mein bhi faisla apne usoolon ke mutabiq karta hai."
                ),
                BookSection(
                    heading = "90-Second Ka Niyam (The 90-Second Rule)",
                    body = "Mashhoor neuroscientist Dr. Jill Bolte Taylor ke mutabiq, jab kisi jazbe ki lahar uthti hai, toh uske chemicals khoon mein sirf 90 seconds tak rehte hain. Agar uske baad bhi aap ghusse ya darr mein hain, toh uski wajah woh waqia nahi, balki aapka apna zehn hai jo baar baar usi kahani ko dohra kar naye chemicals bana raha hai. Agar aap pehle 90 seconds sirf khamosh reh kar saans par dhyan dein, toh toofan khud thamne lagta hai."
                )
            ),
            keyTakeaways = listOf(
                "Koi bhi jazba 'bura' nahi hota; har jazba hamari kisi androoni zaroorat ka ishara hota hai.",
                "Ghusse ke pehle 90 seconds mein khamosh rehna dimagh ke mantaqi hisse ko wapas control deta hai.",
                "'Name it to Tame it': Apne jazbe ko sahi naam dena (maslan 'Main mayoos hoon' bajaye 'Main pagal ho raha hoon') dimagh ko shant karta hai."
            ),
            practicalExerciseTitle = "Amli Mashq: Jazbe Ko Naam Dein (Affect Labeling)",
            practicalExerciseSteps = listOf(
                "Agli baar jab dil tez dhadke ya be-chaini ho, toh kahein: 'Is waqt mere andar [Jazbe ka naam] chal raha hai.'",
                "Sirf 'bura lag raha hai' kehne ke bajaye bareek lafz chunein: kya yeh sharmindagi hai, hasad hai, thakan hai, ya be-basi?",
                "90 seconds tak kisi ko message ya jawab bhejne se rukein aur thande paani ka ek ghoont piyein."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Jab kisi behas mein aapka dil tez dhadakne lage aur awaz unchi hone lage, toh aap aam taur par kya karte hain?",
                options = listOf(
                    ReflectionOption(
                        label = "Fauran jawab de kar apna nuqta sabit karta hoon",
                        insight = "Is lamhe Amygdala active hota hai. Fauran jeetne ki koshish aksar rishte ko nuqsan pohanchati hai; 2 minute ka waqfa behtar nateeja de sakta hai."
                    ),
                    ReflectionOption(
                        label = "Bilkul chup ho kar kamre se chala jata hoon aur andar hi andar kudh'ta hoon",
                        insight = "Ise 'Stonewalling' ya avoidance kehte hain. Waqfa lena achha hai, magar baad mein shant lehje mein baat poori karna zaroori hai."
                    ),
                    ReflectionOption(
                        label = "Kehta hoon ke 'Mujhe thoda waqt chahiye, shant ho kar baat karte hain'",
                        insight = "Shabash! Yeh aala Emotional Intelligence ki nishani hai — aap jazbe ko samajh kar sahi boundary bana rahe hain."
                    )
                )
            )
        ),
        Chapter(
            id = 3,
            romanNumber = "Baab 03",
            title = "Adaton Ki Tameer Aur Dimaghi Loops",
            englishTitle = "The Psychology of Habits",
            subtitle = "Hum wohi kyun karte rehte hain jo hum nahi karna chahte?",
            category = BookCategory.HABITS,
            readingMinutes = 7,
            sections = listOf(
                BookSection(
                    heading = "Sust-Kari Nahi, Dimagh Ki Bachat",
                    body = "Aksar log samajhte hain ke subah jaldi na uth pana, mobile zyada chalana, ya kaam ko kal par taalna (procrastination) sirf 'susti' ya kamzor irade ki nishani hai. Nafsiyat is baat se ittefaq nahi karti. Hamara dimagh energy bachane ke liye banaya gaya hai.\n\nHar woh kaam jo hum baar baar karte hain, dimagh uska ek shortcut bana leta hai jise 'Habit Loop' kehte hain. Ek baar shortcut ban jaye toh dimagh ko sochna nahi padta — haath khud phone utha lete hain aur paon khud fridge ki taraf chal padte hain.",
                    pullQuote = "Aap apne iradon ki bulandi par nahi girte; aap apni banayi hui aadaton aur mahol ki satah par aakar girte hain."
                ),
                BookSection(
                    heading = "Habit Loop Ke Chaar Marahil",
                    body = "Charles Duhigg aur James Clear ki tehqeeq ke mutabiq har aadat chaar hisson par mushtamil hoti hai:\n\n1. Ishara (Cue): Koi waqt, jagah, ya jazba — jaise boriyat mehsoos hona ya phone ki ghanti.\n2. Talab (Craving): Us ishare ke baad sukoon ya maza paane ki khwahish.\n3. Amal (Response): Asal kaam jo hum karte hain — jaise social media scroll karna.\n4. Inaam (Reward): Dimagh mein dopamine ka nikalna jo us aadat ko pakka kar deta hai."
                ),
                BookSection(
                    heading = "Procrastination Ka Asal Raaz",
                    body = "Kaam ko taalna waqt ki kami ka masla nahi, balki 'Jazbaat se bhaagne' ka masla hai. Jab koi kaam mushkil, boring ya nakaami ke darr wala lagta hai, toh dimagh mein ek halki si takleef hoti hai. Us takleef se foran bachne ke liye dimagh humein kisi aasan aur maze-daar cheez (jaise reels dekhna ya chai banana) ki taraf bhej deta hai. Ise samajhne ke baad aap khud ko kosne ke bajaye us kaam ka pehla qadam chhota kar sakte hain."
                ),
                BookSection(
                    heading = "2-Minute Rule Aur Mahol Ki Tabdeeli",
                    body = "Kisi bhi aadat ko shuru karne ke liye uska aghaz itna chhota rakhein ke dimagh inkar hi na kar sake — yani sirf 2 minute. 'Roz 1 ghanta padhna hai' ke bajaye 'Roz sirf 1 safha khol kar padhna hai'. Aur buri aadat chhodne ke liye sirf irada kafi nahi; uske ishare (Cue) ko aankhon se door karein. Agar raat ko phone zyada chalate hain, toh charger bistar se door doosre kamre mein lagayein."
                )
            ),
            keyTakeaways = listOf(
                "Har aadat 4 marahil par chalti hai: Ishara (Cue), Talab (Craving), Amal (Response), Inaam (Reward).",
                "Procrastination susti nahi, balki mushkil kaam se hone wali be-chaini se bachne ki dimaghi koshish hai.",
                "Willpower se zyada taqatwar aapka Mahol (Environment) hota hai — achhi aadaton ko aasan aur buri ko mushkil banayein."
            ),
            practicalExerciseTitle = "Amli Mashq: Chhota Qadam (Micro-Habit)",
            practicalExerciseSteps = listOf(
                "Ek nayi aadat chunein jo aap apnana chahte hain (jaise kitab padhna, walk karna, ya journal likhna).",
                "Uska 2-minute version banayein: jootay pehn kar darwaze tak jana, ya sirf 2 satrein likhna.",
                "Use apni kisi purani pakki aadat ke saath jod dein: 'Subah chai peene ke foran baad main 2 minute kitab padhunga'."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Jab aap koi zaroori kaam shuru karne lagte hain aur achanak phone utha lete hain, toh us waqt aapka asal ehsaas kya hota hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Kaam bahut bada aur uljha hua lagta hai, samajh nahi aata kahan se shuru karun",
                        insight = "Aapka dimagh overwhelm ho raha hai. Kaam ko itne chhote tukde mein baantein ke 5 minute mein shuru ho sake."
                    ),
                    ReflectionOption(
                        label = "Darr lagta hai ke kahin ghalat na ho jaye (Perfectionism)",
                        insight = "Perfectionism aksar kaam taalwane ka sab se bada dushman hai. 'Ghalat magar shuru' hona 'Perfect magar adhoora' se behtar hai."
                    ),
                    ReflectionOption(
                        label = "Bas aadat si ban gayi hai, dhyan hi nahi rehta",
                        insight = "Yeh auto-pilot Cue ka asar hai. Kaam shuru karne se pehle phone ko doosre kamre ya silent mode par rakhna foran farq layega."
                    )
                )
            )
        ),
        Chapter(
            id = 4,
            romanNumber = "Baab 04",
            title = "Dimaghi Dhoke Aur Cognitive Biases",
            englishTitle = "Thinking Traps & Cognitive Biases",
            subtitle = "Hamara dimagh humein khud kaise bewakoof banata hai?",
            category = BookCategory.MIND,
            readingMinutes = 6,
            sections = listOf(
                BookSection(
                    heading = "Dimagh Sach Nahi, Asani Dhoondta Hai",
                    body = "Kya aapko lagta hai ke aap har cheez ko bilkul aaine ki tarah saaf aur mantaqi tareeqe se dekhte hain? Haqeeqat is se mukhtalif hai. Har roz hamare dimagh ke samne hazaron maaloomat aati hain. Un sab ka tajziya karne ke liye dimagh shortcuts banata hai jinhein nafsiyat mein 'Cognitive Biases' kehte hain.\n\nYeh shortcuts aksar madadgar hote hain, magar kai baar yeh hamari soch par rangin chashma chadha dete hain aur humein sachai se door le jate hain.",
                    pullQuote = "Hum duniya ko waisa nahi dekhte jaisi woh hai; hum duniya ko waisa dekhte hain jaise hum khud hain."
                ),
                BookSection(
                    heading = "Chaar Mashhoor Dimaghi Dhoke",
                    body = "1. Confirmation Bias: Hum sirf wohi baatein aur saboot talash karte hain jo hamari pehle se banayi hui raaye ko sach sabit karein, aur mukhalif haqeeqat ko nazar-andaz kar dete hain.\n\n2. Spotlight Effect: Humein lagta hai ke mehfil ya road par har shakhs humein hi ghour se dekh raha hai aur hamari ghaltiyan gin raha hai. Haqeeqat mein har koi apni hi fikron mein uljha hota hai.\n\n3. Sunk Cost Fallacy: Kisi ghalat kaam, rishte ya sarmaye mein waqt ya paisa lag chuka hai, sirf is wajah se usmein aur nuqsan uthate rehna.\n\n4. Negativity Bias: Das tareefon se zyada ek tanqeed dil par lagti hai, kyunke dimagh khatre ko khushi se zyada yaad rakhta hai."
                ),
                BookSection(
                    heading = "Dunning-Kruger Effect",
                    body = "Nafsiyat ki ek dilchasp tehqeeq batati hai ke jab kisi ilm ke bare mein maaloomat bahut kam hoti hain, toh insan ko lagta hai ke woh sab kuch jaanta hai. Lekin jaise jaise woh gehrai mein padhta hai, use ehsaas hota hai ke ilm kitna wasee hai aur woh kitna kam jaanta hai. Isliye asli ilm aksar aajzi (humility) lata hai aur adhoora ilm behas."
                ),
                BookSection(
                    heading = "Soch Ki Safai Kaise Karein?",
                    body = "Apne dimaghi dhokon se bachne ka behtareen tareeqa 'Zehni Lachaak' (Intellectual Humility) hai. Kisi bhi sakht raaye par pohnchne se pehle khud se ek sawal poochein: 'Agar main ghalat hua toh iski kya daleel ho sakti hai?' Aur jab mehfil mein jhijhak ho, toh yaad rakhein ke doosre log aapke bare mein utna nahi soch rahe jitna aap samajh rahe hain."
                )
            ),
            keyTakeaways = listOf(
                "Confirmation Bias humein sirf apni pasand ka sach dekhne par majboor karta hai.",
                "Spotlight Effect ki wajah se hum 'Log kya kahenge' ka zaroorat se zyada bojh uthate hain.",
                "Negativity Bias ki wajah se ek bura waqia das achhe waqiat par bhaari lagta hai — isliye shukr-guzari ko shaoori taur par yaad rakhna padta hai."
            ),
            practicalExerciseTitle = "Amli Mashq: Doosra Rukh (Steelmanning)",
            practicalExerciseSteps = listOf(
                "Aaj kisi aisi baat ya shakhs ke bare mein sochein jis par aapka faisla bahut sakht hai.",
                "Kam az kam 2 mantaqi wajuhat sochein ke samne wala apne nazariye mein sahi kyun mehsoos kar raha hoga.",
                "Yaad karein ke pichle hafte kisi ki aisi ghalti jo aapne notice ki thi — kya aapko aaj uski tafseel yaad hai? Nahi! Log aapki chhoti ghaltiyan bhi aise hi bhool jate hain."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Aapki zindagi ke faislon par sab se zyada asar kis dimaghi dhoke ka hota hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Log kya kahenge ya mere bare mein kya sochenge (Spotlight Effect)",
                        insight = "Yaad rakhein: har insan apni kahani ka hero hai aur aap uski zindagi mein sirf ek guzarta hua kirdar. Apni khushi ko doosron ke farzi khayal par qurban na karein."
                    ),
                    ReflectionOption(
                        label = "Din bhar ki das achhi baatein bhool kar ek tanqeed ko yaad rakhna (Negativity Bias)",
                        insight = "Hamara qadeem dimagh khatron ko yaad rakhne ke liye bana hai. Raat ko 3 achhi cheezein likhna is bias ko balance karta hai."
                    ),
                    ReflectionOption(
                        label = "Jo kaam pehle hi shuru kar diya hai, nuksan ke bawajood use chhod na pana (Sunk Cost)",
                        insight = "Beeta hua waqt wapas nahi aata, magar aane wala waqt bachaya ja sakta hai. Faisla maazi par nahi, mustaqbil ke faide par karein."
                    )
                )
            )
        ),
        Chapter(
            id = 5,
            romanNumber = "Baab 05",
            title = "Taluqat Aur Attachment Styles",
            englishTitle = "Relationships & Attachment Theory",
            subtitle = "Hamare bachpan ke rishte aaj hamari mohabbat aur dosti kaise tay karte hain?",
            category = BookCategory.RELATIONSHIPS,
            readingMinutes = 8,
            sections = listOf(
                BookSection(
                    heading = "Mohabbat Aur Taluq Ka Bunyadi Naqsha",
                    body = "Kuch log rishton mein bahut jaldi be-chain ho jate hain aur har waqt yaqeen-dihani chahte hain; kuch log qareeb aane se darte hain aur faasla rakhna pasand karte hain; aur kuch log itminan se bharosa kar lete hain. Aisa kyun hota hai?\n\nBritish maahir-e-nafsiyat John Bowlby aur Mary Ainsworth ne sabit kiya ke zindagi ke shuruati saalon mein hamare walidain ya dekh-bhaal karne walon ka rawaiya hamare zehn mein rishton ka ek androoni naqsha (Attachment Style) bana deta hai.",
                    pullQuote = "Hum aksar wohi mohabbat talash karte hain jiski humein bachpan mein aadat hoti hai — chahe woh sukoon de ya be-chaini."
                ),
                BookSection(
                    heading = "Chaar Attachment Styles",
                    body = "1. Secure (Mutawazan): Yeh log qareeb aane se nahi darte aur tanha rehne se bhi nahi ghabrate. Woh apni zaroorat saaf bol dete hain aur doosre ki hadd ka ehtram karte hain.\n\n2. Anxious (Be-Chain): Inhein hamesha chhode jane ka khauf rehta hai. Agar jawab der se aaye ya lehja thoda badle toh yeh foran pareshan ho jate hain aur zyada tawajjo mangte hain.\n\n3. Avoidant (Guraiz-Paa): Qareeb aane par inka dum ghutne lagta hai. Jab koi jazbati taur par nazdeek aata hai, toh yeh piche hat jate hain aur khud ko kaam ya khamoshi mein chhupa lete hain.\n\n4. Fearful-Avoidant: Yeh mohabbat chahte bhi hain aur us se darte bhi hain — ek qadam aage aur do qadam peeche."
                ),
                BookSection(
                    heading = "Healthy Boundaries: Dewar Nahi, Darwaza",
                    body = "Rishton mein 'Boundaries' (Hudood) banana khud-garzi nahi hoti. Boundary ka matlab nafrat ya dewar khadi karna nahi, balki ek aisa darwaza banana hai jahan yeh tay ho ke aapke saath kis tarah ka rawaiya qabil-e-qabool hai. Jo shakhs 'Nahi' nahi keh sakta, uski 'Haan' bhi aksar dil se nahi hoti — aur andar hi andar kadwahat paida karti hai."
                ),
                BookSection(
                    heading = "Kya Attachment Style Badal Sakta Hai?",
                    body = "Khush-khabri yeh hai ke attachment style patthar par lakeer nahi hai. Ise 'Earned Security' ke zariye badla ja sakta hai. Jab aap apne patterns ko pehchan kar khud ko sukoon dena seekhte hain, khul kar magar narmi se apni baat kehte hain, aur aise logon ka intikhab karte hain jo jazbati taur par mustahkam hon, toh aapke rishte gehre aur pur-sukoon hone lagte hain."
                )
            ),
            keyTakeaways = listOf(
                "Rishton mein hamare darr aur fasle aksar bachpan ke attachment patterns ka aaina hote hain.",
                "Anxious aur Avoidant log aksar ek doosre ki taraf khinchte hain — jise 'Anxious-Avoidant Trap' kehte hain.",
                "Saaf aur narm hudood (Boundaries) rishton ko todti nahi, balki unhein ehtram aur lambi umar deti hain."
            ),
            practicalExerciseTitle = "Amli Mashq: 'Main' Se Baat Shuru Karein",
            practicalExerciseSteps = listOf(
                "Agli baar kisi azeez se shikayat karte waqt 'Tum hamesha aisa karte ho' kehne se bachein.",
                "Iski jagah 'I-Statement' istemal karein: 'Jab aisa hota hai, toh mujhe [ehsaas] mehsoos hota hai, aur mujhe [zaroorat] ki umeed hoti hai.'",
                "Kisi ek chhoti si cheez par narm magar saaf 'Nahi' kehne ki mashq karein bina lambi safai diye."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Rishton mein jab koi aapse bahut zyada jazbati qareeb hone ki koshish kare, toh aap kaisa mehsoos karte hain?",
                options = listOf(
                    ReflectionOption(
                        label = "Khushi aur itminan mehsoos hota hai",
                        insight = "Yeh Secure attachment ki khubsurat alamat hai — aap qurb aur azaadi dono ke beech tawazun rakh sakte hain."
                    ),
                    ReflectionOption(
                        label = "Shuru mein achha lagta hai, magar phir lagta hai ke woh mujhe chhod na dein",
                        insight = "Yeh Anxious attachment ki taraf ishara hai. Apni khud-etimadi ko doosre ke rawaiye se azaad karna aapko sukoon dega."
                    ),
                    ReflectionOption(
                        label = "Thodi ghutan ya apni azaadi khone ka darr lagta hai",
                        insight = "Yeh Avoidant pattern ho sakta hai. Azaadi zaroori hai, magar bharosemand logon ko thoda andar aane dena rishton ko gehra banata hai."
                    )
                )
            )
        )
    )
}
