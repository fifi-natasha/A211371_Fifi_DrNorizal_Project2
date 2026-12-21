
package com.example.a211371_fifi_norizal_lab4

import android.Manifest
import android.content.pm.PackageManager
import android.location.Geocoder
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.events.MapListener
import org.osmdroid.events.ScrollEvent
import org.osmdroid.events.ZoomEvent
import java.util.Locale

private val MapTeal = Color(0xFF24594F)
private val MapCream = Color(0xFFF8F2E8)
private val MapCoral = Color(0xFFFFE5DC)
private val MapDark = Color(0xFF292929)

@Composable
fun SelectLocationScreen(
    onBackClick: () -> Unit,
    onLocationConfirmed: (Double, Double, String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var latitude by remember { mutableDoubleStateOf(3.0436) }
    var longitude by remember { mutableDoubleStateOf(101.4455) }
    var address by remember { mutableStateOf("Move the map to choose a location") }
    var mapView by remember { mutableStateOf<MapView?>(null) }

    fun updateAddress(lat: Double, lon: Double) {
        latitude = lat
        longitude = lon

        scope.launch {
            address = withContext(Dispatchers.IO) {
                try {
                    val geocoder = Geocoder(context, Locale.getDefault())
                    val results = geocoder.getFromLocation(lat, lon, 1)

                    results?.firstOrNull()?.getAddressLine(0)
                        ?: "Address not available"
                } catch (e: Exception) {
                    "Address not available"
                }
            }
        }
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val granted =
                permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                        permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

            if (granted) {
                try {
                    LocationServices.getFusedLocationProviderClient(context)
                        .lastLocation
                        .addOnSuccessListener { location ->

                            if (location != null) {
                                val point = GeoPoint(
                                    location.latitude,
                                    location.longitude
                                )

                                mapView?.controller?.animateTo(point)

                                updateAddress(
                                    location.latitude,
                                    location.longitude
                                )
                            } else {
                                address = "Location unavailable. Please enable GPS."
                            }
                        }
                } catch (e: SecurityException) {
                    address = "Location permission required"
                }
            }
        }

    LaunchedEffect(Unit) {
        Configuration.getInstance().userAgentValue =
            "BantuKu/${context.packageName}"
    }

    DisposableEffect(mapView) {
        mapView?.onResume()

        onDispose {
            mapView?.onPause()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MapCream)
    ) {

        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MapTeal)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBackClick) {
                Text("‹ Back", color = Color.White)
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Choose Location",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        // OpenStreetMap
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->

                    MapView(ctx).apply {

                        setTileSource(TileSourceFactory.MAPNIK)
                        setMultiTouchControls(true)

                        controller.setZoom(15.0)
                        controller.setCenter(
                            GeoPoint(latitude, longitude)
                        )

                        mapView = this

                        addMapListener(object : MapListener {

                            override fun onScroll(
                                event: ScrollEvent?
                            ): Boolean {

                                val center = mapCenter

                                updateAddress(
                                    center.latitude,
                                    center.longitude
                                )

                                return true
                            }

                            override fun onZoom(
                                event: ZoomEvent?
                            ): Boolean {

                                val center = mapCenter

                                updateAddress(
                                    center.latitude,
                                    center.longitude
                                )

                                return true
                            }
                        })
                    }
                }
            )

            // Fixed center pin
            Text(
                text = "📍",
                fontSize = 38.sp,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Selected address panel
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MapCream)
                .padding(16.dp)
        ) {

            Text(
                text = "Selected Address",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = MapTeal
            )

            Text(
                text = address,
                color = MapDark,
                modifier = Modifier.padding(
                    top = 8.dp,
                    bottom = 12.dp
                )
            )

            Button(
                onClick = {
                    val fineGranted =
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.ACCESS_FINE_LOCATION
                        ) == PackageManager.PERMISSION_GRANTED

                    val coarseGranted =
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        ) == PackageManager.PERMISSION_GRANTED

                    if (fineGranted || coarseGranted) {
                        try {
                            LocationServices.getFusedLocationProviderClient(context)
                                .lastLocation
                                .addOnSuccessListener { location ->

                                    if (location != null) {
                                        val point = GeoPoint(
                                            location.latitude,
                                            location.longitude
                                        )

                                        mapView?.controller?.animateTo(point)

                                        updateAddress(
                                            location.latitude,
                                            location.longitude
                                        )
                                    } else {
                                        address = "Location unavailable"
                                    }
                                }
                        } catch (e: SecurityException) {
                            address = "Location permission required"
                        }
                    } else {
                        permissionLauncher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MapTeal
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Use Current Location",
                    color = Color.White
                )
            }

            Button(
                onClick = {
                    onLocationConfirmed(
                        latitude,
                        longitude,
                        address
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFB85C45)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Confirm Location",
                    color = Color.White
                )
            }
        }
    }
}
