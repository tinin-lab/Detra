# DementiaCare — Full Scaffold

包含：AI 對話橋樑（Retrofit Hook）、用藥提醒（WorkManager 通知）、定位前景服務 + 地理圍欄接收器、首次安裝精靈（Onboarding）。

## 本機編譯出 APK
1. 用 Android Studio 開啟專案。
2. `Run` 一次確認能啟動。
3. 產生 Debug APK：`Build → Build APK(s)`，或命令列 `./gradlew assembleDebug`。
   - APK 路徑：`app/build/outputs/apk/debug/app-debug.apk`

## GitHub Actions 自動產生 APK
1. 將整個專案推到 GitHub 新 repo。
2. GitHub 會自動啟用 `.github/workflows/android.yml`。
3. 完成後在 Actions 的 Artifacts 下載 `app-debug.apk`。

> 若你想要 Release 簽章，請自行新增 keystore 與 `assembleRelease` 設定。

## LLM 串接
- 修改 `vm/ChatViewModel.kt` 的 `baseUrl` 與 `YOUR_API_KEY`。
- 後端需提供 `/v1/chat` 端點，回傳 `{"reply": "..."}`。