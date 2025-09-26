package tw.yzu.dementiacare.location

import androidx.lifecycle.LifecycleService
import androidx.core.app.NotificationCompat
import tw.yzu.dementiacare.util.Notif

class LocationService: LifecycleService() {
  override fun onCreate() {
    super.onCreate()
    Notif.ensureChannels(this)
    val n = NotificationCompat.Builder(this, Notif.CH_LOC)
      .setSmallIcon(android.R.drawable.ic_menu_mylocation)
      .setContentTitle("定位已啟動").build()
    startForeground(10, n)
  }
}