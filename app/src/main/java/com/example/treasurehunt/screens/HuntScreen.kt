package com.example.treasurehunt.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.treasurehunt.viewmodel.TreasureHuntViewModel

/**
 * Main Treasure Hunt screen.
 *
 * The participant must successfully verify their
 * current GPS location before the Next Location
 * button becomes available.
 */
@Composable
fun HuntScreen(
    viewModel: TreasureHuntViewModel,
    onHuntCompleted: () -> Unit
) {

    // Current location number.
    val currentLocationIndex by
    viewModel.currentLocationIndex.collectAsState()

    // Message displayed to the participant.
    val locationMessage by
    viewModel.locationMessage.collectAsState()

    // Whether the current location has been verified.
    val locationVerified by
    viewModel.locationVerified.collectAsState()

    // Whether all 20 locations are completed.
    val huntCompleted by
    viewModel.huntCompleted.collectAsState()

    // Get the current treasure hunt location.
    val currentLocation =
        viewModel.getCurrentLocation()

    /*
     * Navigate to the completion screen
     * after all 20 locations are completed.
     */
    LaunchedEffect(huntCompleted) {

        if (huntCompleted) {
            onHuntCompleted()
        }
    }

    /*
     * Requests location permissions from the user.
     */
    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val fineLocationGranted =
                permissions[
                    Manifest.permission.ACCESS_FINE_LOCATION
                ] == true

            val coarseLocationGranted =
                permissions[
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ] == true

            if (fineLocationGranted || coarseLocationGranted) {

                // Get the user's current GPS location.
                viewModel.getUserLocation()
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // App title.
        Text(
            text = "Treasure Hunt",
            style = MaterialTheme.typography.headlineLarge
        )

        // Shows the current progress.
        Text(
            text = "Location ${currentLocationIndex + 1} of 20",
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.titleLarge
        )

        // Shows the current destination.
        Text(
            text = currentLocation.name,
            modifier = Modifier.padding(top = 20.dp),
            style = MaterialTheme.typography.headlineSmall
        )

        // Shows the destination address.
        Text(
            text = currentLocation.address,
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyLarge
        )

        // Shows the clue for the current location.
        Text(
            text = currentLocation.clue,
            modifier = Modifier.padding(
                top = 20.dp,
                bottom = 24.dp
            ),
            style = MaterialTheme.typography.bodyLarge
        )

        /*
         * Check My Location button.
         */
        Button(
            onClick = {

                locationPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        ) {
            Text("Check My Location")
        }

        /*
         * Next Location button.
         *
         * It appears only after the GPS location
         * has been successfully verified.
         */
        if (locationVerified) {

            Button(
                onClick = {

                    viewModel.goToNextLocation()
                },
                modifier = Modifier.padding(top = 12.dp)
            ) {
                Text("Next Location")
            }
        }

        /*
         * Displays the GPS verification result.
         */
        if (locationMessage.isNotEmpty()) {

            Text(
                text = locationMessage,
                modifier = Modifier.padding(top = 20.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}