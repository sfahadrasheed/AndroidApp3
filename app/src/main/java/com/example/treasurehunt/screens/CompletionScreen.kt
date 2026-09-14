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
 * Displays the completion screen after all 20
 * Treasure Hunt locations have been visited.
 */
@Composable
fun CompletionScreen(
    onRestart: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Congratulations!",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "You completed all 20 Treasure Hunt locations!",
            modifier = Modifier.padding(top = 16.dp),
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "You are now eligible for the draw.",
            modifier = Modifier.padding(
                top = 16.dp,
                bottom = 24.dp
            ),
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = onRestart
        ) {
            Text("Start New Hunt")
        }
    }
}