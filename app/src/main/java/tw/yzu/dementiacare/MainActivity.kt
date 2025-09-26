package tw.yzu.dementiacare

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.compose.*
import tw.yzu.dementiacare.ui.ChatScreen
import tw.yzu.dementiacare.ui.MedsScreen
import tw.yzu.dementiacare.ui.LocationScreen
import tw.yzu.dementiacare.ui.onboarding.OnboardingFlow

class MainActivity : ComponentActivity() {
  private val notifPerm = registerForActivityResult(
    ActivityResultContracts.RequestPermission()
  ) { }

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    notifPerm.launch(Manifest.permission.POST_NOTIFICATIONS)
    setContent {
      MaterialTheme {
        var firstRun by remember { mutableStateOf(false) } // 可改 DataStore 記錄
        if (firstRun) {
          OnboardingFlow { firstRun = false }
        } else {
          val nav = rememberNavController()
          Scaffold(bottomBar = {
            NavigationBar {
              val current = nav.currentBackStackEntryFlow
                .collectAsState(initial = nav.currentBackStackEntry).value?.destination?.route
              NavigationBarItem(selected = current=="chat",
                onClick = { nav.navigate("chat") { launchSingleTop=true; restoreState=true }},
                icon = { Icon(Icons.Default.Home, contentDescription = "chat") },
                label = { Text("對話") })
              NavigationBarItem(selected = current=="meds",
                onClick = { nav.navigate("meds") { launchSingleTop=true; restoreState=true }},
                icon = { Icon(Icons.Default.Favorite, contentDescription = "meds") },
                label = { Text("用藥") })
              NavigationBarItem(selected = current=="loc",
                onClick = { nav.navigate("loc") { launchSingleTop=true; restoreState=true }},
                icon = { Icon(Icons.Default.Place, contentDescription = "loc") },
                label = { Text("定位") })
            }
          }) { pad ->
            NavHost(navController = nav, startDestination = "chat", modifier = Modifier.padding(pad)) {
              composable("chat") { ChatScreen() }
              composable("meds") { MedsScreen() }
              composable("loc") { LocationScreen() }
            }
          }
        }
      }
    }
  }
}