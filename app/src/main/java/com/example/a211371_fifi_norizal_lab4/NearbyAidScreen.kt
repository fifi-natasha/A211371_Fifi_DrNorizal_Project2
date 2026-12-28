
package com.example.a211371_fifi_norizal_lab4

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices

private val NearbyTeal = Color(0xFF24594F)
private val NearbyCream = Color(0xFFF8F2E8)
private val NearbyCoral = Color(0xFFFFE5DC)
private val NearbyDark = Color(0xFF292929)

private const val SEARCH_RADIUS_KM = 10.0

@Composable
fun NearbyAidScreen(
    onBackClick: () -> Unit,
    onChooseLocationClick: () -> Unit,
    selectedLatitude: Double?,
    selectedLongitude: Double?
) {

    val context = LocalContext.current

    val repository = remember {
        CommunityAidRepository()
    }

    var latitude by remember {
        mutableStateOf<Double?>(selectedLatitude)
    }

    var longitude by remember {
        mutableStateOf<Double?>(selectedLongitude)
    }

    var message by remember {
        mutableStateOf("Choose your location to find nearby aid centres.")
    }

    var aidList by remember {
        mutableStateOf<List<CommunityAid>>(emptyList())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    // Load Firebase aid centres
    LaunchedEffect(Unit) {

        repository.getCommunityAid(
            onSuccess = { result ->
                aidList = result
                isLoading = false
            },
            onError = { error ->
                errorMessage = error
                isLoading = false
            }
        )
    }

    // Update location after returning from map
    LaunchedEffect(selectedLatitude, selectedLongitude) {

        if (selectedLatitude != null &&
            selectedLongitude != null
        ) {

            latitude = selectedLatitude
            longitude = selectedLongitude

            message = "Selected location received. Searching nearby aid centres..."
        }
    }

    fun getLocation() {

        val permission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        )

        if (permission == PackageManager.PERMISSION_GRANTED) {

            val client =
                LocationServices.getFusedLocationProviderClient(context)

            try {

                client.lastLocation
                    .addOnSuccessListener { location: Location? ->

                        if (location != null) {

                            latitude = location.latitude
                            longitude = location.longitude

                            message = "Current location retrieved successfully."

                        } else {

                            message =
                                "Location unavailable. Please enable GPS and try again."
                        }
                    }
                    .addOnFailureListener {

                        message = "Unable to get location."
                    }

            } catch (e: SecurityException) {

                message = "Location permission required."
            }

        } else {

            message = "Please grant location permission."
        }
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                getLocation()
            } else {
                message = "Location permission denied."
            }
        }

    // Calculate distance using Android Location API
    fun calculateDistance(
        userLat: Double,
        userLon: Double,
        aidLat: Double,
        aidLon: Double
    ): Double {

        val results = FloatArray(1)

        Location.distanceBetween(
            userLat,
            userLon,
            aidLat,
            aidLon,
            results
        )

        return results[0] / 1000.0
    }

    // Filter aid centres within 10 km
    val nearbyAid = if (
        latitude != null &&
        longitude != null
    ) {

        aidList.mapNotNull { aid ->

            val aidLat = aid.latitude
            val aidLon = aid.longitude

            if (aidLat != null && aidLon != null) {

                val distance = calculateDistance(
                    latitude!!,
                    longitude!!,
                    aidLat,
                    aidLon
                )

                if (distance <= SEARCH_RADIUS_KM) {
                    Pair(aid, distance)
                } else {
                    null
                }

            } else {
                null
            }
        }.sortedBy { it.second }

    } else {
        emptyList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NearbyCream)
            .padding(20.dp)
    ) {

        Text(
            text = "Nearby Aid Centres",
            style = MaterialTheme.typography.headlineMedium,
            color = NearbyTeal
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Find assistance centres near your selected location.",
            color = NearbyDark
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                permissionLauncher.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = NearbyTeal
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Get My Location", color = Color.White)
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = onChooseLocationClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "Choose Location on Map",
                color = NearbyTeal
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = message,
            color = NearbyDark
        )

        if (latitude != null && longitude != null) {

            Text(
                text = "Latitude: $latitude",
                color = NearbyDark
            )

            Text(
                text = "Longitude: $longitude",
                color = NearbyDark
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Aid centres within 10 km",
                style = MaterialTheme.typography.titleMedium,
                color = NearbyTeal
            )
        }

        Spacer(Modifier.height(8.dp))

        when {

            isLoading -> {

                CircularProgressIndicator(
                    color = NearbyTeal
                )

                Text("Loading aid centres from Firebase...")
            }

            errorMessage.isNotEmpty() -> {

                Text(
                    text = errorMessage,
                    color = Color.Red
                )
            }

            latitude == null || longitude == null -> {

                Text(
                    text = "Please get your location or choose a location on the map.",
                    color = NearbyDark
                )
            }

            nearbyAid.isEmpty() -> {

                Text(
                    text = "No aid centres found within 10 km. Try another location.",
                    color = NearbyDark
                )
            }

            else -> {

                Text(
                    text = "${nearbyAid.size} nearby aid centre(s) found",
                    color = NearbyTeal
                )

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    items(nearbyAid) { result ->

                        val aid = result.first
                        val distance = result.second

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement =
                                    Arrangement.spacedBy(8.dp)
                            ) {

                                Text(
                                    text = aid.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = NearbyTeal
                                )

                                Text(
                                    text = "Category: ${aid.category}",
                                    color = NearbyDark
                                )

                                Text(
                                    text = "Location: ${aid.location}",
                                    color = NearbyDark
                                )

                                Text(
                                    text = aid.description,
                                    color = NearbyDark
                                )

                                Text(
                                    text = "Distance: %.2f km".format(distance),
                                    color = NearbyTeal
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Back", color = NearbyTeal)
        }
    }
}
