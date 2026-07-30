package de.ffreisensburg.rolladencontrol.repository


import de.ffreisensburg.rolladencontrol.model.*
import de.ffreisensburg.rolladencontrol.network.ShellyClient



class ShellyRepository(


    private val client:
    ShellyClient = ShellyClient()


){



    suspend fun open(
        device:ShellyDevice
    ):Boolean {


        return client.open(
            device.ipAddress
        )


    }




    suspend fun close(
        device:ShellyDevice
    ):Boolean {


        return client.close(
            device.ipAddress
        )


    }




    suspend fun stop(
        device:ShellyDevice
    ):Boolean {


        return client.stop(
            device.ipAddress
        )


    }





    suspend fun getStatus(

        device:ShellyDevice

    ):CoverStatus {


        val result =
            client.getStatus(
                device.ipAddress
            )


        return if(
            result.isSuccess
        ){


            ShellyStatusParser.parse(
                result.getOrNull()
                    ?: ""
            )


        }
        else {


            CoverStatus.UNKNOWN


        }


    }



}