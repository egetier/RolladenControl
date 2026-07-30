package de.ffreisensburg.rolladencontrol.database


import androidx.room.*


import kotlinx.coroutines.flow.Flow



@Dao
interface ShellyDao {


    @Query(
        "SELECT * FROM shelly_devices ORDER BY name"
    )
    fun getAll():
            Flow<List<ShellyEntity>>



    @Insert(
        onConflict =
        OnConflictStrategy.REPLACE
    )
    suspend fun insert(
        device:ShellyEntity
    )



    @Delete
    suspend fun delete(
        device:ShellyEntity
    )


}