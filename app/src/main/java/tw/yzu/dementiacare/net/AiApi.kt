package tw.yzu.dementiacare.net

import retrofit2.http.Body
import retrofit2.http.POST

interface AiApi {
  @POST("/v1/chat")
  suspend fun chat(@Body req: ChatRequest): ChatResponse
}

data class ChatRequest(val messages: List<Msg>, val style: String = "calm-zh")
data class Msg(val role: String, val content: String)
data class ChatResponse(val reply: String)