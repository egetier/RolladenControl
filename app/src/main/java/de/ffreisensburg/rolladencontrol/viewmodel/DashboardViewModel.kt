package de.ffreisensburg.rolladencontrol.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import de.ffreisensburg.rolladencontrol.model.ShellyDevice
import de.ffreisensburg.rolladencontrol.repository.ShellyRepository

import kotlinx.coroutines.launch



class DashboardViewModel(

    private val repository:
    ShellyRepository = ShellyRepository()

): ViewModel(){



    private val device =

        ShellyDevice(

            id = 1,

            name = "Wohnzimmer",

            ipAddress =
            "192.168.178.74"

        )




    fun open(){


        viewModelScope.launch {


            repository.open(
                device
            )


        }

    }




    fun close(){


        viewModelScope.launch {


            repository.close(
                device
            )


        }

    }




    fun stop(){


        viewModelScope.launch {


            repository.stop(
                device
            )


        }

    }




    fun moveTo(
        position:Int
    ){


        viewModelScope.launch {


            repository.client
                .moveTo(
                    device.ipAddress,
                    position
                )


        }

    }


}