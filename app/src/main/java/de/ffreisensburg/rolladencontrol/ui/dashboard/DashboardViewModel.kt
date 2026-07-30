package de.ffreisensburg.rolladencontrol.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import de.ffreisensburg.rolladencontrol.model.ShellyDevice
import de.ffreisensburg.rolladencontrol.repository.ShellyRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: ShellyRepository
) : ViewModel() {

    private val device = ShellyDevice(
        id = 1,
        name = "Wohnzimmer",
        ipAddress = "192.168.178.74"
    )

    fun open() {
        viewModelScope.launch {
            repository.open(device)
        }
    }

    fun close() {
        viewModelScope.launch {
            repository.close(device)
        }
    }

    fun stop() {
        viewModelScope.launch {
            repository.stop(device)
        }
    }

    fun moveTo(position: Int) {
        viewModelScope.launch {
            repository.moveTo(device, position)
        }
    }
}