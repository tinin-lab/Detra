package tw.yzu.dementiacare.ui.onboarding

import androidx.compose.runtime.*

@Composable
fun OnboardingFlow(onDone: ()->Unit) {
  var step by remember { mutableStateOf(0) }
  when(step) {
    0 -> ProfileStep { step++ }
    1 -> MedsStep { step++ }
    2 -> GeoStep { onDone() }
  }
}