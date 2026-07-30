package de.ffreisensburg.rolladencontrol.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ShellyClient @Inject constructor(
    private val httpClient: OkHttpClient
) {

    private suspend fun sendCommand(url: String): Boolean =
        withContext(Dispatchers.IO) {
            try {
                val request = Request.Builder()
                    .url(url)
                    .build()

                httpClient.newCall(request).execute().use { response ->
                    response.isSuccessful
                }
            } catch (e: Exception) {
                false
            }
        }

    suspend fun open(ip: String): Boolean =
        sendCommand("http://$ip/rpc/Cover.Open?id=0")

    suspend fun close(ip: String): Boolean =
        sendCommand("http://$ip/rpc/Cover.Close?id=0")

    suspend fun stop(ip: String): Boolean =
        sendCommand("http://$ip/rpc/Cover.Stop?id=0")

    suspend fun moveTo(
        ip: String,
        position: Int
    ): Boolean =
        sendCommand("http://$ip/rpc/Cover.GoToPosition?id=0&pos=$position")

    suspend fun getStatus(ip: String): Result<String> =
        withContext(Dispatchers.IO) {
            try {
                val request = Request.Builder()
                    .url("http://$ip/rpc/Cover.GetStatus?id=0")
                    .build()

                httpClient.newCall(request).execute().use { response ->
                    val body = response.body?.string()

                    if (response.isSuccessful && body != null) {
                        Result.success(body)
                    } else {
                        Result.failure(
                            Exception("HTTP-Fehler: ${response.code}")
                        )
                    }
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}
