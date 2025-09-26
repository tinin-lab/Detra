package tw.yzu.dementiacare.worker

import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import tw.yzu.dementiacare.util.Notif

class MedReminderWorker(ctx: Context, params: WorkerParameters): CoroutineWorker(ctx, params) {
  override suspend fun doWork(): Result {
    Notif.ensureChannels(applicationContext)
    val n = NotificationCompat.Builder(applicationContext, Notif.CH_MEDS)
      .setSmallIcon(android.R.drawable.ic_dialog_info)
      .setContentTitle("請用藥").setContentText("點擊回覆：已服用 / 稍後 / 略過").build()
    NotificationManagerCompat.from(applicationContext).notify(((System.currentTimeMillis())%Int.MAX_VALUE).toInt(), n)
    return Result.success()
  }
}