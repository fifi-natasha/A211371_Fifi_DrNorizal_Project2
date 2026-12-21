
package com.example.a211371_fifi_norizal_lab4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val PreviewTeal = Color(0xFF24594F)
private val PreviewCream = Color(0xFFF8F2E8)
private val PreviewCoral = Color(0xFFFFE5DC)
private val PreviewDarkText = Color(0xFF292929)
private val PreviewSubText = Color(0xFFB56B5D)

@Composable
fun ApplicationPreviewScreen(
    aidViewModel: AidViewModel,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit,
    onSaveClick: () -> Unit
) {

    // Read current application from ViewModel
    val application = aidViewModel.application.value

    val isFormValid =
        application.applicantName.isNotBlank() &&
                application.selectedProgramme.isNotBlank() &&
                application.reasonForApplying.isNotBlank()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PreviewCream
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {

            Text(
                text = "Application Preview",
                color = PreviewTeal,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Please review your application details.",
                color = PreviewSubText,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(24.dp))

            // Application information card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(20.dp)
            ) {

                Text(
                    text = "Your Application Details",
                    color = PreviewTeal,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(20.dp))

                PreviewDetail(
                    label = "Full Name",
                    value = application.applicantName
                )

                PreviewDetail(
                    label = "Aid Programme",
                    value = application.selectedProgramme
                )

                PreviewDetail(
                    label = "Reason for Applying",
                    value = application.reasonForApplying
                )
            }

            Spacer(Modifier.height(20.dp))

            // Important information
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        PreviewCoral,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(16.dp)
            ) {

                Text(
                    text = "Important Note",
                    color = PreviewTeal,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "This is a coursework prototype. Saving an application only stores it temporarily in the app. No application is submitted to an aid provider.",
                    color = PreviewDarkText,
                    fontSize = 14.sp
                )
            }

            Spacer(Modifier.height(24.dp))

            // NEW: Save Application button
            Button(
                onClick = onSaveClick,
                enabled = isFormValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PreviewTeal,
                    disabledContainerColor = Color.LightGray
                )
            ) {
                Text(
                    text = "Save Application",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.height(10.dp))

            // Edit application
            OutlinedButton(
                onClick = onBackClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = PreviewTeal
                )
            ) {
                Text(
                    text = "Edit Application",
                    fontSize = 16.sp
                )
            }

            Spacer(Modifier.height(8.dp))

            // Return to Home
            TextButton(
                onClick = onHomeClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Back to Home",
                    color = PreviewTeal
                )
            }
        }
    }
}

@Composable
private fun PreviewDetail(
    label: String,
    value: String
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 18.dp)
    ) {

        Text(
            text = label,
            color = PreviewSubText,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(5.dp))

        Text(
            text = value.ifBlank {
                "Not provided"
            },
            color = PreviewDarkText,
            fontSize = 16.sp
        )
    }
}
