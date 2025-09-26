package tw.yzu.dementiacare.location

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import tw.yzu.dementiacare.util.Notif

class GeofenceReceiver: BroadcastReceiver() {
  override fun onReceive(context: Context, intent: Intent) {
    Notif.ensureChannels(context)
    val n = NotificationCompat.Builder(context, Notif.CH_LOC)
      .setSmallIcon(android.R.drawable.ic_dialog_alert)
      .setContentTitle("地理圍欄事件").setContentText("請確認狀況").build()
    NotificationManagerCompat.from(context).notify((System.currentTimeMillis()%Int.MAX_VALUE).toInt(), n)
  }
}