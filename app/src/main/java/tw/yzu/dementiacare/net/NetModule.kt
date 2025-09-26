package tw.yzu.dementiacare.net

import com.squareup.moshi.Moshi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object NetModule {
  fun aiApi(baseUrl: String, apiKey: String): AiApi {
    val client = OkHttpClient.Builder()
      .addInterceptor { c ->
        val r = c.request().newBuilder()
          .addHeader("Authorization", "Bearer $apiKey").build()
        c.proceed(r)
      }.build()
    val moshi = Moshi.Builder().build()
    return Retrofit.Builder().baseUrl(baseUrl)
      .addConverterFactory(MoshiConverterFactory.create(moshi))
      .client(client).build().create(AiApi::class.java)
  }
}