package de.ffreisensburg.rolladencontrol.database


import androidx.room.Database
import androidx.room.RoomDatabase



@Database(

    entities = [
        ShellyEntity::class
    ],

    version = 1

)
abstract class AppDatabase:

    RoomDatabase(){

    abstract fun shellyDao():
            ShellyDao

}