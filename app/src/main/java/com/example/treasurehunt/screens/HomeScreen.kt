package com.example.treasurehunt.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Home screen for the Treasure Hunt application.
 *
 * Introduces the Treasure Hunt activity and explains
 * that participants must visit 20 locations.
 */
@Composable
fun HomeScreen(
    onStartHunt: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // App title.
        Text(
            text = "Brampton Treasure Hunt",
            style = MaterialTheme.typography.headlineLarge
        )

        // Explains the objective of the activity.
        Text(
            text = "Explore Brampton and visit 20 local businesses to complete the hunt.",
            modifier = Modifier.padding(
                top = 16.dp,
                bottom = 16.dp
            ),
            style = MaterialTheme.typography.bodyLarge
        )

        // Explains the GPS requirement.
        Text(
            text = "At each location, use GPS verification to unlock the next destination.",
            modifier = Modifier.padding(
                bottom = 24.dp
            ),
            style = MaterialTheme.typography.bodyLarge
        )

        // Starts a new Treasure Hunt.
        Button(
            onClick = onStartHunt
        ) {
            Text("Start Hunt")
        }
    }
}