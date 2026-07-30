package de.ffreisensburg.rolladencontrol.model


data class ShellyDevice(

    val id: Long = 0,

    val name: String,

    val ipAddress: String,

    val coverId: Int = 0,

    val favorite: Boolean = false,

    val position: Int = 0,

    val status: CoverStatus = CoverStatus.UNKNOWN,

    val lastUpdate: Long = 0

)