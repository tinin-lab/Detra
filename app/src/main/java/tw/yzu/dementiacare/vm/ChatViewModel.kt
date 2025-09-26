package tw.yzu.dementiacare.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import tw.yzu.dementiacare.net.*

class ChatViewModel: ViewModel() {
  private val _messages = MutableStateFlow(listOf<String>())
  val messages = _messages.asStateFlow()

  private val api = NetModule.aiApi("https://your-llm.example", "YOUR_API_KEY")

  fun send(text: String) = viewModelScope.launch {
    append("我：$text")
    val req = ChatRequest(messages = listOf(Msg("system", systemPrompt()), Msg("user", text)), style = "calm-zh")
    val reply = runCatching { api.chat(req).reply }.getOrElse { fallback() }
    append("AI：$reply")
  }
  private fun systemPrompt() = "你是失智照護對話助手，以溫和、簡短、正向方式回應，避免醫療診斷，必要時建議求助家人或醫療專業。"
  private fun fallback() = "抱歉，目前無法連線。先深呼吸，我們一起慢慢來。"
  private fun append(t: String) { _messages.value = _messages.value + t }
}