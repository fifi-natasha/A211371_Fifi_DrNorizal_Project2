package com.example.a211371_fifi_norizal_lab4

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val CommunityTeal = Color(0xFF24594F)
private val CommunityCream = Color(0xFFF8F2E8)
private val CommunityCoral = Color(0xFFFFE5DC)
private val CommunityDark = Color(0xFF292929)

@Composable
fun CommunityAidScreen(
    onBackClick: () -> Unit
) {
    val repository = remember {
        CommunityAidRepository()
    }

    val coroutineScope = rememberCoroutineScope()

    var aidList by remember {
        mutableStateOf<List<CommunityAid>>(emptyList())
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    var showAddDialog by remember {
        mutableStateOf(false)
    }

    var isSubmitting by remember {
        mutableStateOf(false)
    }

    var successMessage by remember {
        mutableStateOf("")
    }

    var newAidName by remember {
        mutableStateOf("")
    }

    var newAidCategory by remember {
        mutableStateOf("")
    }

    var newAidLocation by remember {
        mutableStateOf("")
    }

    var newAidDescription by remember {
        mutableStateOf("")
    }

    var newAidLatitude by remember {
        mutableStateOf("")
    }

    var newAidLongitude by remember {
        mutableStateOf("")
    }

    var formError by remember {
        mutableStateOf("")
    }

    // Load data from Firestore using Firebase SDK
    fun loadCommunityAid() {
        isLoading = true
        errorMessage = ""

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

    // Load data from Firestore using Retrofit REST API
    fun loadCommunityAidFromApi() {
        isLoading = true
        errorMessage = ""
        successMessage = ""

        coroutineScope.launch {
            try {
                val result = repository.getCommunityAidFromApi()
                aidList = result
                isLoading = false
                successMessage = "Community aid loaded using REST API!"
            } catch (exception: Exception) {
                isLoading = false
                errorMessage = exception.message
                    ?: "Failed to load community aid using REST API"
            }
        }
    }

    LaunchedEffect(Unit) {
        loadCommunityAid()
    }

    // Add new data dialog
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = {
                if (!isSubmitting) {
                    showAddDialog = false
                }
            },
            containerColor = CommunityCream,
            title = {
                Text(
                    text = "Add Community Aid",
                    color = CommunityTeal,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = newAidName,
                        onValueChange = {
                            newAidName = it
                        },
                        label = {
                            Text("Aid Name")
                        },
                        placeholder = {
                            Text("e.g. Food Aid")
                        },
                        singleLine = true,
                        enabled = !isSubmitting,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CommunityTeal,
                            focusedLabelColor = CommunityTeal
                        )
                    )

                    OutlinedTextField(
                        value = newAidCategory,
                        onValueChange = {
                            newAidCategory = it
                        },
                        label = {
                            Text("Category")
                        },
                        placeholder = {
                            Text("e.g. Food, Financial, Medical")
                        },
                        singleLine = true,
                        enabled = !isSubmitting,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CommunityTeal,
                            focusedLabelColor = CommunityTeal
                        )
                    )

                    OutlinedTextField(
                        value = newAidLocation,
                        onValueChange = {
                            newAidLocation = it
                        },
                        label = {
                            Text("Location")
                        },
                        placeholder = {
                            Text("e.g. Klang")
                        },
                        singleLine = true,
                        enabled = !isSubmitting,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CommunityTeal,
                            focusedLabelColor = CommunityTeal
                        )
                    )

                    OutlinedTextField(
                        value = newAidDescription,
                        onValueChange = {
                            newAidDescription = it
                        },
                        label = {
                            Text("Description")
                        },
                        placeholder = {
                            Text("Describe the assistance available")
                        },
                        minLines = 3,
                        enabled = !isSubmitting,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CommunityTeal,
                            focusedLabelColor = CommunityTeal
                        )
                    )

                    OutlinedTextField(
                        value = newAidLatitude,
                        onValueChange = { newAidLatitude = it },
                        label = { Text("Latitude") },
                        placeholder = { Text("e.g. 3.1390") },
                        singleLine = true,
                        enabled = !isSubmitting,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CommunityTeal,
                            focusedLabelColor = CommunityTeal
                        )
                    )

                    OutlinedTextField(
                        value = newAidLongitude,
                        onValueChange = { newAidLongitude = it },
                        label = { Text("Longitude") },
                        placeholder = { Text("e.g. 101.6869") },
                        singleLine = true,
                        enabled = !isSubmitting,
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CommunityTeal,
                            focusedLabelColor = CommunityTeal
                        )
                    )

                    if (formError.isNotEmpty()) {
                        Text(
                            text = formError,
                            color = Color.Red,
                            fontSize = 13.sp
                        )
                    }

                    if (isSubmitting) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = CommunityTeal
                            )

                            Text(
                                text = "Saving to Firebase...",
                                color = CommunityDark
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (
                            newAidName.isBlank() ||
                            newAidCategory.isBlank() ||
                            newAidLocation.isBlank() ||
                            newAidDescription.isBlank() ||
                            newAidLatitude.isBlank() ||
                            newAidLongitude.isBlank()
                        ) {
                            formError = "Please fill in all fields."
                        } else {
                            val latitude = newAidLatitude.toDoubleOrNull()
                            val longitude = newAidLongitude.toDoubleOrNull()

                            if (latitude == null || longitude == null ||
                                latitude !in -90.0..90.0 ||
                                longitude !in -180.0..180.0
                            ) {
                                formError = "Please enter valid latitude and longitude."
                            } else {
                                formError = ""
                                isSubmitting = true

                                repository.addCommunityAid(
                                    name = newAidName.trim(),
                                    category = newAidCategory.trim(),
                                    location = newAidLocation.trim(),
                                    description = newAidDescription.trim(),
                                    latitude = latitude,
                                    longitude = longitude,

                                    onSuccess = {
                                        isSubmitting = false
                                        showAddDialog = false

                                        newAidName = ""
                                        newAidCategory = ""
                                        newAidLocation = ""
                                        newAidDescription = ""
                                        newAidLatitude = ""
                                        newAidLongitude = ""

                                        successMessage =
                                            "Community aid added successfully!"

                                        loadCommunityAid()
                                    },

                                    onError = { error ->
                                        isSubmitting = false
                                        formError = error
                                    }
                                )
                            }
                        }
                    },
                    enabled = !isSubmitting,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CommunityTeal
                    )
                ) {
                    Text("Submit Aid")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showAddDialog = false
                        formError = ""
                    },
                    enabled = !isSubmitting
                ) {
                    Text(
                        text = "Cancel",
                        color = CommunityTeal
                    )
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CommunityCream)
    ) {

        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .size(48.dp)
                    .background(CommunityCoral, CircleShape)
            ) {
                Image(
                    painter = painterResource(
                        id = R.drawable.arrow_back
                    ),
                    contentDescription = "Back"
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "Community Aid",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = CommunityTeal
                )

                Text(
                    text = "Support shared by our community",
                    fontSize = 12.sp,
                    color = CommunityDark
                )
            }
        }

        // Intro banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = CommunityTeal
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Together, We Can Help",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Explore assistance programmes and support available from the community.",
                    fontSize = 14.sp,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Available Aid title and Add button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Available Assistance",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = CommunityTeal
            )

            Button(
                onClick = {
                    loadCommunityAidFromApi()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4267A9)
                ),
                contentPadding = PaddingValues(
                    horizontal = 10.dp,
                    vertical = 8.dp
                )
            ) {
                Text(
                    text = "REST API",
                    fontSize = 12.sp
                )
            }

            Button(
                onClick = {
                    formError = ""
                    successMessage = ""
                    showAddDialog = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = CommunityTeal
                ),
                contentPadding = PaddingValues(
                    horizontal = 14.dp,
                    vertical = 8.dp
                )
            ) {
                Text(
                    text = "+ Add Aid",
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Success message
        if (successMessage.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CommunityCoral
                )
            ) {
                Text(
                    text = successMessage,
                    modifier = Modifier.padding(14.dp),
                    color = CommunityTeal,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }

        // Aid list
        when {
            isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(30.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(
                        color = CommunityTeal
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Loading community aid...",
                        color = CommunityDark
                    )
                }
            }

            errorMessage.isNotEmpty() -> {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = CommunityCoral
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Unable to load aid programmes:\n$errorMessage",
                            color = CommunityDark
                        )

                        Button(
                            onClick = {
                                loadCommunityAid()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CommunityTeal
                            )
                        ) {
                            Text("Retry")
                        }
                    }
                }
            }

            aidList.isEmpty() -> {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Text(
                        text = "No community aid programmes available yet.",
                        modifier = Modifier.padding(20.dp),
                        color = CommunityDark
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(
                        bottom = 24.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(aidList) { aid ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 3.dp
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = aid.name,
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CommunityTeal
                                )

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(50.dp),
                                        color = CommunityCoral
                                    ) {
                                        Text(
                                            text = aid.category,
                                            modifier = Modifier.padding(
                                                horizontal = 12.dp,
                                                vertical = 6.dp
                                            ),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = CommunityTeal
                                        )
                                    }

                                    Text(
                                        text = aid.location,
                                        fontSize = 13.sp,
                                        color = CommunityDark
                                    )
                                }

                                HorizontalDivider(
                                    color = CommunityCream
                                )

                                Text(
                                    text = aid.description,
                                    fontSize = 15.sp,
                                    color = CommunityDark,
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
