package com.example.treasurehunt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.treasurehunt.navigation.AppNavigation
import com.example.treasurehunt.ui.theme.TreasureHuntTheme

/**
 * Main entry point for the Treasure Hunt application.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            TreasureHuntTheme {

                // Navigation controller manages
                // movement between application screens.
                val navController = rememberNavController()

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {

                    AppNavigation(
                        navController = navController,
                        context = applicationContext
                    )
                }
            }
        }
    }
}