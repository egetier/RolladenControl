package de.ffreisensburg.rolladencontrol.database


import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(
    tableName = "shelly_devices"
)
data class ShellyEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,


    val name: String,


    val ipAddress: String,


    val coverId: Int = 0,


    val favorite: Boolean = false

)