package de.ffreisensburg.rolladencontrol.repository

import de.ffreisensburg.rolladencontrol.model.CoverStatus
import de.ffreisensburg.rolladencontrol.model.ShellyDevice
import de.ffreisensburg.rolladencontrol.model.ShellyStatusParser
import de.ffreisensburg.rolladencontrol.network.ShellyClient
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ShellyRepository @Inject constructor(
    private val client: ShellyClient
) {

    suspend fun open(
        device: ShellyDevice
    ): Boolean {
        return client.open(device.ipAddress)
    }

    suspend fun close(
        device: ShellyDevice
    ): Boolean {
        return client.close(device.ipAddress)
    }

    suspend fun stop(
        device: ShellyDevice
    ): Boolean {
        return client.stop(device.ipAddress)
    }

    suspend fun moveTo(
        device: ShellyDevice,
        position: Int
    ): Boolean {
        return client.moveTo(
            device.ipAddress,
            position
        )
    }

    suspend fun getStatus(
        device: ShellyDevice
    ): CoverStatus {
        val result = client.getStatus(device.ipAddress)

        return if (result.isSuccess) {
            ShellyStatusParser.parse(
                result.getOrNull() ?: ""
            )
        } else {
            CoverStatus.UNKNOWN
        }
    }
}