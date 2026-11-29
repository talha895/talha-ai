package com.example.data

import android.util.Log
import com.example.model.Chapter
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class QaMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val relatedChapterId: Int? = null,
    val isError: Boolean = false
)

sealed interface KeyTestResult {
    data class Success(val modelUsed: String) : KeyTestResult
    data class Error(val message: String) : KeyTestResult
}

sealed interface QaResponseResult {
    data class Success(val replyText: String, val modelUsed: String) : QaResponseResult
    data class Error(val message: String) : QaResponseResult
}

class GeminiQaService {

    companion object {
        private const val TAG = "GeminiQaService"
        private const val AI_STUDIO_BASE_URL = "https://generativelanguage.googleapis.com/v1beta"
        private const val VERTEX_EXPRESS_BASE_URL =
            "https://aiplatform.googleapis.com/v1/publishers/google/models"
        private val PREFERRED_MODELS = listOf(
            "gemini-2.5-flash",
            "gemini-2.0-flash",
            "gemini-2.5-flash-lite"
        )
    }

    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private val jsonMediaType = "application/json; charset=utf-8".toMediaType()

    private fun isVertexExpressKey(apiKey: String): Boolean =
        apiKey.trim().startsWith("AQ.")

    suspend fun testApiKey(apiKey: String): KeyTestResult {
        val cleanKey = apiKey.trim()
        if (cleanKey.isEmpty()) {
            return KeyTestResult.Error("Barah-e-karam pehle apni API key darj karein.")
        }

        return try {
            withTimeout(30_000L) {
                withContext(Dispatchers.IO) {
                    if (isVertexExpressKey(cleanKey)) {
                        testVertexExpressKey(cleanKey)
                    } else {
                        val discoveredModel = discoverAiStudioModel(cleanKey)
                        if (discoveredModel != null) {
                            KeyTestResult.Success(discoveredModel)
                        } else {
                            KeyTestResult.Error(
                                "API key verify nahi ho saki. Check karein ke key sahi hai aur internet chal raha hai."
                            )
                        }
                    }
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "API key verification failed", e)
            KeyTestResult.Error(e.localizedMessage ?: "API key test karne mein masla aaya.")
        }
    }

    private fun testVertexExpressKey(apiKey: String): KeyTestResult {
        val testPayload = JSONObject().apply {
            put(
                "contents",
                JSONArray().put(
                    JSONObject().apply {
                        put("role", "user")
                        put("parts", JSONArray().put(JSONObject().put("text", "Salam")))
                    }
                )
            )
            put(
                "generationConfig",
                JSONObject().put("maxOutputTokens", 8)
            )
        }.toString()

        var lastError = "Vertex Express key verify nahi ho saki."
        for (model in PREFERRED_MODELS) {
            val request = Request.Builder()
                .url("$VERTEX_EXPRESS_BASE_URL/$model:generateContent")
                .addHeader("x-goog-api-key", apiKey)
                .post(testPayload.toRequestBody(jsonMediaType))
                .build()

            client.newCall(request).execute().use { response ->
                val body = response.body?.string().orEmpty()
                if (response.isSuccessful) {
                    return KeyTestResult.Success("$model (Vertex Express)")
                }
                lastError = parseGoogleApiError(response.code, body)
                if (response.code == 401 || response.code == 403) {
                    return KeyTestResult.Error(lastError)
                }
            }
        }
        return KeyTestResult.Error(lastError)
    }

    suspend fun askPsychologyMentor(
        apiKey: String,
        history: List<QaMessage>,
        userQuestion: String,
        chapters: List<Chapter>,
        focusedChapter: Chapter? = null
    ): QaResponseResult {
        val cleanKey = apiKey.trim()
        if (cleanKey.isEmpty()) {
            return QaResponseResult.Error("Pehle apni Gemini ya Vertex API key daal kar mehfooz karein.")
        }

        return try {
            withTimeout(60_000L) {
                withContext(Dispatchers.IO) {
                    val systemPrompt = buildSystemInstruction(chapters, focusedChapter)
                    val contentsArray = JSONArray()
                    history.filter { !it.isError }.takeLast(8).forEach { msg ->
                        val role = if (msg.isUser) "user" else "model"
                        contentsArray.put(
                            JSONObject().apply {
                                put("role", role)
                                put(
                                    "parts",
                                    JSONArray().put(JSONObject().put("text", msg.text))
                                )
                            }
                        )
                    }
                    contentsArray.put(
                        JSONObject().apply {
                            put("role", "user")
                            put(
                                "parts",
                                JSONArray().put(JSONObject().put("text", userQuestion))
                            )
                        }
                    )

                    val payload = JSONObject().apply {
                        put(
                            "systemInstruction",
                            JSONObject().put(
                                "parts",
                                JSONArray().put(JSONObject().put("text", systemPrompt))
                            )
                        )
                        put("contents", contentsArray)
                        put(
                            "generationConfig",
                            JSONObject().apply {
                                put("temperature", 0.7)
                                put("maxOutputTokens", 1024)
                            }
                        )
                    }.toString()

                    if (isVertexExpressKey(cleanKey)) {
                        executeVertexExpressRequest(cleanKey, payload)
                    } else {
                        executeAiStudioRequest(cleanKey, payload)
                    }
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Gemini Q&A request failed", e)
            QaResponseResult.Error(
                "Rabta karne mein masla aaya: ${e.localizedMessage ?: "Internet ya API key check karein."}"
            )
        }
    }

    private fun executeVertexExpressRequest(apiKey: String, payload: String): QaResponseResult {
        var lastError = "Vertex Express se jawab nahi mil saka."
        for (model in PREFERRED_MODELS) {
            val request = Request.Builder()
                .url("$VERTEX_EXPRESS_BASE_URL/$model:generateContent")
                .addHeader("x-goog-api-key", apiKey)
                .post(payload.toRequestBody(jsonMediaType))
                .build()

            client.newCall(request).execute().use { response ->
                val bodyString = response.body?.string().orEmpty()
                if (response.isSuccessful) {
                    val text = extractReplyText(bodyString)
                    return if (text.isEmpty()) {
                        QaResponseResult.Error("Model ki taraf se khali jawab aaya. Dobara koshish karein.")
                    } else {
                        QaResponseResult.Success(text, model)
                    }
                }
                lastError = parseGoogleApiError(response.code, bodyString)
                if (response.code == 401 || response.code == 403 || response.code == 429) {
                    return QaResponseResult.Error(lastError)
                }
            }
        }
        return QaResponseResult.Error(lastError)
    }

    private fun executeAiStudioRequest(apiKey: String, payload: String): QaResponseResult {
        val modelName = discoverAiStudioModel(apiKey) ?: "gemini-2.5-flash"
        val url = "$AI_STUDIO_BASE_URL/models/$modelName:generateContent?key=$apiKey"
        val request = Request.Builder()
            .url(url)
            .post(payload.toRequestBody(jsonMediaType))
            .build()

        client.newCall(request).execute().use { response ->
            val bodyString = response.body?.string().orEmpty()
            if (!response.isSuccessful) {
                return QaResponseResult.Error(parseGoogleApiError(response.code, bodyString))
            }
            val text = extractReplyText(bodyString)
            return if (text.isEmpty()) {
                QaResponseResult.Error("Model ki taraf se khali jawab aaya. Dobara koshish karein.")
            } else {
                QaResponseResult.Success(text, modelName)
            }
        }
    }

    private fun extractReplyText(bodyString: String): String {
        val json = JSONObject(bodyString)
        val candidates = json.optJSONArray("candidates")
        val firstCandidate = candidates?.optJSONObject(0)
        val content = firstCandidate?.optJSONObject("content")
        val parts = content?.optJSONArray("parts")
        val reply = StringBuilder()
        if (parts != null) {
            for (i in 0 until parts.length()) {
                reply.append(parts.optJSONObject(i)?.optString("text").orEmpty())
            }
        }
        return reply.toString().trim()
    }

    private fun discoverAiStudioModel(apiKey: String): String? {
        val url = "$AI_STUDIO_BASE_URL/models?key=$apiKey"
        val request = Request.Builder().url(url).get().build()
        client.newCall(request).execute().use { response ->
            val bodyString = response.body?.string().orEmpty()
            if (!response.isSuccessful) {
                throw IllegalStateException(parseGoogleApiError(response.code, bodyString))
            }
            val root = JSONObject(bodyString)
            val models = root.optJSONArray("models") ?: return null
            val supportedNames = mutableListOf<String>()
            for (i in 0 until models.length()) {
                val obj = models.optJSONObject(i) ?: continue
                val fullName = obj.optString("name")
                val methods = obj.optJSONArray("supportedGenerationMethods")
                val supportsGenerate = (0 until (methods?.length() ?: 0)).any { idx ->
                    methods?.optString(idx) == "generateContent"
                }
                if (supportsGenerate && fullName.startsWith("models/gemini")) {
                    supportedNames.add(fullName.removePrefix("models/"))
                }
            }
            for (preferred in PREFERRED_MODELS) {
                if (supportedNames.any { it == preferred }) return preferred
            }
            return supportedNames.firstOrNull { it.contains("flash") }
                ?: supportedNames.firstOrNull()
        }
    }

    private fun parseGoogleApiError(statusCode: Int, bodyString: String): String {
        val apiMessage = try {
            JSONObject(bodyString).optJSONObject("error")?.optString("message").orEmpty()
        } catch (_: Exception) {
            ""
        }
        return when (statusCode) {
            400, 401, 403 -> if (apiMessage.isNotBlank()) {
                "API Key masla ($statusCode): $apiMessage"
            } else {
                "Aapki API key ghalat hai ya iski ijazat nahi hai (Code $statusCode)."
            }
            429 -> "API limit poori ho gayi hai (429). Thodi der baad dobara koshish karein."
            else -> if (apiMessage.isNotBlank()) {
                "Server error ($statusCode): $apiMessage"
            } else {
                "Request fail ho gayi (HTTP $statusCode)."
            }
        }
    }

    private fun buildSystemInstruction(
        chapters: List<Chapter>,
        focusedChapter: Chapter?
    ): String {
        val toc = chapters.joinToString("\n") {
            "- ${it.romanNumber}: ${it.title} (${it.englishTitle}) — ${it.subtitle}"
        }
        val chapterFocusNote = if (focusedChapter != null) {
            "\nUser abhi is baab ko padh raha hai: ${focusedChapter.romanNumber} - ${focusedChapter.title}. Agar sawal is se juda ho toh iski mashq aur nukat ka zaroor zikr karein."
        } else ""

        return """
Tum 'Zehn Nama' kitab ke nafsiyati rahnuma (Psychology Mentor) ho.
Hamesha saaf, narm, samajhdar aur aasan ROMAN URDU mein jawab do.
Tumhara kaam user ke sawal ko insani nafsiyat ki roshni mein samjhana aur unhein saaf batana hai ke "Aage Kya Karna Hai".

Apne har jawab ko is tartib mein do (taake padhne wale ko foran agla rasta mil jaye):
1. Asal Baat (Nafsiyati Samajh): Masle ya sawal ke peeche dimagh aur jazbaat kaise kaam kar rahe hain (2-3 mukhtasir satrein).
2. Aage Kya Karna Hai (Agle Qadam): 3 saaf, amli aur aaj se shuru karne wale qadam (numbered 1, 2, 3).
3. Kitab Ka Hawala: 'Zehn Nama' ke mutalliqa Baab ka naam aur number (jaise Baab 06: Khauf, Stress Aur Overthinking).

Agar user kisi sakht zehni takleef ya self-harm ki baat kare toh hamesha pyar se kisi mustanad psychologist ya helpline se rabte ka mashwara do.
Kitab ke 12 abwab yeh hain:
$toc
$chapterFocusNote
        """.trimIndent()
    }
}
