import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

object GeminiPlannerService {

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = "AIzaSyDSOFvimIDmmwdwVBpY5mKt16BSb3qzUz0" // Replace with your actual API key
    )

    suspend fun getEventPlan(prompt: String): String {
        val inputContent = content {
            text(prompt)
        }

        try {
            val response = generativeModel.generateContent(inputContent)
            return response.text ?: "Failed to generate a plan. Please try again."
        } catch (e: Exception) {
            return "Error: ${e.localizedMessage}"
        }
    }
}
