package de.ffreisensburg.rolladencontrol


import android.os.Bundle

import androidx.activity.ComponentActivity

import androidx.activity.compose.setContent

import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Surface

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import de.ffreisensburg.rolladencontrol.ui.dashboard.DashboardScreen



class MainActivity :
    ComponentActivity() {


    override fun onCreate(
        savedInstanceState: Bundle?
    ) {


        super.onCreate(
            savedInstanceState
        )


        setContent {


            MaterialTheme {


                Surface {


                    RolladenControlApp()


                }

            }

        }

    }

}




@Composable
fun RolladenControlApp(){


DashboardScreen()

}