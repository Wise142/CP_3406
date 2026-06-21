package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.NutritionRepository
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.DisplayMode
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.FoodLogItem
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.GoalType
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.NutritionItem
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.model.ReminderTone
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.di.AppModule
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.util.ProteinStatusHelper
import kotlinx.coroutines.launch

class ProteinViewModel(private val repository: NutritionRepository) : ViewModel() {

    var dailyProteinGoal by mutableStateOf(120.0)
        private set

    var proteinEatenToday by mutableStateOf(0.0)
        private set

    var caloriesEatenToday by mutableStateOf(0.0)
        private set

    var carbsEatenToday by mutableStateOf(0.0)
        private set

    var fatEatenToday by mutableStateOf(0.0)
        private set

    var searchText by mutableStateOf("")
        private set

    var currentNutritionResult by mutableStateOf<NutritionItem?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var selectedGoalType by mutableStateOf(GoalType.MAINTAIN)
        private set

    var selectedDisplayMode by mutableStateOf(DisplayMode.PROTEIN_CALORIES)
        private set

    var selectedReminderTone by mutableStateOf(ReminderTone.SIMPLE)
        private set

    val foodLogList = mutableStateListOf<FoodLogItem>()

    var confirmationMessage by mutableStateOf<String?>(null)
        private set

    fun updateSearchText(text: String) {
        searchText = text
    }

    fun searchFood() {
        val query = searchText.trim()
        if (query.isEmpty()) {
            errorMessage = "Please enter a food name."
            currentNutritionResult = null
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            currentNutritionResult = null
            
            repository.getNutritionInfo(query).fold(
                onSuccess = { result ->
                    if (result != null) {
                        currentNutritionResult = result
                    } else {
                        errorMessage = "No food found. Try another food."
                    }
                },
                onFailure = { throwable ->
                    errorMessage = throwable.message ?: "Could not load nutrition data. Showing demo data if available."
                }
            )
            isLoading = false
        }
    }

    fun addCurrentFoodToToday() {
        val item = currentNutritionResult ?: return
        
        proteinEatenToday += item.protein
        caloriesEatenToday += item.calories
        carbsEatenToday += item.carbohydrates ?: 0.0
        fatEatenToday += item.fat ?: 0.0
        
        foodLogList.add(
            FoodLogItem(
                name = item.name,
                protein = item.protein,
                calories = item.calories,
                carbohydrates = item.carbohydrates,
                fat = item.fat
            )
        )
        
        confirmationMessage = "Added ${item.name} (+${item.protein.toInt()}g Protein) to today's log."
        
        // Clear search and result
        searchText = ""
        currentNutritionResult = null
    }

    fun quickAddFood(name: String, protein: Double, calories: Double, carbs: Double?, fat: Double?) {
        proteinEatenToday += protein
        caloriesEatenToday += calories
        carbsEatenToday += carbs ?: 0.0
        fatEatenToday += fat ?: 0.0
        
        foodLogList.add(
            FoodLogItem(
                name = name,
                protein = protein,
                calories = calories,
                carbohydrates = carbs,
                fat = fat
            )
        )
        
        confirmationMessage = "Added $name (+${protein.toInt()}g Protein) to today's log."
    }

    fun removeFoodLogItem(item: FoodLogItem) {
        if (foodLogList.remove(item)) {
            proteinEatenToday = (proteinEatenToday - item.protein).coerceAtLeast(0.0)
            caloriesEatenToday = (caloriesEatenToday - item.calories).coerceAtLeast(0.0)
            carbsEatenToday = (carbsEatenToday - (item.carbohydrates ?: 0.0)).coerceAtLeast(0.0)
            fatEatenToday = (fatEatenToday - (item.fat ?: 0.0)).coerceAtLeast(0.0)
            confirmationMessage = "Removed ${item.name} from today's log."
        }
    }

    fun resetToday() {
        proteinEatenToday = 0.0
        caloriesEatenToday = 0.0
        carbsEatenToday = 0.0
        fatEatenToday = 0.0
        foodLogList.clear()
        currentNutritionResult = null
        searchText = ""
        errorMessage = null
        confirmationMessage = "Cleared today's progress and log."
    }

    fun updateProteinGoal(goal: Double) {
        if (goal <= 0) {
            errorMessage = "Goal must be more than 0."
            return
        }
        dailyProteinGoal = goal
    }

    fun updateGoalType(goalType: GoalType) {
        selectedGoalType = goalType
        dailyProteinGoal = goalType.defaultGoal
    }

    fun updateDisplayMode(displayMode: DisplayMode) {
        selectedDisplayMode = displayMode
    }

    fun updateReminderTone(tone: ReminderTone) {
        selectedReminderTone = tone
    }

    fun resetSettings() {
        dailyProteinGoal = 120.0
        selectedGoalType = GoalType.MAINTAIN
        selectedDisplayMode = DisplayMode.PROTEIN_CALORIES
        selectedReminderTone = ReminderTone.SIMPLE
        confirmationMessage = "Settings reset to defaults."
    }

    fun getRemainingProtein(): Double {
        return (dailyProteinGoal - proteinEatenToday).coerceAtLeast(0.0)
    }

    fun getProgress(): Float {
        if (dailyProteinGoal <= 0) return 0f
        return (proteinEatenToday / dailyProteinGoal).toFloat().coerceIn(0f, 1f)
    }

    fun getStatusMessage(): String {
        return ProteinStatusHelper.getStatusMessage(getProgress().toDouble())
    }

    fun getSmartSuggestion(): String {
        return ProteinStatusHelper.getSmartSuggestion(getRemainingProtein(), selectedReminderTone)
    }

    fun clearConfirmationMessage() {
        confirmationMessage = null
    }

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ProteinViewModel(AppModule.nutritionRepository) as T
            }
        }
    }
}
