package com.example.keyworddemo

//class DeepSeekClient {
//}
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object DeepSeekClient {
    private const val BASE_URL = "https://api.deepseek.com/v1/" // 确认真实 API 地址

    fun create(apiKey: String): DeepSeekApi {
        val client = OkHttpClient.Builder()
            .addInterceptor(Interceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", "Bearer $apiKey")
                    .build()
                chain.proceed(request)
            })
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(DeepSeekApi::class.java)
    }
}