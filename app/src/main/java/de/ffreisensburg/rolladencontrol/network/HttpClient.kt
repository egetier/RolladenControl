package de.ffreisensburg.rolladencontrol.network


import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit


object HttpClient {


    val client = OkHttpClient.Builder()

        .connectTimeout(
            5,
            TimeUnit.SECONDS
        )

        .readTimeout(
            5,
            TimeUnit.SECONDS
        )

        .build()


}