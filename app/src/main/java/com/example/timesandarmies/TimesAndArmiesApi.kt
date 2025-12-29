package com.example.timesandarmies

import com.android.identity.trustmanagement.TrustManager
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import retrofit2.http.GET
import retrofit2.http.Query
import java.security.cert.X509Certificate
import javax.net.ssl.*


interface TimesAndArmiesApi {
    @GET("api/armies")
    suspend fun getAllArmies(
        @Query("searchNameArmy") searchNameArmy: String? = null
    ): ArmyResponse

    companion object RetrofitBuilder{
        private const val BASE_URL = "https://192.168.1.187:4000/"

        private fun getUnsafeOkHttpClient(): OkHttpClient {
            try {
                // TrustManager, который доверяет всем сертификатам
                val trustAllCerts = arrayOf<javax.net.ssl.TrustManager>(object : X509TrustManager {
                    override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) = Unit
                    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) = Unit
                    override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
                })

                // Настраиваем SSL
                val sslContext = SSLContext.getInstance("SSL")
                sslContext.init(null, trustAllCerts, java.security.SecureRandom())

                return OkHttpClient.Builder()
                    .sslSocketFactory(sslContext.socketFactory, trustAllCerts[0] as X509TrustManager)
                    .hostnameVerifier { _, _ -> true } // Принимаем любой хост
//                    .addInterceptor(HttpLoggingInterceptor().apply {
//                        level = HttpLoggingInterceptor.Level.BODY // Включаем логирование
//                    })
                    .build()
            } catch (e: Exception) {
                throw RuntimeException(e)
            }
        }


        // Используем небезопасный клиент
        val api: TimesAndArmiesApi by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(getUnsafeOkHttpClient()) //  Используем небезопасный клиент
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(TimesAndArmiesApi::class.java)
        }

//        private fun getRetrofit(): Retrofit {
//            return Retrofit.Builder()
//                .baseUrl(BASE_URL)
//                .addConverterFactory(GsonConverterFactory.create())
//                .build()
//        }
//        val api: TimesAndArmiesApi = getRetrofit().create()
    }
}