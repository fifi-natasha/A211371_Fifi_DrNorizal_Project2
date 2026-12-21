
package com.example.a211371_fifi_norizal_lab4

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import androidx.compose.foundation.background

private val NearbyTeal = Color(0xFF24594F)
private val NearbyCream = Color(0xFFF8F2E8)
private val NearbyCoral = Color(0xFFFFE5DC)
private val NearbyDark = Color(0xFF292929)

@Composable
fun NearbyAidScreen(
    onBackClick: () -> Unit,
    onChooseLocationClick: () -> Unit
) {
    val context = LocalContext.current

    var latitude by remember { mutableStateOf<Double?>(null) }
    var longitude by remember { mutableStateOf<Double?>(null) }
    var message by remember {
        mutableStateOf("Tap button to get your location")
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
                            message = "Location retrieved successfully"
                        } else {
                            message =
                                "Location unavailable. Please enable GPS and try again."
                        }
                    }
                    .addOnFailureListener {
                        message = "Unable to get location"
                    }
            } catch (e: SecurityException) {
                message = "Location permission required"
            }
        } else {
            message = "Please grant location permission"
        }
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                getLocation()
            } else {
                message = "Location permission denied"
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NearbyCream)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Nearby Aid Centres",
            style = MaterialTheme.typography.headlineMedium,
            color = NearbyTeal
        )

        Text(
            text = "Find your current location to help discover nearby assistance.",
            color = NearbyDark
        )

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

        Text(
            text = message,
            color = NearbyDark
        )

        if (latitude != null && longitude != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = NearbyCoral
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Your GPS Location",
                        style = MaterialTheme.typography.titleMedium,
                        color = NearbyTeal
                    )

                    Text(
                        text = "Latitude: $latitude",
                        color = NearbyDark
                    )

                    Text(
                        text = "Longitude: $longitude",
                        color = NearbyDark
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = onChooseLocationClick,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NearbyTeal
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Choose Location",
                            color = Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Back", color = NearbyTeal)
        }
    }
}
