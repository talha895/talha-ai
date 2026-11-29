package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GeminiQaService
import com.example.data.KeyTestResult
import com.example.data.PsychologyBookRepository
import com.example.data.QaMessage
import com.example.data.QaResponseResult
import com.example.data.ReaderPreferencesState
import com.example.model.BookCategory
import com.example.model.Chapter
import com.example.model.CognitiveBiasCard
import com.example.model.SavedInsight
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class BookUiState(
    val allChapters: List<Chapter> = emptyList(),
    val filteredChapters: List<Chapter> = emptyList(),
    val selectedCategory: BookCategory = BookCategory.ALL,
    val searchQuery: String = "",
    val lastReadChapterId: Int = 1,
    val completedChapterIds: Set<Int> = emptySet(),
    val bookmarkedChapterIds: Set<Int> = emptySet(),
    val savedInsightIds: Set<String> = emptySet(),
    val savedInsights: List<SavedInsight> = emptyList(),
    val answeredReflections: Map<Int, Int> = emptyMap(),
    val readerTheme: ReaderThemeMode = ReaderThemeMode.KAGHAZ,
    val readerFontSizeSp: Float = 17f,
    val cognitiveBiases: List<CognitiveBiasCard> = emptyList(),
    val activeBiasIndex: Int = 0,
    val groundingStep: Int = 0,
    val userApiKey: String = "",
    val qaMessages: List<QaMessage> = emptyList(),
    val isQaLoading: Boolean = false,
    val isTestingKey: Boolean = false,
    val qaKeyStatusMessage: String? = null,
    val qaKeyStatusSuccess: Boolean = false,
    val qaFocusedChapterId: Int? = null
) {
    val completionFraction: Float
        get() = if (allChapters.isEmpty()) 0f
        else completedChapterIds.size.toFloat() / allChapters.size.toFloat()
}

private data class LocalUiState(
    val selectedCategory: BookCategory = BookCategory.ALL,
    val searchQuery: String = "",
    val activeBiasIndex: Int = 0,
    val groundingStep: Int = 0,
    val qaMessages: List<QaMessage> = emptyList(),
    val isQaLoading: Boolean = false,
    val isTestingKey: Boolean = false,
    val qaKeyStatusMessage: String? = null,
    val qaKeyStatusSuccess: Boolean = false,
    val qaFocusedChapterId: Int? = null
)

class BookViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PsychologyBookRepository(application.applicationContext)
    private val qaService = GeminiQaService()
    private val allInsightsMap = repository.getAllInsightsMap()
    private val localUiState = MutableStateFlow(LocalUiState())

    val uiState: StateFlow<BookUiState> = combine(
        repository.readerPreferencesFlow,
        localUiState
    ) { prefs: ReaderPreferencesState, local: LocalUiState ->
        val query = local.searchQuery.trim().lowercase()
        val filtered = repository.chapters.filter { chapter ->
            val matchesCategory =
                local.selectedCategory == BookCategory.ALL || chapter.category == local.selectedCategory
            val matchesQuery = query.isEmpty() ||
                chapter.title.lowercase().contains(query) ||
                chapter.englishTitle.lowercase().contains(query) ||
                chapter.subtitle.lowercase().contains(query) ||
                chapter.keyTakeaways.any { it.lowercase().contains(query) } ||
                chapter.sections.any {
                    it.heading.lowercase().contains(query) || it.body.lowercase().contains(query)
                }
            matchesCategory && matchesQuery
        }

        val resolvedSavedInsights = prefs.savedInsightIds.mapNotNull { allInsightsMap[it] }

        BookUiState(
            allChapters = repository.chapters,
            filteredChapters = filtered,
            selectedCategory = local.selectedCategory,
            searchQuery = local.searchQuery,
            lastReadChapterId = prefs.lastReadChapterId,
            completedChapterIds = prefs.completedChapterIds,
            bookmarkedChapterIds = prefs.bookmarkedChapterIds,
            savedInsightIds = prefs.savedInsightIds,
            savedInsights = resolvedSavedInsights,
            answeredReflections = prefs.answeredReflections,
            readerTheme = prefs.readerTheme,
            readerFontSizeSp = prefs.readerFontSizeSp,
            cognitiveBiases = repository.cognitiveBiases,
            activeBiasIndex = local.activeBiasIndex,
            groundingStep = local.groundingStep,
            userApiKey = prefs.userApiKey,
            qaMessages = local.qaMessages,
            isQaLoading = local.isQaLoading,
            isTestingKey = local.isTestingKey,
            qaKeyStatusMessage = local.qaKeyStatusMessage,
            qaKeyStatusSuccess = local.qaKeyStatusSuccess,
            qaFocusedChapterId = local.qaFocusedChapterId
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BookUiState(
            allChapters = repository.chapters,
            filteredChapters = repository.chapters,
            cognitiveBiases = repository.cognitiveBiases
        )
    )

    fun selectCategory(category: BookCategory) {
        localUiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        localUiState.update { it.copy(searchQuery = query) }
    }

    fun markChapterOpened(chapterId: Int) {
        viewModelScope.launch {
            repository.setLastReadChapter(chapterId)
        }
    }

    fun toggleCompletedChapter(chapterId: Int) {
        viewModelScope.launch {
            repository.toggleChapterCompleted(chapterId)
        }
    }

    fun toggleBookmarkChapter(chapterId: Int) {
        viewModelScope.launch {
            repository.toggleChapterBookmark(chapterId)
        }
    }

    fun toggleSaveInsight(insightId: String) {
        viewModelScope.launch {
            repository.toggleSaveInsight(insightId)
        }
    }

    fun answerReflection(chapterId: Int, optionIndex: Int) {
        viewModelScope.launch {
            repository.saveReflectionAnswer(chapterId, optionIndex)
        }
    }

    fun setReaderTheme(themeMode: ReaderThemeMode) {
        viewModelScope.launch {
            repository.setReaderTheme(themeMode)
        }
    }

    fun setReaderFontSize(fontSizeSp: Float) {
        viewModelScope.launch {
            repository.setReaderFontSize(fontSizeSp)
        }
    }

    fun selectBias(index: Int) {
        localUiState.update { it.copy(activeBiasIndex = index) }
    }

    fun advanceGroundingStep() {
        localUiState.update { current ->
            val next = if (current.groundingStep >= 5) 0 else current.groundingStep + 1
            current.copy(groundingStep = next)
        }
    }

    fun resetGrounding() {
        localUiState.update { it.copy(groundingStep = 0) }
    }

    fun saveApiKey(apiKey: String) {
        val trimmed = apiKey.trim()
        viewModelScope.launch {
            repository.saveUserApiKey(trimmed)
            localUiState.update {
                it.copy(
                    qaKeyStatusMessage = if (trimmed.isNotEmpty()) {
                        "API key phone par mehfooz ho gayi hai. Ab aap sawal pooch sakte hain."
                    } else {
                        "API key khali hai."
                    },
                    qaKeyStatusSuccess = trimmed.isNotEmpty()
                )
            }
        }
    }

    fun clearApiKey() {
        viewModelScope.launch {
            repository.clearUserApiKey()
            localUiState.update {
                it.copy(
                    qaKeyStatusMessage = "API key hata di gayi hai.",
                    qaKeyStatusSuccess = false
                )
            }
        }
    }

    fun testAndSaveApiKey(apiKey: String) {
        val trimmed = apiKey.trim()
        if (trimmed.isEmpty()) {
            localUiState.update {
                it.copy(
                    qaKeyStatusMessage = "Barah-e-karam pehle apni Gemini API key darj karein.",
                    qaKeyStatusSuccess = false
                )
            }
            return
        }
        viewModelScope.launch {
            localUiState.update {
                it.copy(isTestingKey = true, qaKeyStatusMessage = "API key check ki ja rahi hai...")
            }
            when (val result = qaService.testApiKey(trimmed)) {
                is KeyTestResult.Success -> {
                    repository.saveUserApiKey(trimmed)
                    localUiState.update {
                        it.copy(
                            isTestingKey = false,
                            qaKeyStatusSuccess = true,
                            qaKeyStatusMessage = "Mukammal! Key sahi kaam kar rahi hai (Model: ${result.modelUsed})."
                        )
                    }
                }
                is KeyTestResult.Error -> {
                    localUiState.update {
                        it.copy(
                            isTestingKey = false,
                            qaKeyStatusSuccess = false,
                            qaKeyStatusMessage = result.message
                        )
                    }
                }
            }
        }
    }

    fun setQaFocusedChapter(chapterId: Int?) {
        localUiState.update { it.copy(qaFocusedChapterId = chapterId) }
    }

    fun clearQaChat() {
        localUiState.update { it.copy(qaMessages = emptyList()) }
    }

    fun sendQaQuestion(question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty() || localUiState.value.isQaLoading) return

        val currentKey = uiState.value.userApiKey.trim()
        val userMsg = QaMessage(
            id = UUID.randomUUID().toString(),
            isUser = true,
            text = trimmed
        )
        val historyBeforeSend = localUiState.value.qaMessages
        val focusedChapter = localUiState.value.qaFocusedChapterId?.let { getChapterById(it) }

        localUiState.update {
            it.copy(
                qaMessages = it.qaMessages + userMsg,
                isQaLoading = true
            )
        }

        viewModelScope.launch {
            when (
                val res = qaService.askPsychologyMentor(
                    apiKey = currentKey,
                    history = historyBeforeSend,
                    userQuestion = trimmed,
                    chapters = repository.chapters,
                    focusedChapter = focusedChapter
                )
            ) {
                is QaResponseResult.Success -> {
                    val matchedChapterId = detectRelatedChapterId(res.replyText)
                    val aiMsg = QaMessage(
                        id = UUID.randomUUID().toString(),
                        isUser = false,
                        text = res.replyText,
                        relatedChapterId = matchedChapterId
                    )
                    localUiState.update {
                        it.copy(
                            qaMessages = it.qaMessages + aiMsg,
                            isQaLoading = false
                        )
                    }
                }
                is QaResponseResult.Error -> {
                    val errMsg = QaMessage(
                        id = UUID.randomUUID().toString(),
                        isUser = false,
                        text = res.message,
                        isError = true
                    )
                    localUiState.update {
                        it.copy(
                            qaMessages = it.qaMessages + errMsg,
                            isQaLoading = false
                        )
                    }
                }
            }
        }
    }

    private fun detectRelatedChapterId(replyText: String): Int? {
        val regex = Regex("Baab\\s*0?(\\d{1,2})", RegexOption.IGNORE_CASE)
        val match = regex.find(replyText) ?: return null
        val id = match.groupValues.getOrNull(1)?.toIntOrNull() ?: return null
        return if (id in 1..repository.chapters.size) id else null
    }

    fun getChapterById(id: Int): Chapter? = repository.getChapterById(id)
}
