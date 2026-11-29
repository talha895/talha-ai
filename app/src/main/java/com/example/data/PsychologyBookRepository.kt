package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.Chapter
import com.example.model.CognitiveBiasCard
import com.example.model.SavedInsight
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.zehnNamaDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "zehn_nama_reader_prefs"
)

data class ReaderPreferencesState(
    val lastReadChapterId: Int = 1,
    val completedChapterIds: Set<Int> = emptySet(),
    val bookmarkedChapterIds: Set<Int> = emptySet(),
    val savedInsightIds: Set<String> = emptySet(),
    val answeredReflections: Map<Int, Int> = emptyMap(),
    val readerTheme: ReaderThemeMode = ReaderThemeMode.KAGHAZ,
    val readerFontSizeSp: Float = 17f,
    val userApiKey: String = ""
)

class PsychologyBookRepository(private val context: Context) {

    private object Keys {
        val LAST_READ_CHAPTER = intPreferencesKey("last_read_chapter_id")
        val COMPLETED_CHAPTERS = stringSetPreferencesKey("completed_chapter_ids")
        val BOOKMARKED_CHAPTERS = stringSetPreferencesKey("bookmarked_chapter_ids")
        val SAVED_INSIGHTS = stringSetPreferencesKey("saved_insight_ids")
        val REFLECTION_ANSWERS = stringPreferencesKey("reflection_answers")
        val READER_THEME = stringPreferencesKey("reader_theme")
        val READER_FONT_SIZE = floatPreferencesKey("reader_font_size_sp")
        val USER_API_KEY = stringPreferencesKey("user_gemini_api_key")
    }

    val chapters: List<Chapter> =
        PsychologyBookPartOne.chapters + PsychologyBookPartTwo.chapters + PsychologyBookPartThree.chapters

    val cognitiveBiases: List<CognitiveBiasCard> = PsychologyBookPartTwo.cognitiveBiases

    fun getChapterById(id: Int): Chapter? = chapters.find { it.id == id }

    fun getAllInsightsMap(): Map<String, SavedInsight> {
        val map = linkedMapOf<String, SavedInsight>()
        chapters.forEach { chapter ->
            chapter.keyTakeaways.forEachIndexed { index, takeaway ->
                val insightId = "${chapter.id}_$index"
                map[insightId] = SavedInsight(
                    id = insightId,
                    chapterId = chapter.id,
                    chapterNumber = chapter.romanNumber,
                    chapterTitle = chapter.title,
                    text = takeaway
                )
            }
        }
        return map
    }

    val readerPreferencesFlow: Flow<ReaderPreferencesState> =
        context.zehnNamaDataStore.data.map { prefs ->
            val lastRead = prefs[Keys.LAST_READ_CHAPTER] ?: 1
            val completed = prefs[Keys.COMPLETED_CHAPTERS]
                ?.mapNotNull { it.toIntOrNull() }
                ?.toSet() ?: emptySet()
            val bookmarked = prefs[Keys.BOOKMARKED_CHAPTERS]
                ?.mapNotNull { it.toIntOrNull() }
                ?.toSet() ?: emptySet()
            val savedInsights = prefs[Keys.SAVED_INSIGHTS] ?: emptySet()
            val reflectionsRaw = prefs[Keys.REFLECTION_ANSWERS].orEmpty()
            val reflectionsMap = reflectionsRaw
                .split(";")
                .mapNotNull { entry ->
                    val parts = entry.split(":")
                    if (parts.size == 2) {
                        val k = parts[0].toIntOrNull()
                        val v = parts[1].toIntOrNull()
                        if (k != null && v != null) k to v else null
                    } else null
                }
                .toMap()
            val themeName = prefs[Keys.READER_THEME] ?: ReaderThemeMode.KAGHAZ.name
            val theme = ReaderThemeMode.entries.find { it.name == themeName }
                ?: ReaderThemeMode.KAGHAZ
            val fontSize = (prefs[Keys.READER_FONT_SIZE] ?: 17f).coerceIn(15f, 23f)
            val apiKey = prefs[Keys.USER_API_KEY].orEmpty()

            ReaderPreferencesState(
                lastReadChapterId = lastRead,
                completedChapterIds = completed,
                bookmarkedChapterIds = bookmarked,
                savedInsightIds = savedInsights,
                answeredReflections = reflectionsMap,
                readerTheme = theme,
                readerFontSizeSp = fontSize,
                userApiKey = apiKey
            )
        }

    suspend fun setLastReadChapter(chapterId: Int) {
        context.zehnNamaDataStore.edit { prefs ->
            prefs[Keys.LAST_READ_CHAPTER] = chapterId
        }
    }

    suspend fun toggleChapterCompleted(chapterId: Int) {
        context.zehnNamaDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet()
            val key = chapterId.toString()
            prefs[Keys.COMPLETED_CHAPTERS] =
                if (key in current) current - key else current + key
        }
    }

    suspend fun toggleChapterBookmark(chapterId: Int) {
        context.zehnNamaDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_CHAPTERS] ?: emptySet()
            val key = chapterId.toString()
            prefs[Keys.BOOKMARKED_CHAPTERS] =
                if (key in current) current - key else current + key
        }
    }

    suspend fun toggleSaveInsight(insightId: String) {
        context.zehnNamaDataStore.edit { prefs ->
            val current = prefs[Keys.SAVED_INSIGHTS] ?: emptySet()
            prefs[Keys.SAVED_INSIGHTS] =
                if (insightId in current) current - insightId else current + insightId
        }
    }

    suspend fun saveReflectionAnswer(chapterId: Int, optionIndex: Int) {
        context.zehnNamaDataStore.edit { prefs ->
            val existing = prefs[Keys.REFLECTION_ANSWERS].orEmpty()
                .split(";")
                .mapNotNull { entry ->
                    val parts = entry.split(":")
                    if (parts.size == 2) {
                        val k = parts[0].toIntOrNull()
                        val v = parts[1].toIntOrNull()
                        if (k != null && v != null) k to v else null
                    } else null
                }
                .toMap()
                .toMutableMap()
            existing[chapterId] = optionIndex
            prefs[Keys.REFLECTION_ANSWERS] = existing.entries.joinToString(";") {
                "${it.key}:${it.value}"
            }
        }
    }

    suspend fun setReaderTheme(themeMode: ReaderThemeMode) {
        context.zehnNamaDataStore.edit { prefs ->
            prefs[Keys.READER_THEME] = themeMode.name
        }
    }

    suspend fun setReaderFontSize(fontSizeSp: Float) {
        context.zehnNamaDataStore.edit { prefs ->
            prefs[Keys.READER_FONT_SIZE] = fontSizeSp.coerceIn(15f, 23f)
        }
    }

    suspend fun saveUserApiKey(apiKey: String) {
        context.zehnNamaDataStore.edit { prefs ->
            prefs[Keys.USER_API_KEY] = apiKey.trim()
        }
    }

    suspend fun clearUserApiKey() {
        context.zehnNamaDataStore.edit { prefs ->
            prefs.remove(Keys.USER_API_KEY)
        }
    }
}
