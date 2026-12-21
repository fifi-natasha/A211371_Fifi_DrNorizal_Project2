
package com.example.a211371_fifi_norizal_lab4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.ui.res.painterResource


private val ProgrammeTeal = Color(0xFF24594F)
private val ProgrammeCream = Color(0xFFF8F2E8)
private val ProgrammeCoral = Color(0xFFFFE5DC)
private val ProgrammeDarkText = Color(0xFF292929)

@Composable
fun AidProgrammesScreen(
    onBackClick: () -> Unit,
    onApplyClick: (String) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = ProgrammeCream
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.arrow_back),
                contentDescription = "Back to Home",
                modifier = Modifier
                    .clickable { onBackClick() }
                    .padding(8.dp)
                    .size(24.dp)
            )

            Text(
                text = "Aid Programmes",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = ProgrammeTeal
            )

            Text(
                text = "Explore different types of assistance and choose one to learn more or begin an application.",
                fontSize = 14.sp,
                color = ProgrammeDarkText
            )

            // Information banner using the original BantuKu teal
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        ProgrammeTeal,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(18.dp)
            ) {
                Text(
                    text = "SUPPORT STARTS HERE",
                    color = ProgrammeCoral,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "Find support for everyday needs",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "Choose a category below to continue.",
                    color = Color.White,
                    fontSize = 13.sp
                )
            }

            ProgrammeCard(
                icon = "🍚",
                title = "Food Assistance",
                description = "Explore support options for essential food and household needs.",
                onApplyClick = { onApplyClick("Food Assistance") }
            )

            ProgrammeCard(
                icon = "🎓",
                title = "Education Assistance",
                description = "Explore possible support for school-related expenses and learning needs.",
                onApplyClick = { onApplyClick("Education Assistance") }
            )

            ProgrammeCard(
                icon = "🏠",
                title = "Housing Assistance",
                description = "Learn about possible support for housing and basic living expenses.",
                onApplyClick = { onApplyClick("Housing Assistance") }
            )

            ProgrammeCard(
                icon = "💚",
                title = "Financial Assistance",
                description = "Explore financial support options for eligible individuals and families.",
                onApplyClick = { onApplyClick("Financial Assistance") }
            )

            Text(
                text = "Note: These are example categories for the BantuKu coursework prototype, not confirmed government programmes. Actual eligibility and availability should be verified with the relevant provider.",
                fontSize = 12.sp,
                color = ProgrammeDarkText,
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun ProgrammeCard(
    icon: String,
    title: String,
    description: String,
    onApplyClick: () -> Unit
) {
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = icon,
                    fontSize = 30.sp,
                    modifier = Modifier.size(44.dp)
                )

                Column(
                    modifier = Modifier.padding(start = 10.dp)
                ) {
                    Text(
                        text = title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = ProgrammeTeal
                    )

                    Text(
                        text = "Assistance category",
                        fontSize = 12.sp,
                        color = ProgrammeDarkText
                    )
                }
            }

            Text(
                text = description,
                fontSize = 13.sp,
                color = ProgrammeDarkText
            )

            Button(
                onClick = onApplyClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ProgrammeTeal
                )
            ) {
                Text("Choose This Programme")
            }
        }
    }
}
