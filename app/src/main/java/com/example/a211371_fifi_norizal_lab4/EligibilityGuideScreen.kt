
package com.example.a211371_fifi_norizal_lab4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val GuideTeal = Color(0xFF24594F)
private val GuideCream = Color(0xFFF8F2E8)
private val GuideCoral = Color(0xFFFFE5DC)
private val GuideDarkText = Color(0xFF292929)

@Composable
fun EligibilityGuideScreen(
    onBackClick: () -> Unit,
    onProgrammesClick: () -> Unit
) {

    // Checklist states
    var hasMyKad by rememberSaveable { mutableStateOf(false) }
    var hasIncomeInfo by rememberSaveable { mutableStateOf(false) }
    var hasSupportingDocs by rememberSaveable { mutableStateOf(false) }

    // Count completed items
    val completedCount = listOf(
        hasMyKad,
        hasIncomeInfo,
        hasSupportingDocs
    ).count { it }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = GuideCream
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Back button
            TextButton(onClick = onBackClick) {
                Text(
                    text = "← Back",
                    color = GuideTeal
                )
            }

            // Screen title
            Text(
                text = "Eligibility Guide",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = GuideTeal
            )

            Text(
                text = "Prepare your information before applying for aid.",
                fontSize = 14.sp,
                color = GuideDarkText
            )

            // General information card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = GuideTeal
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    Text(
                        text = "Before You Apply",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Text(
                        text = "Eligibility requirements depend on the aid provider and programme.",
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Text(
                        text = "Some programmes may consider household income, residency and personal circumstances.",
                        fontSize = 14.sp,
                        color = Color.White
                    )
                }
            }

            // Document checklist card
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
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Document Checklist",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = GuideTeal
                    )

                    Text(
                        text = "Tick the documents you have prepared.",
                        fontSize = 13.sp,
                        color = GuideDarkText
                    )

                    // MyKad checkbox
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = hasMyKad,
                            onCheckedChange = {
                                hasMyKad = it
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = GuideTeal
                            )
                        )

                        Text(
                            text = "Identification document (MyKad)",
                            color = GuideDarkText
                        )
                    }

                    // Income checkbox
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = hasIncomeInfo,
                            onCheckedChange = {
                                hasIncomeInfo = it
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = GuideTeal
                            )
                        )

                        Text(
                            text = "Income or household information",
                            color = GuideDarkText
                        )
                    }

                    // Supporting documents checkbox
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = hasSupportingDocs,
                            onCheckedChange = {
                                hasSupportingDocs = it
                            },
                            colors = CheckboxDefaults.colors(
                                checkedColor = GuideTeal
                            )
                        )

                        Text(
                            text = "Relevant supporting documents",
                            color = GuideDarkText
                        )
                    }

                    HorizontalDivider()

                    // Checklist progress
                    Text(
                        text = "$completedCount of 3 documents prepared",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = GuideTeal
                    )

                    LinearProgressIndicator(
                        progress = { completedCount / 3f },
                        modifier = Modifier.fillMaxWidth(),
                        color = GuideTeal,
                        trackColor = GuideCoral
                    )
                }
            }

            // Important note
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        GuideCoral,
                        RoundedCornerShape(12.dp)
                    )
                    .padding(16.dp)
            ) {
                Text(
                    text = "Important Note",
                    fontWeight = FontWeight.Bold,
                    color = GuideTeal
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = "This checklist is for preparation only. It does not confirm eligibility. Always check the official requirements of the aid provider.",
                    fontSize = 13.sp,
                    color = GuideDarkText
                )
            }

            // Navigate to Aid Programmes
            Button(
                onClick = onProgrammesClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GuideTeal
                )
            ) {
                Text(
                    text = "Explore Aid Programmes",
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
