package de.ffreisensburg.rolladencontrol.ui.dashboard

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.ffreisensburg.rolladencontrol.viewmodel.DashboardViewModel

import de.ffreisensburg.rolladencontrol.model.*



@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = hiltViewModel()
) {


    var position by remember {
        mutableFloatStateOf(75f)
    }


    Column(

        modifier =
            Modifier
                .fillMaxSize()
                .padding(16.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally

    ){



        Text(

            text =
            "RolladenControl",

            style =
            MaterialTheme
                .typography
                .headlineMedium

        )



        Spacer(
            Modifier.height(30.dp)
        )



        Card(

            modifier =
                Modifier
                    .fillMaxWidth()

        ){


            Column(

                modifier =
                    Modifier.padding(20.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally

            ){



                Text(

                    text =
                    "🏠 Wohnzimmer",

                    style =
                    MaterialTheme
                        .typography
                        .titleLarge

                )



                Spacer(
                    Modifier.height(10.dp)
                )



                Text(

                    text =
                    "Status: Offen"

                )



                Text(

                    text =
                    "Position: ${position.toInt()} %"

                )



                Spacer(
                    Modifier.height(20.dp)
                )



                Row{


                    Button(

                        onClick = {
viewModel.open()


                        }

                    ){

                        Text("▲")

                    }



                    Spacer(
                        Modifier.width(10.dp)
                    )



                    Button(

                        onClick = {
viewModel.stop()

                        }

                    ){

                        Text("■")

                    }



                    Spacer(
                        Modifier.width(10.dp)
                    )



                    Button(

                        onClick = {
viewModel.close()

                        }

                    ){

                        Text("▼")

                    }


                }



                Spacer(
                    Modifier.height(20.dp)
                )



                Slider(

                    value =
                    position,

                    onValueChange = {

    position = it

    viewModel.moveTo(
        it.toInt()
    )

},

                    valueRange =
                    0f..100f

                )


            }

        }


    }


}