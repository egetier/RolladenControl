package de.ffreisensburg.rolladencontrol.network


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Request



class ShellyClient {



    private suspend fun sendCommand(
        url:String
    ):Boolean {


        return withContext(
            Dispatchers.IO
        ){


            try {


                val request =
                    Request.Builder()
                        .url(url)
                        .build()



                val response =
                    HttpClient.client
                        .newCall(request)
                        .execute()



                response.isSuccessful


            }
            catch(
                e:Exception
            ){

                false

            }


        }


    }




    suspend fun open(
        ip:String
    ) =
        sendCommand(
            "http://$ip/rpc/Cover.Open?id=0"
        )



    suspend fun close(
        ip:String
    ) =
        sendCommand(
            "http://$ip/rpc/Cover.Close?id=0"
        )



    suspend fun stop(
        ip:String
    ) =
        sendCommand(
            "http://$ip/rpc/Cover.Stop?id=0"
        )



    suspend fun moveTo(
        ip:String,
        position:Int
    ) =
        sendCommand(
            "http://$ip/rpc/Cover.GoToPosition?id=0&pos=$position"
        )


}