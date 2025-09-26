package tw.yzu.dementiacare.ui.onboarding

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable fun ProfileStep(onNext: ()->Unit) {
  Column(Modifier.fillMaxSize().padding(16.dp)) {
    Text("建立個人檔案", style = MaterialTheme.typography.headlineSmall)
    Button(onClick = onNext) { Text("下一步") }
  }
}
@Composable fun MedsStep(onNext: ()->Unit) {
  Column(Modifier.fillMaxSize().padding(16.dp)) {
    Text("新增第一筆用藥", style = MaterialTheme.typography.headlineSmall)
    Button(onClick = onNext) { Text("下一步") }
  }
}
@Composable fun GeoStep(onNext: ()->Unit) {
  Column(Modifier.fillMaxSize().padding(16.dp)) {
    Text("設定安全範圍", style = MaterialTheme.typography.headlineSmall)
    Button(onClick = onNext) { Text("完成") }
  }
}