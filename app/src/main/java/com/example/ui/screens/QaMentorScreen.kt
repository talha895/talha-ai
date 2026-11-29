package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.QaMessage
import com.example.ui.viewmodel.BookUiState

private val starterQuestions = listOf(
    "Mujhe bahut zyada overthinking hoti hai, aage kya karun?",
    "Main kaam kal par taalta hoon, is aadat ko kaise todun?",
    "Rishton mein apni boundaries kaise banayein?",
    "Nakaami ke baad khud-etimadi wapas kaise laayein?",
    "Ghusse aur purani narazgi ko dil se kaise nikalun?"
)

@Composable
fun QaMentorScreen(
    uiState: BookUiState,
    onSaveApiKey: (String) -> Unit,
    onTestAndSaveApiKey: (String) -> Unit,
    onClearApiKey: () -> Unit,
    onSendQuestion: (String) -> Unit,
    onClearChat: () -> Unit,
    onClearFocusedChapter: () -> Unit,
    onOpenChapter: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var apiKeyDraft by rememberSaveable(uiState.userApiKey) {
        mutableStateOf(uiState.userApiKey)
    }
    var showKeyText by remember { mutableStateOf(false) }
    var isKeyPanelExpanded by rememberSaveable {
        mutableStateOf(uiState.userApiKey.isBlank())
    }
    var questionInput by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()

    val hasSavedKey = uiState.userApiKey.isNotBlank()
    val focusedChapter = uiState.qaFocusedChapterId?.let { id ->
        uiState.allChapters.find { it.id == id }
    }

    LaunchedEffect(uiState.qaMessages.size, uiState.isQaLoading) {
        if (uiState.qaMessages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.qaMessages.lastIndex)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 840.dp)
                .fillMaxSize()
        ) {
            // Header + API Key Configuration Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ZEHN NAMA RAHNUMA",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "Sawal-Jawab",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }

                    if (uiState.qaMessages.isNotEmpty()) {
                        TextButton(
                            onClick = onClearChat,
                            modifier = Modifier.testTag("clear_qa_chat_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Nayi Baat")
                        }
                    }
                }

                ApiKeySetupCard(
                    hasSavedKey = hasSavedKey,
                    isExpanded = isKeyPanelExpanded,
                    onToggleExpand = { isKeyPanelExpanded = !isKeyPanelExpanded },
                    apiKeyDraft = apiKeyDraft,
                    onApiKeyDraftChange = { apiKeyDraft = it },
                    showKeyText = showKeyText,
                    onToggleShowKey = { showKeyText = !showKeyText },
                    isTesting = uiState.isTestingKey,
                    statusMessage = uiState.qaKeyStatusMessage,
                    statusSuccess = uiState.qaKeyStatusSuccess,
                    onSaveClick = {
                        onSaveApiKey(apiKeyDraft)
                        if (apiKeyDraft.isNotBlank()) isKeyPanelExpanded = false
                    },
                    onTestAndSaveClick = { onTestAndSaveApiKey(apiKeyDraft) },
                    onClearClick = {
                        apiKeyDraft = ""
                        onClearApiKey()
                        isKeyPanelExpanded = true
                    }
                )

                if (focusedChapter != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Hawala: ${focusedChapter.romanNumber} — ${focusedChapter.title}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "Hatayein",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier
                                    .clickable(onClick = onClearFocusedChapter)
                                    .padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            // Messages Area
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (uiState.qaMessages.isEmpty()) {
                    item {
                        EmptyQaWelcomeCard(
                            hasSavedKey = hasSavedKey,
                            onSelectStarter = { prompt ->
                                if (hasSavedKey) {
                                    onSendQuestion(prompt)
                                } else {
                                    questionInput = prompt
                                    isKeyPanelExpanded = true
                                }
                            }
                        )
                    }
                } else {
                    items(uiState.qaMessages, key = { it.id }) { message ->
                        QaMessageBubble(
                            message = message,
                            onOpenChapter = onOpenChapter
                        )
                    }
                }

                if (uiState.isQaLoading) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.border(
                                1.dp,
                                MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                                RoundedCornerShape(16.dp)
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp
                                )
                                Text(
                                    text = "Aapke sawal par ghour ho raha hai...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Input Bar
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 3.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = questionInput,
                        onValueChange = { questionInput = it },
                        placeholder = {
                            Text(
                                text = if (hasSavedKey) {
                                    "Apna sawal likhein (maslan: ab aage kya karun?)..."
                                } else {
                                    "Pehle upar apni Gemini API key darj karein..."
                                },
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        maxLines = 3,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.background,
                            unfocusedContainerColor = MaterialTheme.colorScheme.background
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("qa_question_input")
                    )

                    Button(
                        onClick = {
                            val q = questionInput.trim()
                            if (q.isNotEmpty()) {
                                if (!hasSavedKey) {
                                    isKeyPanelExpanded = true
                                }
                                onSendQuestion(q)
                                questionInput = ""
                            }
                        },
                        enabled = questionInput.isNotBlank() && !uiState.isQaLoading,
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(14.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("qa_send_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Sawal bhejein"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ApiKeySetupCard(
    hasSavedKey: Boolean,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    apiKeyDraft: String,
    onApiKeyDraftChange: (String) -> Unit,
    showKeyText: Boolean,
    onToggleShowKey: () -> Unit,
    isTesting: Boolean,
    statusMessage: String?,
    statusSuccess: Boolean,
    onSaveClick: () -> Unit,
    onTestAndSaveClick: () -> Unit,
    onClearClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                if (hasSavedKey) {
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                } else {
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f)
                },
                RoundedCornerShape(18.dp)
            )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand)
                    .minimumInteractiveComponentSize()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = if (hasSavedKey) Icons.Filled.CheckCircle else Icons.Filled.Key,
                        contentDescription = null,
                        tint = if (hasSavedKey) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.secondary
                        }
                    )
                    Column {
                        Text(
                            text = if (hasSavedKey) "Gemini API Key Mehfooz Hai" else "Apni Gemini API Key Daalein",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (hasSavedKey) {
                                "Badalne ya test karne ke liye tap karein"
                            } else {
                                "Apni key daal kar sawal-jawab aur agla rasta paayein"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Icon(
                    imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (isExpanded) "Band karein" else "Kholein"
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Apni Gemini (AIza...) ya Vertex Express (AQ....) API key neeche paste karein. Yeh key sirf aapke phone mein mehfooz rehti hai.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    OutlinedTextField(
                        value = apiKeyDraft,
                        onValueChange = onApiKeyDraftChange,
                        label = { Text("API Key (AIza... ya AQ....)") },
                        singleLine = true,
                        visualTransformation = if (showKeyText) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                        trailingIcon = {
                            IconButton(onClick = onToggleShowKey) {
                                Icon(
                                    imageVector = if (showKeyText) {
                                        Icons.Filled.VisibilityOff
                                    } else {
                                        Icons.Filled.Visibility
                                    },
                                    contentDescription = if (showKeyText) "Chhupayein" else "Dikhayein"
                                )
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("api_key_input")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onSaveClick,
                            enabled = apiKeyDraft.isNotBlank() && !isTesting,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("save_api_key_button")
                        ) {
                            Text("Mehfooz Karein")
                        }

                        OutlinedButton(
                            onClick = onTestAndSaveClick,
                            enabled = apiKeyDraft.isNotBlank() && !isTesting,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("test_api_key_button")
                        ) {
                            if (isTesting) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text("Test & Save")
                            }
                        }

                        if (hasSavedKey) {
                            IconButton(
                                onClick = onClearClick,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("clear_api_key_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.DeleteOutline,
                                    contentDescription = "Key hataein",
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }

                    if (!statusMessage.isNullOrBlank()) {
                        Surface(
                            color = if (statusSuccess) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer
                            },
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = statusMessage,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (statusSuccess) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSecondaryContainer
                                },
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyQaWelcomeCard(
    hasSavedKey: Boolean,
    onSelectStarter: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                    RoundedCornerShape(20.dp)
                )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Psychology,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Aapka Nafsiyati Rahnuma",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Text(
                    text = if (hasSavedKey) {
                        "Aapki API key tayyar hai! Ab apni zindagi, jazbaat, aadat ya rishton se juda koi bhi sawal poochein — main aapko nafsiyati wajah aur saaf 'Aage Kya Karna Hai' ke 3 qadam bataunga."
                    } else {
                        "Upar apni Gemini API key daal kar 'Mehfooz Karein' ya 'Test & Save' dabayein. Uske baad aap kisi bhi sawal par foran Roman Urdu mein mukammal rehnumai le sakte hain."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        Text(
            text = "Shuru karne ke liye kuch sawalat:",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(starterQuestions) { prompt ->
                SuggestionChip(
                    onClick = { onSelectStarter(prompt) },
                    label = {
                        Text(
                            text = prompt,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun QaMessageBubble(
    message: QaMessage,
    onOpenChapter: (Int) -> Unit
) {
    val alignment = if (message.isUser) Alignment.CenterEnd else Alignment.CenterStart
    val containerColor = when {
        message.isError -> MaterialTheme.colorScheme.secondaryContainer
        message.isUser -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.surface
    }
    val textColor = when {
        message.isError -> MaterialTheme.colorScheme.onSecondaryContainer
        message.isUser -> MaterialTheme.colorScheme.onPrimary
        else -> MaterialTheme.colorScheme.onSurface
    }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = alignment
    ) {
        Surface(
            color = containerColor,
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (message.isUser) 18.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 18.dp
            ),
            modifier = Modifier
                .widthIn(max = 600.dp)
                .then(
                    if (!message.isUser) {
                        Modifier.border(
                            1.dp,
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                            RoundedCornerShape(
                                topStart = 18.dp,
                                topEnd = 18.dp,
                                bottomStart = 4.dp,
                                bottomEnd = 18.dp
                            )
                        )
                    } else Modifier
                )
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor
                )

                if (!message.isUser && !message.isError && message.relatedChapterId != null) {
                    val chapterId = message.relatedChapterId
                    Surface(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onOpenChapter(chapterId) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Baab ${chapterId.toString().padStart(2, '0')} Padhein",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
