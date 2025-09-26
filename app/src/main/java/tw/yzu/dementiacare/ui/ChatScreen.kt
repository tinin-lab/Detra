package tw.yzu.dementiacare.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import tw.yzu.dementiacare.vm.ChatViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ChatScreen(vm: ChatViewModel = viewModel()) {
  val messages by vm.messages.collectAsState()
  Column(Modifier.fillMaxSize().padding(16.dp)) {
    Text("AI 對話輔助", style = MaterialTheme.typography.headlineSmall)
    Spacer(Modifier.height(8.dp))
    LazyColumn(Modifier.weight(1f)) {
      items(messages.size) { i -> Text(messages[i]) }
    }
    var input by remember { mutableStateOf("") }
    OutlinedTextField(value = input, onValueChange = { input = it }, modifier = Modifier.fillMaxWidth())
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
      Button(onClick = { vm.send(input); input = "" }) { Text("送出") }
    }
  }
}