package com.example.a216479_adlina_drnorizal_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a216479_adlina_drnorizal_project1.data.AuraHealthViewModel

private data class BmiResult(
    val bmi: Float,
    val category: String,
    val idealMinKg: Float,
    val idealMaxKg: Float,
    val healthAdvice: String,
    val age: Int
)

@Composable
fun BmiScreen(navController: NavController, vm: AuraHealthViewModel) {
    val profile = vm.userProfile

    var selectedGender by remember { mutableStateOf("Female") }
    var weightInput by remember { mutableStateOf(profile.weight.toInt().toString()) }
    var heightInput by remember { mutableStateOf(profile.height.toInt().toString()) }
    var ageInput by remember { mutableStateOf(profile.age.toString()) }

    var bmiResult by remember { mutableStateOf<BmiResult?>(null) }
    var savedMessage by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Mocha Banner Header ──
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { navController.popBackStack() }
                )
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(
                        text = "BMI Calculator",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Text(
                        text = "Body Mass Index & Wellness Check",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                    )
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {

            // ── Gender Selection Card ──
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Gender",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        GenderOptionCard(
                            label = "Male",
                            icon = Icons.Default.Male,
                            selected = selectedGender == "Male",
                            onClick = { selectedGender = "Male" },
                            modifier = Modifier.weight(1f)
                        )
                        GenderOptionCard(
                            label = "Female",
                            icon = Icons.Default.Female,
                            selected = selectedGender == "Female",
                            onClick = { selectedGender = "Female" },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // ── Your Measurements Card ──
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Your Measurements",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = weightInput,
                        onValueChange = { weightInput = it; savedMessage = false },
                        label = { Text("Weight") },
                        leadingIcon = {
                            Icon(Icons.Default.Scale, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        },
                        trailingIcon = {
                            Text("kg", color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(end = 12.dp))
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = heightInput,
                        onValueChange = { heightInput = it; savedMessage = false },
                        label = { Text("Height") },
                        leadingIcon = {
                            Icon(Icons.Default.Height, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        },
                        trailingIcon = {
                            Text("cm", color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(end = 12.dp))
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = ageInput,
                        onValueChange = { ageInput = it; savedMessage = false },
                        label = { Text("Age") },
                        leadingIcon = {
                            Icon(Icons.Default.Cake, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        },
                        trailingIcon = {
                            Text("yrs", color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(end = 12.dp))
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // ── Calculate BMI Button ──
            Button(
                onClick = {
                    val w = weightInput.toFloatOrNull() ?: profile.weight
                    val h = heightInput.toFloatOrNull() ?: profile.height
                    val a = ageInput.toIntOrNull() ?: profile.age

                    if (h > 0f && w > 0f) {
                        val heightMeters = h / 100f
                        val bmiValue = w / (heightMeters * heightMeters)
                        val idealMin = 18.5f * (heightMeters * heightMeters)
                        val idealMax = 24.9f * (heightMeters * heightMeters)

                        val category = when {
                            bmiValue < 18.5f -> "Underweight"
                            bmiValue < 25.0f -> "Normal Weight"
                            bmiValue < 30.0f -> "Overweight"
                            else -> "Obese"
                        }

                        val baseAdvice = when {
                            bmiValue < 18.5f ->
                                "Focus on nutrient-dense meals with lean proteins, whole grains, and healthy fats, paired with light strength training to build healthy body mass."
                            bmiValue < 25.0f ->
                                "Great job! Maintain your balanced diet, stay hydrated with 8 glasses of water daily, and aim for at least 150 minutes of moderate activity per week."
                            bmiValue < 30.0f ->
                                "Aim for a moderate calorie deficit with whole foods, limit sugary drinks, and add 30 minutes of daily brisk walking or cardio exercise."
                            else ->
                                "Start with low-impact daily movement such as walking or swimming, prioritize whole foods, and consult a healthcare professional for a tailored wellness plan."
                        }

                        val ageNote = when {
                            a < 18 -> " (Note: For ages under 18, healthy BMI varies with growth - consult a doctor for age-specific guidance.)"
                            a >= 60 -> " (At age $a, prioritize adequate protein intake and gentle resistance exercises to maintain muscle strength.)"
                            else -> ""
                        }

                        bmiResult = BmiResult(
                            bmi = bmiValue,
                            category = category,
                            idealMinKg = idealMin,
                            idealMaxKg = idealMax,
                            healthAdvice = baseAdvice + ageNote,
                            age = a
                        )
                    }
                },
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Icon(Icons.Default.Calculate, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary)
                Spacer(Modifier.width(8.dp))
                Text(
                    "CALCULATE BMI",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            // ── Calculated Result Card (BMI, Category, Ideal Weight & Health Advice) ──
            bmiResult?.let { result ->
                val bmiText = String.format("%.1f", result.bmi)
                val idealMinText = String.format("%.1f", result.idealMinKg)
                val idealMaxText = String.format("%.1f", result.idealMaxKg)

                Spacer(Modifier.height(16.dp))

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Your BMI Result ($selectedGender, ${result.age} yrs)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            bmiText,
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(MaterialTheme.colorScheme.secondary)
                                .padding(horizontal = 16.dp, vertical = 6.dp)
                        ) {
                            Text(
                                result.category,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(Modifier.height(16.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.height(14.dp))

                        // ── Ideal Weight Range Box ──
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(MaterialTheme.colorScheme.background)
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.MonitorWeight,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    "Ideal Weight Range",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                "$idealMinText - $idealMaxText kg",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(Modifier.height(12.dp))

                        // ── Health Advice Box ──
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(MaterialTheme.colorScheme.background)
                                .padding(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.HealthAndSafety,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Health Advice",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                result.healthAdvice,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(Modifier.height(14.dp))

                        // ── Sync to Shared ViewModel Profile ──
                        OutlinedButton(
                            onClick = {
                                val w = weightInput.toFloatOrNull() ?: profile.weight
                                val h = heightInput.toFloatOrNull() ?: profile.height
                                val a = ageInput.toIntOrNull() ?: profile.age
                                vm.updateMeasurements(w, h, a)
                                savedMessage = true
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (savedMessage) "Updated in Profile!" else "Sync Measurements to Profile",
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // ── SDG 3 Alignment Card ──
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "SDG 3",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Good Health & Well-being",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            "Monitoring your BMI supports a healthier lifestyle and aligns with Malaysia's SDG 3 goals.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun GenderOptionCard(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.background
    val borderColor = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent
    val contentColor = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor)
            .border(2.dp, borderColor, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = label, tint = contentColor, modifier = Modifier.size(28.dp))
        Spacer(Modifier.height(6.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = contentColor)
    }
}