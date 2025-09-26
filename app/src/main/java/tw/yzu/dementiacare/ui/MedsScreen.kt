package tw.yzu.dementiacare.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MedsScreen() {
  Column(Modifier.fillMaxSize().padding(16.dp)) {
    Text("用藥提醒", style = MaterialTheme.typography.headlineSmall)
    Text("新增藥品與時間後會收到通知（示意版已啟用 WorkManager）")
  }
}