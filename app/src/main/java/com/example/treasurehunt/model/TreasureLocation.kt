package com.example.treasurehunt.model

/**
 * Represents one location in the Treasure Hunt.
 *
 * Each location contains the information needed
 * to display the destination and verify the
 * participant's GPS location.
 */
data class TreasureLocation(
    val id: Int,
    val name: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val clue: String
)