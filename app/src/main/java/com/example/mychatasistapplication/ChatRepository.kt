package com.example.mychatasistapplication

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

class ChatRepository(apiKey: String) {

    private val generativeModel = GenerativeModel(
        modelName = "gemini-3.5-flash",
        apiKey = "AQ.Ab8RN6LAEG6ET0ftk99GcCpkepnRGV2R-gHU32svD7_l1eEclg",
        systemInstruction = content {
            text("You are a helpful, concise Android assistant.")
        }
    )

    // Maintains multi-turn conversation state
    private val chat = generativeModel.startChat()

    suspend fun sendMessage(userPrompt: String): Result<String> {
        return try {
            val response = chat.sendMessage(userPrompt)
            val reply = response.text ?: "No response generated."
            Result.success(reply)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
