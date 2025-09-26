package tw.yzu.dementiacare.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LocationScreen() {
  Column(Modifier.fillMaxSize().padding(16.dp)) {
    Text("位置協助", style = MaterialTheme.typography.headlineSmall)
    Text("前景服務與地理圍欄（示意）")
  }
}