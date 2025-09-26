plugins {
  id("com.android.application")
  kotlin("android")
  id("kotlin-kapt")
}
android {
  namespace = "tw.yzu.dementiacare"
  compileSdk = 35
  defaultConfig {
    applicationId = "tw.yzu.dementiacare"
    minSdk = 26
    targetSdk = 35
    versionCode = 1
    versionName = "1.0.0"
  }
  buildFeatures { compose = true; buildConfig = true }
  composeOptions { kotlinCompilerExtensionVersion = "1.5.11" }
  packaging { resources.excludes += listOf("META-INF/*") }
}
dependencies {
  val composeBom = platform("androidx.compose:compose-bom:2024.09.01")
  implementation(composeBom)
  androidTestImplementation(composeBom)

  implementation("androidx.core:core-ktx:1.13.1")
  implementation("androidx.activity:activity-compose:1.9.3")
  implementation("androidx.compose.material3:material3")
  implementation("androidx.navigation:navigation-compose:2.8.2")
  implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.6")
  implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")

  implementation("androidx.datastore:datastore-preferences:1.1.1")
  implementation("androidx.room:room-ktx:2.6.1")
  kapt("androidx.room:room-compiler:2.6.1")

  implementation("androidx.work:work-runtime-ktx:2.9.1")

  implementation("com.google.android.gms:play-services-location:21.3.0")

  implementation("com.squareup.okhttp3:okhttp:4.12.0")
  implementation("com.squareup.retrofit2:retrofit:2.11.0")
  implementation("com.squareup.retrofit2:converter-moshi:2.11.0")
  implementation("com.squareup.moshi:moshi-kotlin:1.15.1")
}