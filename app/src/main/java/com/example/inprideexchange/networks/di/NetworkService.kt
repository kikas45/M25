package com.example.inprideexchange.networks.di


import com.example.inprideexchange.networks.api.UserAuthApi
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkService {

    private const val BASE_URL = "https://us-central1-snappay-bad30.cloudfunctions.net/"

    // Lazy Gson instance
    val gson: Gson by lazy {
        GsonBuilder().create()
    }

    // Lazy OkHttpClient
    val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder().build()
    }

    // Lazy Retrofit instance
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    // Lazy API instance
    val userAuthApi: UserAuthApi by lazy {
        retrofit.create(UserAuthApi::class.java)
    }
}
