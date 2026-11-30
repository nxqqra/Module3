package com.example.learning

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.learning.ui.screen.AdaptiveApp
import com.example.learning.ui.screen.AppNavigation
import com.example.learning.ui.screen.CounterScreen
import com.example.learning.ui.screen.ListScreen
import com.example.learning.ui.theme.Module3Practice1to6Theme

private const val TAG = "MainActivityLifecycle"

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate called")

        setContent {
            val windowSize = calculateWindowSizeClass(this)
            Module3Practice1to6Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var currentTask by remember { mutableIntStateOf(1) }

                    Column(modifier = Modifier.fillMaxSize()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Button(onClick = { currentTask = 1 }) { Text("1-2") }
                            Button(onClick = { currentTask = 4 }) { Text("4") }
                            Button(onClick = { currentTask = 5 }) { Text("5") }
                            Button(onClick = { currentTask = 6 }) { Text("6") }
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            when (currentTask) {
                                1 -> ListScreen()
                                4 -> CounterScreen()
                                5 -> AppNavigation()
                                6 -> AdaptiveApp(windowSize = windowSize.widthSizeClass)
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy called")
    }
}