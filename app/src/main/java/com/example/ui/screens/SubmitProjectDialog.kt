package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.GoldPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmitProjectDialog(
    onDismiss: () -> Unit,
    onSubmit: (
        challengeId: String,
        title: String,
        tagline: String,
        description: String,
        teamName: String,
        authorName: String,
        revenue: Double,
        category: String,
        techStackTags: String,
        demoUrl: String
    ) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var tagline by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var teamName by remember { mutableStateOf("") }
    var authorName by remember { mutableStateOf("") }
    var revenueText by remember { mutableStateOf("0") }
    var techStackTags by remember { mutableStateOf("Base44, Kotlin, AI") }
    var demoUrl by remember { mutableStateOf("https://base44.app") }

    val categories = listOf("SaaS / Fullstack", "Esports & Gaming", "Artificial Intelligence")
    var categoryExpanded by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf(categories[0]) }

    val challengeIds = listOf("c1", "c2", "c3")
    val challengeTitles = listOf(
        "$0 to $1K Base44 SaaS Challenge",
        "League of Legends Champion Tool Hackathon",
        "AI Agent Mobile Showcase 2026"
    )
    var challengeExpanded by remember { mutableStateOf(false) }
    var selectedChallengeIndex by remember { mutableStateOf(0) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .testTag("submit_project_dialog")
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.RocketLaunch,
                            contentDescription = "Submit",
                            tint = GoldPrimary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Submit Your Champion Build",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_submit_dialog_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Select Challenge Dropdown
                Text(
                    text = "Select Target Challenge",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                ExposedDropdownMenuBox(
                    expanded = challengeExpanded,
                    onExpandedChange = { challengeExpanded = !challengeExpanded }
                ) {
                    OutlinedTextField(
                        value = challengeTitles[selectedChallengeIndex],
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = challengeExpanded) },
                        colors = OutlinedTextFieldDefaults.colors(),
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = challengeExpanded,
                        onDismissRequest = { challengeExpanded = false }
                    ) {
                        challengeTitles.forEachIndexed { index, title ->
                            DropdownMenuItem(
                                text = { Text(title) },
                                onClick = {
                                    selectedChallengeIndex = index
                                    challengeExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // App Title
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("App / Project Title") },
                    placeholder = { Text("e.g., PulseAnalytics AI") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("submit_title_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Tagline
                OutlinedTextField(
                    value = tagline,
                    onValueChange = { tagline = it },
                    label = { Text("One-Line Tagline") },
                    placeholder = { Text("e.g., Real-time AI feedback summarizer") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("submit_tagline_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Team Name & Author Name Row
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = teamName,
                        onValueChange = { teamName = it },
                        label = { Text("Team Name") },
                        placeholder = { Text("Team Apex") },
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("submit_team_input")
                    )
                    OutlinedTextField(
                        value = authorName,
                        onValueChange = { authorName = it },
                        label = { Text("Creator / Author") },
                        placeholder = { Text("Alex Rivera") },
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("submit_author_input")
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Revenue ($ MRR) & Category
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = revenueText,
                        onValueChange = { revenueText = it },
                        label = { Text("Revenue / MRR ($)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("submit_revenue_input")
                    )

                    ExposedDropdownMenuBox(
                        expanded = categoryExpanded,
                        onExpandedChange = { categoryExpanded = !categoryExpanded },
                        modifier = Modifier.weight(1f)
                    ) {
                        OutlinedTextField(
                            value = selectedCategory,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Category") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                            modifier = Modifier.menuAnchor().fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = categoryExpanded,
                            onDismissRequest = { categoryExpanded = false }
                        ) {
                            categories.forEach { cat ->
                                DropdownMenuItem(
                                    text = { Text(cat) },
                                    onClick = {
                                        selectedCategory = cat
                                        categoryExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Tech Stack Tags
                OutlinedTextField(
                    value = techStackTags,
                    onValueChange = { techStackTags = it },
                    label = { Text("Tech Stack (Comma Separated)") },
                    placeholder = { Text("Base44, Kotlin, Stripe, Gemini AI") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("submit_techstack_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Demo URL
                OutlinedTextField(
                    value = demoUrl,
                    onValueChange = { demoUrl = it },
                    label = { Text("App Demo URL") },
                    placeholder = { Text("https://mychampionsapp.base44.app") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("submit_demourl_input")
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Full Description
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Project Description") },
                    placeholder = { Text("Describe core features, problem solved, and traction...") },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("submit_description_input")
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val revVal = revenueText.toDoubleOrNull() ?: 0.0
                            onSubmit(
                                challengeIds[selectedChallengeIndex],
                                title,
                                tagline,
                                description,
                                teamName,
                                authorName,
                                revVal,
                                selectedCategory,
                                techStackTags,
                                demoUrl
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = GoldPrimary),
                        modifier = Modifier.testTag("confirm_submit_project_button")
                    ) {
                        Text("Publish Entry", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            }
        }
    }
}
