package com.example.keyworddemo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var api: DeepSeekApi
    private val apiKey = "sk-03c212c4471546198d75810b91ae6693"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        api = DeepSeekClient.create(apiKey)

        val inputText = findViewById<EditText>(R.id.inputText)
        val extractButton = findViewById<Button>(R.id.extractButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        extractButton.setOnClickListener {
            val text = inputText.text.toString()
            if (text.isNotBlank()) {
                extractKeywords(text, resultText)
            } else {
                resultText.text = "请输入文本"
            }
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/
    }
}
    private fun extractKeywords(text: String, resultView: TextView) {
        val request = DeepSeekRequest(
            messages = listOf(
                mapOf("role" to "system", "content" to "你是一个地点词提取器,我输入给你的文本可能是普通话文本也可能是方言，你需要理解这句话。最后只输出出发地和目的地，并且出发地和目的地前面都加上注释，表明哪个是出发地，哪个是目的地，用逗号分隔。同时如果我输入给你的是方言，返回的地名我希望是普通话对应的目的地。"),
                mapOf("role" to "user", "content" to text)
            )
        )

        api.extractKeywords(request).enqueue(object : Callback<DeepSeekResponse> {
            override fun onResponse(
                call: Call<DeepSeekResponse>,
                response: Response<DeepSeekResponse>
            ) {
                if (response.isSuccessful) {
                    val keywords = response.body()?.choices?.firstOrNull()?.message?.content
                    resultView.text = keywords ?: "没有提取到关键词"
                } else {
                    resultView.text = "请求失败: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<DeepSeekResponse>, t: Throwable) {
                resultView.text = "错误: ${t.message}"
            }
        })
    }
}