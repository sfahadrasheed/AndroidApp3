package com.example.treasurehunt.viewmodel

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.treasurehunt.data.TreasureLocations
import com.example.treasurehunt.model.TreasureLocation
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Controls the Treasure Hunt progress and location checking.
 */
class TreasureHuntViewModel(
    private val context: Context
) : ViewModel() {

    // All 20 treasure hunt locations.
    private val locations: List<TreasureLocation> =
        TreasureLocations.locations

    // Current location number.
    private val _currentLocationIndex =
        MutableStateFlow(0)

    val currentLocationIndex: StateFlow<Int> =
        _currentLocationIndex.asStateFlow()

    // User's latest GPS location.
    private val _userLocation =
        MutableStateFlow<Location?>(null)

    val userLocation: StateFlow<Location?> =
        _userLocation.asStateFlow()

    // Message displayed to the participant.
    private val _locationMessage =
        MutableStateFlow("")

    val locationMessage: StateFlow<String> =
        _locationMessage.asStateFlow()

    // Whether the current location has been verified.
    private val _locationVerified =
        MutableStateFlow(false)

    val locationVerified: StateFlow<Boolean> =
        _locationVerified.asStateFlow()

    // Whether all 20 locations are completed.
    private val _huntCompleted =
        MutableStateFlow(false)

    val huntCompleted: StateFlow<Boolean> =
        _huntCompleted.asStateFlow()

    /**
     * Returns the current treasure hunt location.
     */
    fun getCurrentLocation(): TreasureLocation {
        return locations[_currentLocationIndex.value]
    }

    /**
     * Gets the user's current GPS location.
     */
    @SuppressLint("MissingPermission")
    fun getUserLocation() {

        val locationClient =
            LocationServices.getFusedLocationProviderClient(context)

        locationClient.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,
            null
        ).addOnSuccessListener { location ->

            if (location != null) {

                // Save the user's GPS location.
                _userLocation.value = location

                // Check the distance to the current location.
                checkDistance(location)

            } else {

                _locationMessage.value =
                    "Unable to get your location. Please try again."
            }

        }.addOnFailureListener {

            _locationMessage.value =
                "Unable to get your location. Please try again."
        }
    }

    /**
     * Checks the distance between the participant
     * and the current treasure hunt location.
     */
    private fun checkDistance(
        userLocation: Location
    ) {

        val destination =
            getCurrentLocation()

        val destinationLocation =
            Location("treasure")

        destinationLocation.latitude =
            destination.latitude

        destinationLocation.longitude =
            destination.longitude

        // Calculate distance in metres.
        val distance =
            userLocation.distanceTo(destinationLocation)

        if (distance <= 100) {

            // Location successfully verified.
            _locationVerified.value = true

            _locationMessage.value =
                "Location verified! You can continue to the next location."

        } else {

            // Location has not been verified.
            _locationVerified.value = false

            _locationMessage.value =
                "You are ${distance.toInt()} metres away. Move closer to the location."
        }
    }

    /**
     * Moves to the next treasure hunt location.
     */
    fun goToNextLocation() {

        // Check if this is the final location.

        if (_currentLocationIndex.value == locations.lastIndex) {

            // All 20 locations are complete.

            _huntCompleted.value = true

            _locationMessage.value =

                "Congratulations! You completed all 20 locations."

        } else {

            // Move to the next location.

            _currentLocationIndex.value =

                _currentLocationIndex.value + 1

            // The new location must be verified.

            _locationVerified.value = false

            // Clear the previous location message.

            _locationMessage.value = ""

        }

    }

    /**
     * Resets the hunt to location 1.
     */
    fun restartHunt() {

        _currentLocationIndex.value = 0

        _userLocation.value = null

        _locationMessage.value = ""

        _locationVerified.value = false

        _huntCompleted.value = false
    }
}

/**
 * Factory used to create the Treasure Hunt ViewModel.
 */
class TreasureHuntViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                TreasureHuntViewModel::class.java
            )
        ) {

            return TreasureHuntViewModel(context) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}