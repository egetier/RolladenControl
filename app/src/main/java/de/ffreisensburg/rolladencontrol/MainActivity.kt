package de.ffreisensburg.rolladencontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import dagger.hilt.android.AndroidEntryPoint
import de.ffreisensburg.rolladencontrol.ui.dashboard.DashboardScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface {
                    RolladenControlRoot()
                }
            }
        }
    }
}

@Composable
fun RolladenControlRoot() {
    DashboardScreen()
}