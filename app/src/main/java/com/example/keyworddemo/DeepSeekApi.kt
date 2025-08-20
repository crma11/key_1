package com.example.keyworddemo

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

data class DeepSeekRequest(
    val model: String = "deepseek-chat",
    val messages: List<Map<String, String>>,
    val temperature: Double = 0.3
)

data class DeepSeekResponse(
    val choices: List<Choice>
) {
    data class Choice(
        val message: Message
    )
    data class Message(
        val role: String,
        val content: String
    )
}

interface DeepSeekApi {
    @Headers("Content-Type: application/json")
    @POST("chat/completions")
    fun extractKeywords(
        @Body request: DeepSeekRequest
    ): Call<DeepSeekResponse>
}