package com.example.model

enum class BookCategory(val label: String, val englishTag: String) {
    ALL("Sab Abwab", "All"),
    MIND("Zehn", "Mind & Cognition"),
    EMOTIONS("Jazbaat", "Emotions"),
    HABITS("Aadat", "Habits & Focus"),
    RELATIONSHIPS("Rishte", "Relationships"),
    PEACE("Sukoon", "Inner Peace")
}

data class BookSection(
    val heading: String,
    val body: String,
    val pullQuote: String? = null
)

data class ReflectionOption(
    val label: String,
    val insight: String
)

data class SelfReflectionQuestion(
    val prompt: String,
    val options: List<ReflectionOption>
)

data class Chapter(
    val id: Int,
    val romanNumber: String,
    val title: String,
    val englishTitle: String,
    val subtitle: String,
    val category: BookCategory,
    val readingMinutes: Int,
    val sections: List<BookSection>,
    val keyTakeaways: List<String>,
    val practicalExerciseTitle: String,
    val practicalExerciseSteps: List<String>,
    val reflection: SelfReflectionQuestion
)

data class SavedInsight(
    val id: String,
    val chapterId: Int,
    val chapterNumber: String,
    val chapterTitle: String,
    val text: String
)

data class CognitiveBiasCard(
    val id: String,
    val title: String,
    val englishName: String,
    val dailyExample: String,
    val explanation: String,
    val antidote: String
)
