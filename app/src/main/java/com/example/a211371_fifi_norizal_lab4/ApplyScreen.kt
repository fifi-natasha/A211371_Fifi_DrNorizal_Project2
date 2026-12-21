
package com.example.a211371_fifi_norizal_lab4

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ApplyTeal = Color(0xFF24594F)
private val ApplyCream = Color(0xFFF8F2E8)
private val ApplyDarkText = Color(0xFF292929)
private val ApplySubText = Color(0xFFB56B5D)

@Composable
fun ApplyScreen(
    aidViewModel: AidViewModel,
    onBackClick: () -> Unit,
    onPreviewClick: () -> Unit
) {

    // Get application data from ViewModel
    val application = aidViewModel.application.value

    // Form validation
    val isFormValid =
        application.applicantName.isNotBlank() &&
                application.selectedProgramme.isNotBlank() &&
                application.reasonForApplying.isNotBlank()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ApplyCream
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.Top
        ) {

            // Back button
            Image(
                painter = painterResource(
                    id = R.drawable.arrow_back
                ),
                contentDescription = "Go back",
                modifier = Modifier
                    .clickable { onBackClick() }
                    .padding(8.dp)
                    .size(24.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Apply for Aid",
                color = ApplyTeal,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Fill in your details to prepare your assistance application.",
                color = ApplySubText,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(24.dp))

            // Applicant information card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(18.dp)
            ) {

                Text(
                    text = "Applicant Information",
                    color = ApplyTeal,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(16.dp))

                // Full Name
                Text(
                    text = "Full Name",
                    color = ApplyDarkText,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = application.applicantName,
                    onValueChange =
                        aidViewModel::updateApplicantName,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Enter your full name")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ApplyTeal,
                        unfocusedBorderColor = Color.LightGray,
                        cursorColor = ApplyTeal
                    )
                )

                Spacer(Modifier.height(18.dp))

                // Selected Aid Programme
                Text(
                    text = "Selected Aid Programme",
                    color = ApplyDarkText,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = if (
                        application.selectedProgramme.isBlank()
                    ) {
                        "No programme selected yet"
                    } else {
                        application.selectedProgramme
                    },
                    color = ApplyTeal,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(18.dp))

                // Reason for Applying
                Text(
                    text = "Reason for Applying",
                    color = ApplyDarkText,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = application.reasonForApplying,
                    onValueChange =
                        aidViewModel::updateReason,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    placeholder = {
                        Text("Briefly explain why you need assistance")
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ApplyTeal,
                        unfocusedBorderColor = Color.LightGray,
                        cursorColor = ApplyTeal
                    )
                )

                Spacer(Modifier.height(16.dp))

                // Validation message
                if (!isFormValid) {
                    Text(
                        text = "Please complete all required information before continuing.",
                        color = ApplySubText,
                        fontSize = 12.sp
                    )
                }

                Spacer(Modifier.height(16.dp))

                // Preview button
                Button(
                    onClick = onPreviewClick,
                    enabled = isFormValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ApplyTeal,
                        disabledContainerColor = Color.LightGray
                    )
                ) {
                    Text(
                        text = "Preview Application",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Return to Aid Programmes
            Button(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = ApplyTeal
                )
            ) {
                Text("Back to Aid Programmes")
            }
        }
    }
}
