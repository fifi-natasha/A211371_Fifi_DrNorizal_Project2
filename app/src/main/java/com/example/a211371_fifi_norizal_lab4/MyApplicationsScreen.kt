
package com.example.a211371_fifi_norizal_lab4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val MyAppsTeal = Color(0xFF24594F)
private val MyAppsCream = Color(0xFFF8F2E8)
private val MyAppsDarkText = Color(0xFF292929)
private val MyAppsCoral = Color(0xFFFFE5DC)

@Composable
fun MyApplicationsScreen(
    aidViewModel: AidViewModel,
    onBackClick: () -> Unit,
    onNewApplicationClick: () -> Unit
) {

    // Observe Room database
    val applications by aidViewModel
        .savedApplications
        .collectAsState(initial = emptyList())

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MyAppsCream
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(20.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            // Back button
            TextButton(
                onClick = onBackClick
            ) {
                Text(
                    text = "← Back",
                    color = MyAppsTeal
                )
            }

            // Screen title
            Text(
                text = "My Applications",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MyAppsTeal
            )

            Text(
                text = "View and manage your saved aid applications.",
                fontSize = 14.sp,
                color = MyAppsDarkText
            )

            // Total applications
            Text(
                text = "Total Applications: ${applications.size}",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MyAppsTeal
            )

            // Empty list
            if (applications.isEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "No saved applications yet.",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = MyAppsTeal
                        )

                        Spacer(
                            Modifier.height(8.dp)
                        )

                        Text(
                            text = "Start a new application to see it here.",
                            fontSize = 14.sp,
                            color = MyAppsDarkText
                        )
                    }
                }

            } else {

                // Display applications
                applications.forEach { application ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {

                            Text(
                                text = application.selectedProgramme,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MyAppsTeal
                            )

                            Text(
                                text = "Status: Saved",
                                fontSize = 12.sp,
                                color = MyAppsTeal
                            )

                            HorizontalDivider()

                            Text(
                                text = "Applicant Name",
                                fontWeight = FontWeight.SemiBold,
                                color = MyAppsTeal
                            )

                            Text(
                                text = application.applicantName,
                                color = MyAppsDarkText
                            )

                            Text(
                                text = "Reason for Applying",
                                fontWeight = FontWeight.SemiBold,
                                color = MyAppsTeal
                            )

                            Text(
                                text = application.reasonForApplying,
                                color = MyAppsDarkText
                            )

                            // Delete button
                            OutlinedButton(
                                onClick = {
                                    aidViewModel
                                        .deleteApplication(
                                            application
                                        )
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors =
                                    ButtonDefaults.outlinedButtonColors(
                                        contentColor =
                                            Color(0xFFB56B5D)
                                    )
                            ) {
                                Text(
                                    "Delete Application"
                                )
                            }
                        }
                    }
                }
            }

            // Add new application
            Button(
                onClick = {
                    aidViewModel.startNewApplication()
                    onNewApplicationClick()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MyAppsTeal
                )
            ) {

                Text(
                    text = "+ Add New Application",
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Important information
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MyAppsCoral,
                        RoundedCornerShape(12.dp)
                    )
                    .padding(14.dp)
            ) {

                Text(
                    text = "Important Note",
                    fontWeight = FontWeight.Bold,
                    color = MyAppsTeal
                )

                Spacer(
                    Modifier.height(6.dp)
                )

                Text(
                    text = "Applications are stored locally on this device. No application has been submitted to an aid provider.",
                    fontSize = 12.sp,
                    color = MyAppsDarkText
                )
            }
        }
    }
}
