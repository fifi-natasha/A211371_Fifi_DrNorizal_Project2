
package com.example.a211371_fifi_norizal_lab4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ProfileTeal = Color(0xFF24594F)
private val ProfileCream = Color(0xFFF8F2E8)
private val ProfileCoral = Color(0xFFFFE5DC)
private val ProfileDark = Color(0xFF292929)

@Composable
fun ProfileScreen(
    onBackClick: () -> Unit,
    onMyApplicationsClick: () -> Unit
) {
    var name by remember { mutableStateOf("Fifi Norizal") }
    var email by remember { mutableStateOf("fifi@example.com") }
    var phone by remember { mutableStateOf("0123456789") }
    var address by remember { mutableStateOf("Klang, Selangor") }

    var editMode by remember { mutableStateOf(false) }
    var savedMessage by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfileCream)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Back Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBackClick) {
                Text(
                    text = "← Back",
                    color = ProfileTeal,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Profile Header
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(ProfileTeal, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "F",
                color = Color.White,
                fontSize = 42.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "My Profile",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileTeal
        )

        Text(
            text = "Manage your personal information",
            fontSize = 14.sp,
            color = ProfileDark
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Personal Information Card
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
                    text = "Personal Information",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileTeal
                )

                Spacer(modifier = Modifier.height(16.dp))

                ProfileField(
                    label = "Full Name",
                    value = name,
                    editable = editMode,
                    onValueChange = { name = it }
                )

                ProfileField(
                    label = "Email Address",
                    value = email,
                    editable = editMode,
                    onValueChange = { email = it }
                )

                ProfileField(
                    label = "Phone Number",
                    value = phone,
                    editable = editMode,
                    onValueChange = { phone = it }
                )

                ProfileField(
                    label = "Home Address",
                    value = address,
                    editable = editMode,
                    onValueChange = { address = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (editMode) {
                            savedMessage = true
                            editMode = false
                        } else {
                            editMode = true
                            savedMessage = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ProfileTeal
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (editMode) "Save Profile"
                        else "Edit Profile",
                        color = Color.White
                    )
                }

                if (savedMessage) {
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Profile updated successfully!",
                        color = ProfileTeal,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // My Applications Shortcut
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = ProfileCoral
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "My Applications",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileDark
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "View your submitted aid applications.",
                    color = ProfileDark
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onMyApplicationsClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ProfileTeal
                    )
                ) {
                    Text("View Applications")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "BantuKu • Helping Communities",
            fontSize = 12.sp,
            color = ProfileDark
        )
    }
}

@Composable
fun ProfileField(
    label: String,
    value: String,
    editable: Boolean,
    onValueChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp)
    ) {
        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            color = ProfileDark,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = editable,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ProfileTeal,
                unfocusedBorderColor = Color.LightGray,
                focusedLabelColor = ProfileTeal
            )
        )
    }
}
