# Zehn Nama — Insani Nafsiyat Ki Mukammal Kitab (Roman Urdu)

**Zehn Nama** ek modern Jetpack Compose Android application hai jo insani nafsiyat (Human Psychology) ko asaan, dilchasp aur amli **Roman Urdu** mein pesh karti hai.

## Khususiyat (Features)

- **Mukammal 12-Abwab Kitab (+ Muqaddama & Khatima)**:
  - *Baab 01:* Insani Zehn Aur La-Shaoor (Conscious & Unconscious Mind)
  - *Baab 02:* Jazbaat Ki Science (Emotional Intelligence & 90-Second Rule)
  - *Baab 03:* Adaton Ki Tameer Aur Dimaghi Loops (Habit Loop & 2-Minute Rule)
  - *Baab 04:* Dimaghi Dhoke Aur Cognitive Biases
  - *Baab 05:* Taluqat Aur Attachment Styles
  - *Baab 06:* Khauf, Stress Aur Overthinking
  - *Baab 07:* Khud-Etimadi Aur Imposter Syndrome
  - *Baab 08:* Samaji Nafsiyat Aur Bheed Ka Asar
  - *Baab 09:* Neend, Khwab Aur Zehn Ki Marammat
  - *Baab 10:* Khushi Ki Haqeeqat Aur Maqsad-e-Hayat (Ikigai)
  - *Baab 11:* Bachpan Ke Zakhm Aur Inner Child
  - *Baab 12:* Gusse, Hasad Aur Maafi Ki Nafsiyat
- **Editorial Reader Experience**:
  - 3 Reading Themes: **Kaghaz** (Warm Ivory), **Sepia** (Parchment), aur **Shab** (Night Mode)
  - Adjustable typography (`Playfair Display`, `Lora`, `Plus Jakarta Sans`)
  - Scroll-based reading progress, bookmarks, aur saveable *Aham Nukat* (Key Takeaways)
  - Har baab ke sath *Amli Mashq* (Practical Exercise) aur interactive *Khud-Jayeza* (Self-Reflection)
- **Sawal-Jawab (Nafsiyati Rahnuma Q&A)**:
  - End-user apni **Gemini (`AIza...`)** ya **Vertex Express (`AQ....`)** API key seedha app ke andar daal kar test aur save kar sakta hai (DataStore mein local mehfooz rehti hai).
  - Har sawal par *"Asal Baat"*, *"Aage Kya Karna Hai"* ke 3 amli qadam, aur kitab ke mutalliqa Baab ka clickable hawala milta hai.
- **Nafsiyati Auzar (Psychology Toolkit)**:
  - Interactive **5-4-3-2-1 Sakoon Grounding Mashq**
  - **Cognitive Bias Explorer**

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material Design 3 (Edge-to-Edge & Adaptive Layout)
- **Navigation:** Navigation Compose
- **Persistence:** Jetpack DataStore Preferences
- **Networking:** OkHttp + `org.json` (User-supplied Gemini / Vertex Express REST API)
- **Testing:** JUnit 4 + Robolectric

## Build & GitHub Setup

1. Repository clone karein ya Android Studio mein project kholein:
   ```bash
   git clone https://github.com/talha895/talha-ai.git
   ```
2. Android Studio mein Gradle sync hone dein aur **Run** ya **Build > Build App(s) / APK(s) > Build APK(s)** chalayein.
3. App chalne ke baad **Sawal-Jawab** tab mein apni API key daal kar **Test & Save** karein.

> **Security Note:** Kabhi bhi apni API keys ya `.jks` signing keystores GitHub par commit na karein.
