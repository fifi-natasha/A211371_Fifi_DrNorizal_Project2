
package com.example.a211371_fifi_norizal_lab4

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211371_fifi_norizal_lab4.R.drawable.community_aid

private val BantuTeal = Color(0xFF24594F)
private val BantuCream = Color(0xFFF8F2E8)
private val BantuLightCoral = Color(0xFFFFE5DC)
private val BantuDarkText = Color(0xFF292929)
private val BantuSubText = Color(0xFFB56B5D)

@Composable
fun HomeScreen(
    onProgrammesClick: () -> Unit,
    onEligibilityClick: () -> Unit,
    onProfileClick: () -> Unit,
    onCommunityAidClick: () -> Unit,
    onNearbyAidClick: () -> Unit,
    onMyApplicationsClick: () -> Unit

) {

    var searchQuery by remember { mutableStateOf("") }
    var searchResult by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BantuCream)
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            // BantuKu logo and heading
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        vertical = 24.dp,
                        horizontal = 20.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(R.drawable.bantuku),
                    contentDescription = "BantuKu logo",
                    modifier = Modifier.size(54.dp)
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "BantuKu",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = BantuTeal
                )

                Spacer(Modifier.height(2.dp))

                Text(
                    text = "Find the Help You Need",
                    fontSize = 13.sp,
                    color = BantuDarkText
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "SUPPORT FOR EVERYONE",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = BantuSubText
                )
            }

            // Announcement banner
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BantuTeal)
                    .padding(20.dp)
            ) {

                Text(
                    text = "LATEST INFORMATION",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = BantuLightCoral
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Help is available",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "Learn about aid programs and how to apply.",
                    fontSize = 13.sp,
                    color = Color.White
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                // Search assistance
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
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Find Suitable Assistance",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = BantuTeal,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            text = "Explore financial and welfare aid",
                            fontSize = 13.sp,
                            color = BantuDarkText,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(16.dp))

                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = {
                                searchQuery = it
                            },
                            label = {
                                Text("Search assistance")
                            },
                            placeholder = {
                                Text("e.g. food aid, education")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        Spacer(Modifier.height(12.dp))

                        Button(
                            onClick = {
                                searchResult = searchQuery.trim()
                            },
                            enabled = searchQuery.isNotBlank(),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BantuTeal
                            )
                        ) {
                            Text("Search")
                        }

                        if (searchResult.isNotBlank()) {
                            Spacer(Modifier.height(10.dp))

                            Text(
                                text = "Showing results for: $searchResult",
                                color = BantuTeal,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                // First row of service cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // Opens Eligibility Guide
                    ServiceCard(
                        title = "Eligibility\nRequirements",
                        iconRes = R.drawable.checklist,
                        modifier = Modifier.weight(1f),
                        onClick = onEligibilityClick
                    )

                    // Opens Aid Programmes
                    ServiceCard(
                        title = "Aid Programmes",
                        iconRes = R.drawable.volunteer_activism,
                        modifier = Modifier.weight(1f),
                        onClick = onProgrammesClick
                    )
                }

                // Second row of service cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // Keep original Nearby Aid Centres card
                    ServiceCard(
                        title = "Nearby Aid Centres",
                        iconRes = R.drawable.location_on,
                        modifier = Modifier.weight(1f),
                        onClick = onNearbyAidClick
                    )

                    // New My Applications shortcut
                    ServiceCard(
                        title = "My Applications",
                        iconRes = R.drawable.description,
                        modifier = Modifier.weight(1f),
                        onClick = onMyApplicationsClick
                    )
                }
                // Third row: Community Aid
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ServiceCard(
                        title = "Community Aid",
                        iconRes = community_aid,
                        modifier = Modifier.weight(1f),
                        onClick = onCommunityAidClick
                    )
                }

                Text(
                    text = "Popular Assistance",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BantuTeal
                )

                ExpandableAidCard()
            }
        }

        // Bottom navigation bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Home",
                fontWeight = FontWeight.Bold,
                color = BantuTeal
            )

            Text(
                text = "Guides",
                color = BantuDarkText,
                modifier = Modifier.clickable {
                    onEligibilityClick()
                }
            )

            Text(
                text = "Profile",
                color = BantuDarkText,
                modifier = Modifier.clickable {
                    onProfileClick()
                }
            )
        }
    }
}

// Reusable service card
@Composable
fun ServiceCard(
    title: String,
    iconRes: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {

    Card(
        modifier = modifier
            .height(120.dp)
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(id = iconRes),
                contentDescription = title,
                modifier = Modifier.size(34.dp),
                colorFilter = ColorFilter.tint(BantuTeal)
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = BantuTeal,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Expandable financial aid information
@Composable
fun ExpandableAidCard() {

    var isExpanded by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable {
                isExpanded = !isExpanded
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = BantuLightCoral
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Financial Aid Guide",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = BantuTeal
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = if (isExpanded) {
                    "Tap to hide details ▲"
                } else {
                    "Tap to view details ▼"
                },
                fontSize = 13.sp,
                color = BantuDarkText
            )

            if (isExpanded) {

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Learn about eligibility and documents needed to apply.",
                    fontSize = 13.sp,
                    color = BantuDarkText
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Example documents:",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = BantuTeal
                )

                Text(
                    text = "• MyKad\n• Income information\n• Supporting documents",
                    fontSize = 13.sp,
                    color = BantuDarkText
                )
            }
        }
    }
}
