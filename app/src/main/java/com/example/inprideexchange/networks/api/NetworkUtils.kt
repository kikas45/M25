package com.example.inprideexchange.networks.api

import com.google.gson.Gson
import retrofit2.HttpException

inline fun <reified T> parseErrorBody(e: HttpException): T? {
    return try {
        val errorBody = e.response()?.errorBody()?.string()
        Gson().fromJson(errorBody, T::class.java)
    } catch (_: Exception) {
        null
    }
}