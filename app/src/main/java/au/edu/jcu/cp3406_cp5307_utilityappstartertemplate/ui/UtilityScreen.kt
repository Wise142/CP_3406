package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui.components.*
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.viewmodel.ProteinViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun UtilityScreen(
    viewModel: ProteinViewModel,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }

    // React to confirmation messages in the ViewModel
    LaunchedEffect(viewModel.confirmationMessage) {
        viewModel.confirmationMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.clearConfirmationMessage()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Header Section
            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                Text(
                    text = "Protein Goal Tracker",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Track today’s protein at a glance",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            // 2. Protein Progress Card
            ProteinProgressCard(
                proteinEaten = viewModel.proteinEatenToday,
                dailyGoal = viewModel.dailyProteinGoal,
                remaining = viewModel.getRemainingProtein(),
                caloriesEaten = viewModel.caloriesEatenToday,
                carbsEaten = viewModel.carbsEatenToday,
                fatEaten = viewModel.fatEatenToday,
                progress = viewModel.getProgress(),
                statusMessage = viewModel.getStatusMessage(),
                displayMode = viewModel.selectedDisplayMode
            )

            // 3. Smart Suggestion Card
            SmartSuggestionCard(
                suggestion = viewModel.getSmartSuggestion()
            )

            // 4. Food Search Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Food Nutrition Search",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )

                    OutlinedTextField(
                        value = viewModel.searchText,
                        onValueChange = { viewModel.updateSearchText(it) },
                        placeholder = { Text("Search food, e.g. chicken breast, egg, milk") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        singleLine = true
                    )

                    Button(
                        onClick = { viewModel.searchFood() },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(text = "Check Nutrition")
                    }

                    // Loading State
                    if (viewModel.isLoading) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    // Error Handling State
                    viewModel.errorMessage?.let { error ->
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    // Result card when loaded
                    viewModel.currentNutritionResult?.let { result ->
                        NutritionResultCard(
                            item = result,
                            onAddToToday = { viewModel.addCurrentFoodToToday() }
                        )
                    }
                }
            }

            // 5. Quick Add Chips Section
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Quick Add Items",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        QuickAddChip(
                            name = "Egg",
                            proteinAmount = 6,
                            onClick = { viewModel.quickAddFood("Egg", 6.0, 78.0, 0.6, 5.0) }
                        )
                        QuickAddChip(
                            name = "Chicken",
                            proteinAmount = 31,
                            onClick = { viewModel.quickAddFood("Chicken Breast", 31.0, 165.0, 0.0, 3.6) }
                        )
                        QuickAddChip(
                            name = "Milk",
                            proteinAmount = 8,
                            onClick = { viewModel.quickAddFood("Milk", 8.0, 120.0, 12.0, 5.0) }
                        )
                        QuickAddChip(
                            name = "Tuna",
                            proteinAmount = 25,
                            onClick = { viewModel.quickAddFood("Tuna", 25.0, 132.0, 0.0, 1.0) }
                        )
                        QuickAddChip(
                            name = "Greek Yogurt",
                            proteinAmount = 10,
                            onClick = { viewModel.quickAddFood("Greek Yogurt", 10.0, 100.0, 4.0, 0.0) }
                        )
                    }
                }
            }

            // 6. Food Log Card
            FoodLogCard(
                logs = viewModel.foodLogList,
                displayMode = viewModel.selectedDisplayMode,
                onRemoveItem = { viewModel.removeFoodLogItem(it) }
            )

            // 7. Reset Section
            OutlinedButton(
                onClick = { viewModel.resetToday() },
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = "Reset")
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Reset Today's Progress", fontWeight = FontWeight.Bold)
            }
        }
    }
}
