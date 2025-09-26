package tw.yzu.dementiacare.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object Notif {
  const val CH_MEDS = "meds"
  const val CH_LOC = "loc"
  fun ensureChannels(ctx: Context) {
    if (Build.VERSION.SDK_INT >= 26) {
      val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
      nm.createNotificationChannel(NotificationChannel(CH_MEDS, "用藥提醒", NotificationManager.IMPORTANCE_HIGH))
      nm.createNotificationChannel(NotificationChannel(CH_LOC, "位置警示", NotificationManager.IMPORTANCE_HIGH))
    }
  }
}