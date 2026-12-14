package com.example.a216479_drnorizal_lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a216479_drnorizal_lab2.ui.theme.*

/* DATA CLASS FOR FOOD ENTRY */
data class FoodEntry(val name: String, val calories: Int)

/* MAIN ACTIVITY (APP ENTRY POINT) */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            a216479_drnorizal_lab2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/* PREVIEW (ANDROID STUDIO) */
@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    a216479_drnorizal_lab2Theme { MainScreen() }
}

/* MAIN SCREEN OVERALL LAYOUT */
@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    // 1. STATE VARIABLES
    var showAddFoodDialog by remember { mutableStateOf(false) }
    var foodEntries by remember {
        mutableStateOf(listOf(FoodEntry("dimsum", 0)))
    }

    // Dynamic calorie & nutrient calculations
    val targetCalories = 1250
    val totalCalories = foodEntries.sumOf { it.calories }
    val caloriePercent = (totalCalories.toFloat() / targetCalories).coerceIn(0f, 1f)

    val proteinPercent = (caloriePercent * 0.30f).coerceIn(0f, 1f)
    val fatsPercent    = (caloriePercent * 0.25f).coerceIn(0f, 1f)
    val carbsPercent   = (caloriePercent * 0.35f).coerceIn(0f, 1f)
    val fibrePercent   = (caloriePercent * 0.10f).coerceIn(0f, 1f)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(18.dp)
    ) {

        // Header (logo + title + notification)
        AppHeader()
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = BeigeSecondary, thickness = 1.dp)
        Spacer(modifier = Modifier.height(14.dp))

        // Top bar (profile + upgrade + date)
        TopBar()
        Spacer(modifier = Modifier.height(22.dp))

        // Section title
        Text(
            text = "Daily Metrics",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = EspressoText
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Dynamic Food tracking card
        TrackFoodCard(
            totalCalories  = totalCalories,
            targetCalories = targetCalories,
            proteinPercent = proteinPercent,
            fatsPercent    = fatsPercent,
            carbsPercent   = carbsPercent,
            fibrePercent   = fibrePercent,
            foodEntries    = foodEntries,
            onAddClick     = { showAddFoodDialog = true }
        )

        Spacer(modifier = Modifier.height(16.dp))
        // Tracker icons section
        TrackerList()
        Spacer(modifier = Modifier.weight(1f))
        // Bottom navigation
        BottomNav()
    }

    // 2. DIALOG POPUP FOR USER INPUT
    if (showAddFoodDialog) {
        AddFoodDialog(
            onDismiss = { showAddFoodDialog = false },
            onAddFood = { entry ->
                food = foodEntries + entry //Hold value
                showAddFoodDialog = false
            }
        )
    }
}

/* ADD FOOD DIALOG COMPONENT WITH GREY PLACEHOLDERS & RED ERROR VALIDATION */
@Composable
fun AddFoodDialog(onDismiss: () -> Unit, onAddFood: (FoodEntry) -> Unit) {
    var foodName by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = PureWhite,
        shape = RoundedCornerShape(22.dp),
        title = {
            Text(
                text = "Add Your Meal",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = EspressoText
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = foodName,
                    onValueChange = {
                        foodName = it
                        errorMessage = "" // Clears red error when typing
                    },
                    label = { Text("Name", color = SoftGrey) },
                    placeholder = { Text("e.g. Dimsum", color = Color.Gray) }, // Grey hint text
                    isError = errorMessage.isNotEmpty() && foodName.isBlank(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MochaPrimary,
                        unfocusedBorderColor = BeigeSecondary,
                        errorBorderColor = Color.Red,
                        errorLabelColor = Color.Red
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = calories,
                    onValueChange = {
                        calories = it
                        errorMessage = "" // Clears red error when typing
                    },
                    label = { Text("Calories", color = SoftGrey) },
                    placeholder = { Text("e.g. 120", color = Color.Gray) }, // Grey hint text
                    isError = errorMessage.isNotEmpty() && (calories.isBlank() || calories.toIntOrNull() == null),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MochaPrimary,
                        unfocusedBorderColor = BeigeSecondary,
                        errorBorderColor = Color.Red,
                        errorLabelColor = Color.Red
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                // Red Error Message Display
                if (errorMessage.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = errorMessage,
                        color = Color.Red,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel", color = SoftGrey, fontSize = 14.sp)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val cal = calories.toIntOrNull()
                            if (foodName.isBlank() || calories.isBlank()) {
                                errorMessage = "Please fill in all fields!"
                            } else if (cal == null || cal <= 0) {
                                errorMessage = "Please enter a valid calorie number!"
                            } else {
                                onAddFood(FoodEntry(foodName, cal))
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MochaPrimary),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text("Add Food", color = PureWhite, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        },
        confirmButton = {}
    )
}

/* APP HEADER SECTION */
@Composable
fun AppHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        // LEFT SIDE → Logo + App Name
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(MochaPrimary)
                    .border(2.dp, BeigeSecondary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MochaPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Favorite,
                        contentDescription = null,
                        tint = PureWhite,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "AuraHealth",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MochaPrimary,
                    letterSpacing = 0.3.sp
                )
                Text(
                    text = "Balance & Daily Habits",
                    fontSize = 11.sp,
                    color = SoftGrey,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // RIGHT SIDE → Notification Bell
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(PureWhite)
                .border(1.dp, BeigeSecondary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Notifications,
                contentDescription = "Notifications",
                tint = MochaPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/* TOP BAR (PROFILE + GO PREMIUM + DATE SELECTOR) */
@Composable
fun TopBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Profile Icon
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(BeigeSecondary)
                .border(2.dp, MochaPrimary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = "Profile",
                tint = MochaPrimary,
                modifier = Modifier.size(24.dp)
            )
        }

        // Upgrade Button
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(containerColor = MochaPrimary),
            shape = RoundedCornerShape(24.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Icon(
                Icons.Default.Star,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = GoldAccent
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text("Go Premium", fontSize = 14.sp, color = PureWhite, fontWeight = FontWeight.SemiBold)
        }

        // Date Dropdown
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(24.dp))
                .background(PureWhite)
                .border(1.dp, BeigeSecondary, RoundedCornerShape(24.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Today", fontSize = 14.sp, color = EspressoText, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = EspressoText,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

/* TRACK FOOD CARD */
@Composable
fun TrackFoodCard(
    totalCalories  : Int,
    targetCalories : Int,
    proteinPercent : Float,
    fatsPercent    : Float,
    carbsPercent   : Float,
    fibrePercent   : Float,
    foodEntries    : List<FoodEntry>,
    onAddClick     : () -> Unit
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(CreamBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Restaurant,
                        contentDescription = null,
                        tint = MochaPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Track Meals",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = EspressoText
                    )
                    Text("$totalCalories / $targetCalories Cal", fontSize = 14.sp, color = SoftGrey)
                }

                // Camera Icon
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(CreamBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.CameraAlt,
                        contentDescription = null,
                        tint = MochaPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))

                // Interactive Add Button
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.5.dp, MochaPrimary, RoundedCornerShape(10.dp))
                        .clickable { onAddClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add Food",
                        tint = MochaPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = CreamBackground,
                thickness = 1.dp
            )

            // Dynamic Nutrients Row 1
            Row(modifier = Modifier.fillMaxWidth()) {
                NutrientItem("Protein", "${(proteinPercent * 100).toInt()}%", proteinPercent, modifier = Modifier.weight(1f))
                NutrientItem("Fats", "${(fatsPercent * 100).toInt()}%", fatsPercent, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(10.dp))

            // Dynamic Nutrients Row 2
            Row(modifier = Modifier.fillMaxWidth()) {
                NutrientItem("Carbs", "${(carbsPercent * 100).toInt()}%", carbsPercent, modifier = Modifier.weight(1f))
                NutrientItem("Fibre", "${(fibrePercent * 100).toInt()}%", fibrePercent, modifier = Modifier.weight(1f))
            }

            // Display Recently Added Meal
            if (foodEntries.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = CreamBackground, thickness = 1.dp)
                Spacer(modifier = Modifier.height(8.dp))
                val last = foodEntries.last()
                Text(
                    text = "Recently Added: ${last.name} (${last.calories} Cal)",
                    fontSize = 14.sp,
                    color = EspressoText,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

/* NUTRIENT ITEM COMPONENT */
@Composable
fun NutrientItem(label: String, value: String, progress: Float = 0f, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(end = 12.dp)) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, fontSize = 14.sp, color = SoftGrey)
            Text(value, fontSize = 14.sp, color = MochaPrimary, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(6.dp))

        // Progress Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(BeigeSecondary)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .height(6.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MochaPrimary)
            )
        }
    }
}

/* TRACKER LIST SECTION */
@Composable
fun TrackerList() {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                TrackerIconItem("Weight",  "0 kg",      Icons.Default.Scale)
                TrackerIconItem("Workout", "247 cal",   Icons.Default.FitnessCenter)
                TrackerIconItem("Steps",   "Auto",      Icons.AutoMirrored.Filled.DirectionsRun)
                TrackerIconItem("Sleep",   "Set Goal",  Icons.Default.Bedtime)
                TrackerIconItem("Water",   "7 glasses", Icons.Default.WaterDrop)
            }
            Spacer(modifier = Modifier.height(10.dp))
            TextButton(onClick = {}) {
                Text(
                    text = "View All Trackers",
                    fontSize = 13.sp,
                    color = MochaPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = MochaPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

/* TRACKER ICON ITEM */
@Composable
fun TrackerIconItem(title: String, subtitle: String, icon: ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(CreamBackground)
                .border(1.dp, BeigeSecondary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                icon,
                contentDescription = title,
                tint = MochaPrimary,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = title,
            fontSize = 13.sp,
            color = EspressoText,
            fontWeight = FontWeight.SemiBold
        )

        Text(
            text = subtitle,
            fontSize = 12.sp,
            color = SoftGrey
        )
    }
}

/* BOTTOM NAVIGATION BAR */
@Composable
fun BottomNav() {
    Card(
        shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem(Icons.Default.Home, "Home", selected = true)
            BottomNavItem(Icons.Default.EmojiEvents, "Plans", selected = false)

            // Center Floating Button
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(MochaPrimary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(26.dp)
                )
            }

            BottomNavItem(Icons.Default.AutoAwesome, "AI Coach", selected = false)
            BottomNavItem(Icons.Default.ShoppingBag, "Store", selected = false)
        }
    }
}

/* SINGLE NAV ITEM */
@Composable
fun BottomNavItem(icon: ImageVector, label: String, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            icon,
            contentDescription = label,
            tint = if (selected) MochaPrimary else SoftGrey,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            label,
            fontSize = 11.sp,
            color = if (selected) MochaPrimary else SoftGrey,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}