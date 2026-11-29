package com.example.data

import com.example.model.BookCategory
import com.example.model.BookSection
import com.example.model.Chapter
import com.example.model.CognitiveBiasCard
import com.example.model.ReflectionOption
import com.example.model.SelfReflectionQuestion

object PsychologyBookPartTwo {
    val chapters: List<Chapter> = listOf(
        Chapter(
            id = 6,
            romanNumber = "Baab 06",
            title = "Khauf, Stress Aur Overthinking",
            englishTitle = "Anxiety & The Overthinking Mind",
            subtitle = "Jab dimagh kal ke khatron ki farzi filmein aaj chalane lage",
            category = BookCategory.PEACE,
            readingMinutes = 7,
            sections = listOf(
                BookSection(
                    heading = "Overthinking Kya Hai?",
                    body = "Overthinking kisi masle ko hal karne ka naam nahi hai; yeh ek hi khayal ke gird bina kisi nateeje ke ghoomte rehne ka naam hai. Jaise car ki chabi ghumane ke baad engine chal raha ho, magar gaadi neutral gear mein ho — shor aur petrol dono kharch hote hain, par safar ek inch aage nahi badhta.\n\nHamara dimagh overthinking isliye karta hai kyunke use lagta hai ke agar main har mumkina nuqsan ke bare mein pehle se soch lunga, toh main khud ko dard se bacha lunga.",
                    pullQuote = "Fikr (Worry) aane wale kal ka bojh aaj nahi kam karti; woh sirf aaj ka sukoon chheen leti hai."
                ),
                BookSection(
                    heading = "Fight, Flight, Ya Freeze?",
                    body = "Hazaaron saal pehle jab jungle mein sher samne aata tha, toh jism mein Cortisol aur Adrenaline behne lagte thay — ya toh lado (Fight), ya bhaago (Flight), ya bilkul sunn ho jao (Freeze). Aaj sher nahi hai, magar boss ki email, imtihan ka result, ya maali pareshani ko hamara dimagh usi sher ki tarah samajhta hai.\n\nJab stress roz ka mamool ban jaye, toh jism hamesha 'High Alert' par rehta hai. Iske nateeje mein neend kharab hoti hai, kandhon mein dard rehta hai, aur chhoti baatein pahad lagne lagti hain."
                ),
                BookSection(
                    heading = "Dimagh Ko Haal (Present) Mein Wapas Lana",
                    body = "Udasi aksar maazi (past) mein rehti hai aur anxiety mustaqbil (future) mein. Sukoon sirf aur sirf 'Is Lamhe' (Present Moment) mein milta hai. Jab aapka dimagh 'Kya hoga agar...' ki kahaniyan bun raha ho, toh use mantaq se nahi, balki aapke hawaas (5 senses) se wapas laya jata hai.\n\nIske liye duniya bhar ke psychologists '5-4-3-2-1 Grounding Technique' istemal karte hain, jo foran nervous system ko batati hai ke 'Abhi is waqt main mehfooz hoon'."
                ),
                BookSection(
                    heading = "Control Aur Tasleem Ka Dayra",
                    body = "Greek falsafi Epictetus ka usool jadeed CBT (Cognitive Behavioral Therapy) ki bunyad hai: har cheez ko do hisson mein baantein — jo mere ikhtiyar mein hai (meri koshish, mera rawaiya, mere alfaaz) aur jo mere ikhtiyar mein nahi (mausam, doosron ka mizaj, guzra hua waqt). Apni zehni energy sirf pehle hisse par lagana overthinking ka sab se bada ilaj hai."
                )
            ),
            keyTakeaways = listOf(
                "Overthinking control paane ki ek nakam koshish hai jo sirf thakan badhati hai.",
                "Anxiety ke waqt mantaqi behas karne ke bajaye jism aur hawaas ko shant karna zyada asardar hota hai.",
                "Jis cheez par aapka ikhtiyar nahi, us par sochna zehni taqat ka zaya hai."
            ),
            practicalExerciseTitle = "Amli Mashq: 5-4-3-2-1 Grounding",
            practicalExerciseSteps = listOf(
                "Apne aas-paas 5 cheezein dekhein aur unke naam dil mein dohraayein (maslan: pankha, kitaab, darwaza...).",
                "4 cheezein chhoo kar unka ehsaas karein (mez ki satah, kapde ka narm-pan, thandi hawa).",
                "3 awazein ghour se sunein, 2 khushbu ya bo soonghein, aur 1 lambi saans chhod kar pait ke dheele hone ko mehsoos karein."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Raat ko sone se pehle aapka zehn sab se zyada kis tarah ke khayalat mein ulajhta hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Din mein hui baaton par afsos: 'Mujhe aise nahi, waise bolna chahiye tha'",
                        insight = "Yeh 'Rumination' hai. Apne zehn ko yaad dilaayein ke aapne us waqt apni samajh ke mutabiq behtareen kiya — ab woh bab band ho chuka hai."
                    ),
                    ReflectionOption(
                        label = "Kal aur aane wale mahinon ke khatrat aur zimmedariyan",
                        insight = "Aisi surat mein kaagaz par kal ke sirf 2 aham kaam likh lena dimagh ko itminan deta hai ke kuch bhoolega nahi."
                    ),
                    ReflectionOption(
                        label = "Neend aate hi dimagh aasani se shant ho jata hai",
                        insight = "Yeh mazboot zehni lachaak (resilience) ki nishani hai — aap kaam aur aaram ke beech lakir kheenchna jaante hain."
                    )
                )
            )
        ),
        Chapter(
            id = 7,
            romanNumber = "Baab 07",
            title = "Khud-Etimadi Aur Imposter Syndrome",
            englishTitle = "Self-Worth & Growth Mindset",
            subtitle = "Andar ki tanqeedi awaz ko dost kaise banayein?",
            category = BookCategory.MIND,
            readingMinutes = 6,
            sections = listOf(
                BookSection(
                    heading = "Imposter Syndrome: 'Main Is Qabil Nahi'",
                    body = "Kya kabhi kamyabi milne ke bawajood aapko laga hai ke yeh sirf tukka tha, aur kisi din sab ko pata chal jayega ke aap utne qabil nahi hain? Ise nafsiyat mein 'Imposter Syndrome' kehte hain. Hairat ki baat yeh hai ke yeh ehsaas aksar sab se zyada mehnati aur zimmedar logon mein paya jata hai.\n\nJab hum apni kamyabi ko 'qismat' aur apni ghalti ko 'na-ahli' samajhte hain, toh hamari khud-etimadi hamesha hawa mein latki rehti hai.",
                    pullQuote = "Asal khud-etimadi yeh nahi ke 'Main sab se behtar hoon'; asal khud-etimadi yeh hai ke 'Main ghalti ke baad bhi seekh sakta hoon'."
                ),
                BookSection(
                    heading = "Fixed Mindset Banam Growth Mindset",
                    body = "Stanford University ki psychologist Carol Dweck ne do tarah ki zehniyat bayan ki hain:\n\nFixed Mindset mein insan samajhta hai ke zahanat aur salahiyat paidaishi aur jamood ka shikar hain — isliye woh nakaami ke darr se naye challenges se bachta hai.\n\nGrowth Mindset mein insan manta hai ke dimagh ek patha (muscle) ki tarah hai jo mashq aur ghaltiyon se mazboot hota hai. Jab aap 'Main yeh nahi kar sakta' ke aage sirf ek lafz 'Abhi' laga dete hain ('Main yeh ABHI nahi kar sakta'), toh poora manzar badal jata hai."
                ),
                BookSection(
                    heading = "Inner Critic Ko Khamosh Karne Ka Hunar",
                    body = "Hamare andar ek sakht naqqad (Inner Critic) baitha hota hai jo hamari har chhoti laghzish par humein zaleel karta hai. Ek aasan test karein: jo sakht alfaaz aap apni ghalti par khud ko kehte hain, kya aap wohi alfaaz apne kisi pyare dost ko uski ghalti par kahenge?\n\nNahi na! Nafsiyat isay 'Self-Compassion' (Khud-Rehmi) kehti hai — yani khud se wahi narmi aur hosla-afzai karna jo aap apne azeez-tareen dost se karte hain. Tehqeeq sabit karti hai ke khud ko maaro-peeto karne wale nahi, balki khud par reham karne wale log tez tarakki karte hain."
                ),
                BookSection(
                    heading = "Muqablay Ka Zehar",
                    body = "Social media ke daur mein hum apni 'Backstage' (mushkilat aur nakaami) ka muqabla doosron ki 'Highlight Reel' (sirf kamyabiyon) se karte hain. Apni qadr doosron se aage nikalne mein nahi, balki apne kal ke muqable mein aaj thoda behtar hone mein dhoondein."
                )
            ),
            keyTakeaways = listOf(
                "Imposter Syndrome qabiliyat ki kami nahi, balki khud par be-ja shaq aur sakht miyar ka nateeja hai.",
                "Growth Mindset nakaami ko 'khatma' nahi balki 'maloomat aur seekhne ka zariya' samajhta hai.",
                "Self-Compassion insan ko sust nahi banati, balki nakaami ke baad dobara uthne ki himmat deti hai."
            ),
            practicalExerciseTitle = "Amli Mashq: Dost Wala Nazariya",
            practicalExerciseSteps = listOf(
                "Apni kisi haaliya ghalti ya nakaami ko yaad karein jis par aap khud ko bura-bhala keh rahe thay.",
                "Tasavvur karein ke aapka behtareen dost isi haal mein aapke paas aaya hai — aap use kya tasalli aur mashwara denge?",
                "Ab wohi jumle bilkul usi narmi ke saath khud se kahein aur likhein."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Jab aap kisi naye aur mushkil kaam mein pehli baar nakaam hote hain, toh aapka androoni lehja kaisa hota hai?",
                options = listOf(
                    ReflectionOption(
                        label = "'Mujh se kabhi kuch sahi hota hi nahi'",
                        insight = "Yeh Fixed Mindset aur sakht Inner Critic ki awaz hai. Ek ghalti poori shakhsiyat ki tareef nahi hoti."
                    ),
                    ReflectionOption(
                        label = "'Mujhe shayad is tarah nahi, kisi aur tareeqe se koshish karni chahiye'",
                        insight = "Shabash! Yeh Growth Mindset hai jo nakaami ko rasta badalne ke ishare ke taur par leta hai."
                    ),
                    ReflectionOption(
                        label = "'Ab log kya sochenge ke main haar gaya'",
                        insight = "Yahan nakaami ka darr kamyabi ki khwahish se bada ho gaya hai. Seekhne ka amal hamesha thoda be-dhanga hota hai."
                    )
                )
            )
        ),
        Chapter(
            id = 8,
            romanNumber = "Baab 08",
            title = "Samaji Nafsiyat Aur Bheed Ka Asar",
            englishTitle = "Social Psychology & Influence",
            subtitle = "Log bheed ke peeche kyun chal padte hain aur asar-o-rasookh kaise kaam karta hai?",
            category = BookCategory.RELATIONSHIPS,
            readingMinutes = 6,
            sections = listOf(
                BookSection(
                    heading = "Insan Ek Samaji Makhlooq Hai",
                    body = "Qadeem zamane mein qabeele se alag ho jane ka matlab maut hota tha. Isliye hamare DNA mein yeh khauf bas gaya ke 'agar main sab se alag hua, toh mujhe nikal diya jayega'. Aaj bhi jab hum kisi mehfil mein hote hain aur sab ek baat par haan keh rahe hon, toh hamara dil ghalat baat par bhi chup rehne ya haan milane ko kehta hai.\n\nSolomon Asch ke mashhoor tajurbe mein dekha gaya ke sirf bheed ke dabao mein aakar sehatmand log bhi lambi lakeer ko chhoti lakeer keh dete hain.",
                    pullQuote = "Bheed ke saath chalna aasan hota hai, magar aksar raaste ki asli pehchan bheed se hat kar sochne walon ko hoti hai."
                ),
                BookSection(
                    heading = "Social Proof Aur Bystander Effect",
                    body = "1. Social Proof: Jis restaurant ke bahar line lagi ho, humein uska khana khud ba khud lazeez lagne lagta hai. Jab humein faisla karne mein shaq ho, toh hum doosron ko dekh kar naqal karte hain.\n\n2. Bystander Effect: Nafsiyat ki ek hairat-angez haqeeqat yeh hai ke agar kisi hadse ke waqt wahan 1 shakhs maujood ho, toh madad milne ka imkan zyada hota hai banisbat iske ke wahan 50 log khade hon! Kyunke bheed mein har koi sochta hai ke 'koi aur madad kar dega'."
                ),
                BookSection(
                    heading = "Asar-o-Rasookh (Persuasion) Ke Teen Usool",
                    body = "Dr. Robert Cialdini ne bataya ke log doosron ki baat kyun maante hain:\n\n- Reciprocity (Ehsan ka badla): Jab koi humein bina mange chhota sa tohfa ya izzat deta hai, toh hum par uski baat manne ka qudrati bojh mehsoos hota hai.\n- Scarcity (Kami): Jo cheez kam waqt ya kam tadad mein ho ('Sirf aaj ke liye'), hamara zehn use zyada qeemti samajhta hai.\n- Liking (Pasandidagi): Hum un logon ki baat zyada maante hain jo hamari tarah dikhte, bolte ya hamari sachhi tareef karte hain."
                ),
                BookSection(
                    heading = "Apni Soch Ki Azaadi Bachana",
                    body = "In samaji asaraat ko samajhne ke do faide hain: pehla, aap marketing, social media trends aur jazbati manipulation se khud ko bacha sakte hain. Doosra, kisi mushkil waqt mein bheed ka intizar karne ke bajaye khud pehal karne wale ban sakte hain."
                )
            ),
            keyTakeaways = listOf(
                "Conformity aur Social Proof ki wajah se hum aksar apni aqal ke bajaye aksariyat ki naqal karte hain.",
                "Bystander Effect ki wajah se bheed mein zimmedari taqseem ho jati hai — kisi ek ko naam lekar pukarna madad ko yaqeeni banata hai.",
                "Scarcity aur Reciprocity ke usoolon ko samajh kar aap jald-bazi ke ghalat faislon se bach sakte hain."
            ),
            practicalExerciseTitle = "Amli Mashq: 24-Ghante Ka Rule",
            practicalExerciseSteps = listOf(
                "Agli baar jab koi 'Limited Time Offer' ya trend dekh kar foran kharidari ya faisle ka dil kare, toh khud par 24 ghante ki pabandi lagayein.",
                "Khud se poochein: 'Kya mujhe yeh cheez waqai chahiye, ya mujhe sirf doosron ke paas dekh kar talab ho rahi hai?'",
                "Kisi chhoti si mehfil mein adab ke saath apni alag magar sachhi raaye rakhne ki himmat karein."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Aapki kharidari ya lifestyle ke faislon mein 'Social Proof' (doosron ko dekh kar pasand aana) ka kitna kirdar hota hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Kaafi zyada — agar sab le rahe hain toh achha hi hoga",
                        insight = "Aapka dimagh Social Proof par tezi se bharosa karta hai. Kharidari se pehle apni asli zaroorat check karna aapko bachat aur sukoon dega."
                    ),
                    ReflectionOption(
                        label = "Main reviews dekhta hoon magar apni zaroorat ke mutabiq faisla karta hoon",
                        insight = "Behtareen tawazun! Aap doosron ke tajurbe se seekhte hain magar bheed ke peeche aankh band kar ke nahi chalte."
                    ),
                    ReflectionOption(
                        label = "Jo sab karein, main aksar uske ulta karta hoon",
                        insight = "Azaad khayali achhi hai, magar sirf mukhalifat mein faisla karna bhi ek tarah ka bheed ke dabao ka rad-e-amal hota hai."
                    )
                )
            )
        ),
        Chapter(
            id = 9,
            romanNumber = "Baab 09",
            title = "Neend, Khwab Aur Zehn Ki Marammat",
            englishTitle = "Sleep, Dreams & Memory",
            subtitle = "Raat ki khamoshi mein dimagh apni safai aur marammat kaise karta hai?",
            category = BookCategory.PEACE,
            readingMinutes = 6,
            sections = listOf(
                BookSection(
                    heading = "Neend Waqt Ka Zaya Nahi, Zehn Ki Khurak Hai",
                    body = "Aaj ke tez daur mein kam sone ko fakhr ki baat samjha jata hai — 'Neend toh sust logon ke liye hai'. Magar neuroscience ne sabit kar diya hai ke neend ke baghair insan ka dimagh bilkul ek aise daftar ki tarah ho jata hai jahan hafton se kachra na nikala gaya ho.\n\nJab hum gehri neend mein hote hain, toh dimagh ka 'Glymphatic System' khul jata hai aur din bhar ki jama shuda zehreeli proteins aur zehni thakan ko dho kar saaf kar deta hai.",
                    pullQuote = "Ek achhi raat ki neend woh muft therapy hai jo aapke dimagh ke zakhmon par marham rakhti hai."
                ),
                BookSection(
                    heading = "Neend Ke Marahil Aur REM Sleep",
                    body = "Hamari neend 90-minute ke chakron (cycles) mein chalti hai. Pehle hisse mein gehri jismani neend (Deep Sleep) aati hai jo jism ki marammat karti hai aur din bhar padhi hui baaton ko yaaddasht mein mehfooz karti hai.\n\nDoosre hisse mein REM (Rapid Eye Movement) sleep aati hai — jahan hum khwab dekhte hain. REM sleep ko maahireen 'Emotional First Aid' kehte hain. Is dauran dimagh din ke talkh waqiat se unka jazbati dard alag kar deta hai aur sirf tajurba mehfooz rakhta hai. Yahi wajah hai ke subah uth kar raat wali pareshani thodi halki lagti hai."
                ),
                BookSection(
                    heading = "Neend Ki Kami Aur Chidhchidapan",
                    body = "Agar aap 6 ghante se kam sote hain, toh aapka Amygdala (ghusse aur darr ka markaz) 60 feesad zyada tez react karne lagta hai! Aksar jis cheez ko hum 'depression' ya 'bad-mizaji' samajh rahe hote hain, uski bunyad musalsal neend ki kami aur raat der tak screen ki neeli roshni (Blue Light) hoti hai jo Melatonin hormone ko rok deti hai."
                ),
                BookSection(
                    heading = "Khwabon Ki Zuban",
                    body = "Khwab sirf be-tarteeb tasweerein nahi hote; aksar yeh hamare la-shaoor ki un uljhanon aur khwahishon ko dohrate hain jin par humne din mein dhyan nahi diya. Khwabon ke zariye dimagh nayi cheezon ko purani yaadon se jod kar takhleeqi (creative) hal bhi nikalta hai."
                )
            ),
            keyTakeaways = listOf(
                "Neend ke dauran dimagh apni zehreeli safai karta hai aur nayi yaadein pakki karta hai.",
                "REM sleep aur khwab jazbati zakhmon ko bharne ka qudrati nizam hain.",
                "Sone se 45 minute pehle phone band kar dena agle din ke mizaj aur focus ko bilkul badal deta hai."
            ),
            practicalExerciseTitle = "Amli Mashq: 3-2-1 Neend Ka Nizam",
            practicalExerciseSteps = listOf(
                "Sone se 3 ghante pehle bhaari khana aur chai/coffee band karein.",
                "Sone se 2 ghante pehle kaam aur pareshan karne wali baatein khatam karein.",
                "Sone se 1 ghanta pehle mobile screen band kar dein — iski jagah 10 minute halka mutala ya gehri saansein lein."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Raat ko sone mein aksar kaun si aadat sab se badi rukawat banti hai?",
                options = listOf(
                    ReflectionOption(
                        label = "Bistar par let kar phone scroll karna ('Bas 5 minute aur')",
                        insight = "Phone ki roshni aur naye notifications dimagh ko dopahar jaisa jaagta rakhte hain. Phone ko charging par bistar se door rakhna sab se asardar hal hai."
                    ),
                    ReflectionOption(
                        label = "Bistar par jate hi din bhar ki fikrein yaad aana",
                        insight = "Sone se pehle 5 minute 'Brain Dump' karein — jo bhi fikr ya kaam hai use ek diary mein likh kar dimagh ko farigh kar dein."
                    ),
                    ReflectionOption(
                        label = "Neend ka waqt roz badalta rehta hai",
                        insight = "Dimagh ki androoni ghadi (Circadian Rhythm) ko har roz ek hi waqt par jaagne ki aadat pasand hai — chahe weekend hi kyun na ho."
                    )
                )
            )
        ),
        Chapter(
            id = 10,
            romanNumber = "Baab 10",
            title = "Khushi Ki Haqeeqat Aur Maqsad-e-Hayat",
            englishTitle = "Positive Psychology & Ikigai",
            subtitle = "Cheezon ke piche bhaagne ke bajaye asli aur paidaar sukoon kaise milta hai?",
            category = BookCategory.PEACE,
            readingMinutes = 8,
            sections = listOf(
                BookSection(
                    heading = "Hedonic Treadmill: Khushi Kyun Udh Jati Hai?",
                    body = "Hum sochte hain ke 'Jab naya phone mil jayega, ya job lag jayegi, ya ghar ban jayega, toh main hamesha khush rahunga'. Magar hota kya hai? Kuch hafton ya mahinon ke baad wohi nayi cheez aam lagne lagti hai aur hum phir usi purani be-chaini par wapas aa jate hain.\n\nNafsiyat mein ise 'Hedonic Treadmill' kehte hain — insani zehn har nayi suhulat ka aadi ho jata hai. Agar khushi ka dar-o-madar sirf bahari cheezon par ho, toh insan hamesha daudta rehta hai aur kabhi manzil par nahi pohanchta.",
                    pullQuote = "Asli sukoon us waqt nahi milta jab har khwahish poori ho jaye; asli sukoon tab milta hai jab jo maujood hai uski qadr dil mein utar aaye."
                ),
                BookSection(
                    heading = "Flow State Aur Shukr-Guzari Ki Science",
                    body = "Psychologist Mihaly Csikszentmihalyi ne dekha ke insan sab se zyada khush tab hota hai jab woh kisi aise kaam mein dooba ho jo uski salahiyat ko halka sa challenge kare — jise 'Flow State' kehte hain, jab waqt guzarne ka ehsaas hi na rahe.\n\nDoosri taraf, Shukr-guzari (Gratitude) sirf ek akhlaqi baat nahi, balki dimagh ki chemistry badalne ka tareeqa hai. Jab aap roz 3 chhoti naimaton par dil se shukr mehsoos karte hain, toh dimagh mein Serotonin aur Dopamine barhta hai aur hasad kam hota hai."
                ),
                BookSection(
                    heading = "Viktor Frankl Aur Maqsad Ki Taqat",
                    body = "Mashhoor psychiatrist Viktor Frankl ne Nazi camps ke bad-tareen halaat dekhne ke baad apni kitab 'Man's Search for Meaning' mein likha ke insan har dukh bardaasht kar sakta hai agar uski zindagi mein koi 'Kyun' (Maqsad) maujood ho.\n\nJapan mein isi ko 'Ikigai' kehte hain — yani woh nuqta jahan aapki pasand, aapka hunar, duniya ki zaroorat aur aapki rozi aapas mein milte hain. Maqsad sirf kisi bade inqilab ka naam nahi; apne ghar walon ke chehre par muskurahat lana ya apna kaam imandari se karna bhi ek aala maqsad hai."
                ),
                BookSection(
                    heading = "Kitab Ka Ikhtitam: Safar Jari Hai",
                    body = "Is kitab ke 10 abwab padh kar aapko ehsaas hua hoga ke insani zehn koi mashin nahi, balki ek zinda bagh hai. Kabhi ismein khizan aati hai, kabhi bahar. Apne la-shaoor ko samajhna, jazbaat ka ehtram karna, chhoti aadatein banana, aur rishton mein sachai rakhna — yahi woh chabiyan hain jo ek pur-sukoon zindagi ka darwaza kholti hain.\n\nKhud par sakhti kam karein, sawal zyada poochein, aur har din thoda sa shaoor ke saath jeeyein."
                )
            ),
            keyTakeaways = listOf(
                "Hedonic Treadmill ki wajah se bahari cheezon ki khushi waqti hoti hai; androoni itminan qadr-dani se aata hai.",
                "Shukr-guzari aur gehri mashghuliyat (Flow State) dimagh ko paidaar khushi dete hain.",
                "Zindagi mein ek saaf maqsad (Meaning) mushkil tareen halaat mein bhi insan ko tootne nahi deta."
            ),
            practicalExerciseTitle = "Amli Mashq: Teen Shukr Aur Ek Maqsad",
            practicalExerciseSteps = listOf(
                "Aaj raat teen aisi chhoti cheezein likhein jinke liye aap shukr-guzar hain (maslan: ek garam cup chai, kisi ki muskurahat, sehatmand saans).",
                "Sochein ke kaun sa ek kaam karte waqt aapko waqt ka hosh nahi rehta (Flow) — is hafte uske liye 30 minute nikaalein.",
                "Kisi ek shakhs ko aaj bina kisi matlab ke ek chhota sa shukriya ya tareef ka paigham bhejein."
            ),
            reflection = SelfReflectionQuestion(
                prompt = "Is mukammal kitab ke baad, aap apni zindagi mein sab se pehle kaun si ek tabdeeli lana chahenge?",
                options = listOf(
                    ReflectionOption(
                        label = "Apne jazbaat aur overthinking ko shant karna",
                        insight = "Khubsurat irada! Baab 2 (90-second rule) aur Baab 6 (5-4-3-2-1 grounding) rozana aapke behtareen saathi sabit honge."
                    ),
                    ReflectionOption(
                        label = "Chhoti magar pakki achhi aadatein banana",
                        insight = "Aala! Baab 3 ka 2-minute rule aaj hi kisi ek chhote kaam par aazmayein — qatra qatra darya banta hai."
                    ),
                    ReflectionOption(
                        label = "Apne rishton aur khud se taaluq ko behtar banana",
                        insight = "Sab se qeemti intekhab! Khud se narmi (Baab 7) aur doosron se saaf hudood (Baab 5) zindagi ko roshan kar dengi."
                    )
                )
            )
        )
    )

    val cognitiveBiases: List<CognitiveBiasCard> = listOf(
        CognitiveBiasCard(
            id = "confirmation",
            title = "Confirmation Bias",
            englishName = "Apni Baat Ka Saboot Dhoondna",
            dailyExample = "Jab aap kisi shakhs ko na-pasand karne lagein, toh uski har achhai mein bhi koi chhupi hui burai nazar aane lage.",
            explanation = "Hamara zehn nayi haqeeqat seekhne ke bajaye sirf un maaloomat ko jama karta hai jo hamare purane khayal ko sahi sabit karein.",
            antidote = "Khud se poochein: 'Agar is baat ka ulta sach hota, toh main kaise pehchanta?'"
        ),
        CognitiveBiasCard(
            id = "spotlight",
            title = "Spotlight Effect",
            englishName = "Sab Mujhe Dekh Rahe Hain",
            dailyExample = "Kapdon par chhota sa daagh lagne ya baat karte waqt lafz atakne par yeh lagna ke poora kamra sirf aap par hans raha hai.",
            explanation = "Hum apni kamiyon par ek tez roshni daal kar samajhte hain ke baqi duniya ki nazar bhi usi par hai, jabke har koi apni fikron mein gum hota hai.",
            antidote = "Yaad karein: Pichle haftay aapne kisi doosre ki kaun si chhoti ghalti notice ki thi? Taqreeban kuch nahi!"
        ),
        CognitiveBiasCard(
            id = "catastrophizing",
            title = "Catastrophizing",
            englishName = "Chhoti Baat Ko Qayamat Banana",
            dailyExample = "Boss ne kaha 'Shaam ko baat karni hai', aur aapne soch liya ke shayad naukri khatam hone wali hai.",
            explanation = "Kisi bhi ghair-yaqeeni haalat mein dimagh foran sab se bura aur tabah-kun nateeja farz kar leta hai taake khatre ke liye tayyar rahe.",
            antidote = "Teen sawal likhein: Sab se bura kya hoga? Sab se behtar kya hoga? Aur sab se zyada mumkin (realistic) kya hai?"
        ),
        CognitiveBiasCard(
            id = "sunk_cost",
            title = "Sunk Cost Fallacy",
            englishName = "Pichle Waqt Ki Wajah Se Ghalat Raste Par Rehna",
            dailyExample = "Boring film sirf isliye poori dekhna kyunke ticket ke paise de chuke hain, ya kisi nuqsan-deh kaam ko purani mehnat ki wajah se na chhodna.",
            explanation = "Dimagh guzre hue nuqsan ko tasleem karne se ghabrata hai aur use bharne ke liye mazeed waqt zaya karta hai.",
            antidote = "Faisla karte waqt guzre hue waqt ko bhool kar poochein: 'Agar main aaj zero se shuru karta, toh kya phir bhi yahi chunta?'"
        )
    )
}
