package com.example.a216479_adlina_drnorizal_project2.data

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FoodEntry(val name: String, val calories: Int)

data class WorkoutEntry(
    val name: String,
    val duration: Int,
    val caloriesBurned: Int
)

data class UserProfile(
    val name: String = "ADELE",
    val email: String = "ADELE@aurahealth.com",
    val weight: Float = 50f,
    val height: Float = 160f,
    val age: Int = 24,
    val dailyCalorieGoal: Int = 1500,
    val dailyStepsGoal: Int = 8000,
    val waterGoal: Int = 8
)

sealed class ScanState {
    object Idle : ScanState()
    object Loading : ScanState()
    data class Success(val product: OpenFoodProduct) : ScanState()
    data class Error(val message: String) : ScanState()
    object NotFound : ScanState()
}

class AuraHealthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ReminderRepository
    private val profileDao: UserProfileDao
    private val foodLogDao: FoodLogDao

    val reminders: StateFlow<List<ReminderEntity>>
    val foodLog: StateFlow<List<FoodLogEntity>>
    val firestoreRepo = FirestoreRepository()

    var userProfile by mutableStateOf(UserProfile())
        private set

    var scanState by mutableStateOf<ScanState>(ScanState.Idle)
        private set

    val totalCaloriesFromDB: Int
        get() = foodLog.value.sumOf { it.calories }

    init {
        val db = AuraHealthDatabase.getDatabase(application)
        repository = ReminderRepository(db.reminderDao())
        profileDao = db.userProfileDao()
        foodLogDao = db.foodLogDao()

        foodLog = foodLogDao.getAll().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        reminders = repository.getAllReminders().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        viewModelScope.launch {
            repository.seedIfEmpty()
            val savedProfile = profileDao.getProfile()
            if (savedProfile != null) {
                userProfile = UserProfile(
                    name = savedProfile.name,
                    email = savedProfile.email,
                    weight = savedProfile.weight,
                    height = savedProfile.height,
                    age = savedProfile.age,
                    dailyCalorieGoal = savedProfile.dailyCalorieGoal,
                    dailyStepsGoal = savedProfile.dailyStepsGoal,
                    waterGoal = savedProfile.waterGoal
                )
            } else {
                profileDao.insert(
                    UserProfileEntity(
                        name = userProfile.name,
                        email = userProfile.email,
                        weight = userProfile.weight,
                        height = userProfile.height,
                        age = userProfile.age,
                        dailyCalorieGoal = userProfile.dailyCalorieGoal,
                        dailyStepsGoal = userProfile.dailyStepsGoal,
                        waterGoal = userProfile.waterGoal
                    )
                )
            }
        }
    }

    fun lookupBarcode(barcode: String) {
        viewModelScope.launch {
            scanState = ScanState.Loading
            try {
                val result = RetrofitInstance.api.getProduct(barcode)
                scanState = if (result.status == 1 && result.product != null) {
                    ScanState.Success(result)
                } else {
                    ScanState.NotFound
                }
            } catch (e: Exception) {
                scanState = ScanState.Error(e.message ?: "Network error")
            }
        }
    }

    fun resetScanState() {
        scanState = ScanState.Idle
    }

    fun saveFoodToLog(entity: FoodLogEntity) {
        viewModelScope.launch {
            foodLogDao.insert(entity)
        }
    }

    fun deleteFoodLog(id: Int) {
        viewModelScope.launch {
            foodLogDao.delete(id)
        }
    }

    fun shareToFirestore(
        name: String,
        brand: String,
        calories: Int,
        protein: Float,
        carbs: Float,
        fat: Float,
        barcode: String
    ) {
        viewModelScope.launch {
            firestoreRepo.shareFood(
                CommunityFood(
                    productName = name,
                    brand = brand,
                    calories = calories,
                    protein = protein,
                    carbs = carbs,
                    fat = fat,
                    barcode = barcode,
                    sharedBy = userProfile.name,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }

    fun toggleReminder(id: String, enabled: Boolean) {
        viewModelScope.launch {
            repository.setEnabled(id, enabled)
        }
    }

    fun updateProfile(updated: UserProfile) {
        userProfile = updated
        viewModelScope.launch {
            profileDao.insert(
                UserProfileEntity(
                    id = 1,
                    name = updated.name,
                    email = updated.email,
                    weight = updated.weight,
                    height = updated.height,
                    age = updated.age,
                    dailyCalorieGoal = updated.dailyCalorieGoal,
                    dailyStepsGoal = updated.dailyStepsGoal,
                    waterGoal = updated.waterGoal
                )
            )
        }
    }

    // In-memory workout + water
    var workoutEntries by mutableStateOf(listOf<WorkoutEntry>())
        private set

    var waterGlasses by mutableStateOf(0)
        private set

    val totalCaloriesConsumed: Int
        get() = totalCaloriesFromDB

    val totalCaloriesBurned: Int
        get() = workoutEntries.sumOf { it.caloriesBurned }

    fun addFood(entry: FoodEntry) {
        viewModelScope.launch {
            foodLogDao.insert(
                FoodLogEntity(
                    name = entry.name,
                    brand = "",
                    calories = entry.calories,
                    protein = 0f,
                    carbs = 0f,
                    fat = 0f,
                    barcode = "manual"
                )
            )
        }
    }

    fun addWorkout(entry: WorkoutEntry) {
        workoutEntries = workoutEntries + entry
    }

    fun addWater() {
        if (waterGlasses < userProfile.waterGoal) waterGlasses++
    }
}