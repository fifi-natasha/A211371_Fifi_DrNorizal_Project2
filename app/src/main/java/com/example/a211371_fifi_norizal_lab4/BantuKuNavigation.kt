
package com.example.a211371_fifi_norizal_lab4

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun BantuKuNavigation() {

    val navController = rememberNavController()
    val aidViewModel: AidViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        // SCREEN 1: HOME

        composable("home") {
            HomeScreen(
                onProgrammesClick = {
                    navController.navigate("programmes")
                },
                onEligibilityClick = {
                    navController.navigate("eligibility")
                },
                onProfileClick = {
                    navController.navigate("profile")
                },
                onCommunityAidClick = {
                    navController.navigate("community_aid")
                },
                onNearbyAidClick = {
                    navController.navigate("nearby_aid")
                },
                onMyApplicationsClick = {
                    navController.navigate("my_applications")
                }

            )
        }


        // SCREEN 2: AID PROGRAMMES
        composable("programmes") {
            AidProgrammesScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onApplyClick = { programme ->
                    aidViewModel.startNewApplication(programme)
                    Log.d("BantuKu", "Aid Programmes -> Apply")
                    navController.navigate("apply")
                }
            )
        }

        // SCREEN 3: APPLY FOR AID
        composable("apply") {
            ApplyScreen(
                aidViewModel = aidViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onPreviewClick = {
                    Log.d("BantuKu", "Apply -> Preview")
                    navController.navigate("preview")
                }
            )
        }

        // SCREEN 4: APPLICATION PREVIEW
        composable("preview") {
            ApplicationPreviewScreen(
                aidViewModel = aidViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onHomeClick = {
                    navController.navigate("home") {
                        popUpTo("home") {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                },

                onSaveClick = {

                    aidViewModel.saveApplication { success ->

                        if (success) {

                            Log.d(
                                "BantuKu",
                                "Application saved successfully to Room"
                            )

                            navController.navigate("my_applications") {

                                popUpTo("home") {
                                    inclusive = false
                                }

                                launchSingleTop = true
                            }

                        } else {

                            Log.d(
                                "BantuKu",
                                "Application was not saved"
                            )
                        }
                    }
                }

            )
        }

        // SCREEN 5: MY APPLICATIONS
        composable("my_applications") {
            MyApplicationsScreen(
                aidViewModel = aidViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onNewApplicationClick = {
                    navController.navigate("programmes")
                }
            )
        }

        // SCREEN 6: ELIGIBILITY GUIDE
        composable("eligibility") {
            EligibilityGuideScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onProgrammesClick = {
                    navController.navigate("programmes")
                }
            )
        }

        // SCREEN 7: COMMUNITY AID
        composable("community_aid") {
            CommunityAidScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // SCREEN 8: NEARBY AID CENTRES
        composable("nearby_aid") { entry ->

            val selectedLatitude by entry.savedStateHandle
                .getStateFlow<Double?>(
                    "selected_latitude",
                    null
                )
                .collectAsState()

            val selectedLongitude by entry.savedStateHandle
                .getStateFlow<Double?>(
                    "selected_longitude",
                    null
                )
                .collectAsState()

            NearbyAidScreen(
                selectedLatitude = selectedLatitude,
                selectedLongitude = selectedLongitude,

                onBackClick = {
                    navController.popBackStack()
                },

                onChooseLocationClick = {
                    navController.navigate("select_location")
                }
            )
        }
        // SCREEN: PROFILE
        composable("profile") {
            ProfileScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onMyApplicationsClick = {
                    navController.navigate("my_applications")
                }
            )
        }
        composable("select_location") {
            SelectLocationScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onLocationConfirmed = { latitude, longitude, address ->
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("selected_latitude", latitude)

                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("selected_longitude", longitude)

                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("selected_address", address)

                    navController.popBackStack()
                }
            )
        }
    }
}
