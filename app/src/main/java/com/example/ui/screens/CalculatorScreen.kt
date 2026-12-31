package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.model.FitnessGoal
import com.example.ui.StoreUiState
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwAccentCoral
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwDarkCard
import com.example.ui.theme.FwwSlateLight
import com.example.ui.theme.FwwSlateMid
import com.example.ui.theme.FwwSuccess

@Composable
fun CalculatorScreen(
    uiState: StoreUiState,
    onHeightChange: (String) -> Unit,
    onWeightChange: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onGoalSelect: (FitnessGoal) -> Unit,
    onCalculate: () -> Unit,
    modifier: Modifier = Modifier
) {
    var goalMenuExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(FwwDark)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 18.dp, vertical = 22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 700.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(99.dp),
                color = FwwAccent.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, FwwAccent.copy(alpha = 0.4f))
            ) {
                Text(
                    text = "SMART FITNESS TOOL",
                    color = FwwAccentCoral,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Spacer(Modifier.height(14.dp))

            Text(
                text = buildAnnotatedString {
                    append("KNOW YOUR NUMBERS.\n")
                    withStyle(SpanStyle(color = FwwAccent)) {
                        append("OWN YOUR RESULTS.")
                    }
                },
                style = MaterialTheme.typography.displayMedium,
                color = Color.White
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Calculate your exact Body Mass Index (BMI), daily calorie target, and optimal protein intake in seconds—completely free for the FitnessWorksWorld community.",
                style = MaterialTheme.typography.bodyLarge,
                color = FwwSlateLight
            )

            Spacer(Modifier.height(14.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                CalcFeatureBullet("Personalized calorie target for Fat Loss or Lean Muscle")
                CalcFeatureBullet("Daily protein recommendation in grams")
                CalcFeatureBullet("Instant workout split suggestion")
            }

            Spacer(Modifier.height(22.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = FwwDarkCard,
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CalcNumberField(
                            label = "HEIGHT (CM)",
                            value = uiState.heightInput,
                            placeholder = "e.g. 175",
                            onValueChange = onHeightChange,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("calc_height_input")
                        )
                        CalcNumberField(
                            label = "WEIGHT (KG)",
                            value = uiState.weightInput,
                            placeholder = "e.g. 72",
                            onValueChange = onWeightChange,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("calc_weight_input")
                        )
                    }

                    Spacer(Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        CalcNumberField(
                            label = "AGE (YEARS)",
                            value = uiState.ageInput,
                            placeholder = "e.g. 25",
                            onValueChange = onAgeChange,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("calc_age_input")
                        )

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "FITNESS GOAL",
                                style = MaterialTheme.typography.labelSmall,
                                color = FwwSlateLight
                            )
                            Spacer(Modifier.height(6.dp))
                            Box {
                                OutlinedButton(
                                    onClick = { goalMenuExpanded = true },
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = Color.White.copy(alpha = 0.06f),
                                        contentColor = Color.White
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("calc_goal_selector"),
                                    contentPadding = PaddingValues(horizontal = 12.dp)
                                ) {
                                    Text(
                                        text = uiState.selectedGoal.label,
                                        style = MaterialTheme.typography.bodyMedium,
                                        maxLines = 1
                                    )
                                }
                                DropdownMenu(
                                    expanded = goalMenuExpanded,
                                    onDismissRequest = { goalMenuExpanded = false }
                                ) {
                                    FitnessGoal.entries.forEach { goal ->
                                        DropdownMenuItem(
                                            text = { Text(goal.label) },
                                            onClick = {
                                                onGoalSelect(goal)
                                                goalMenuExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (!uiState.calculatorError.isNullOrBlank()) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = uiState.calculatorError,
                            color = FwwAccentCoral,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(Modifier.height(18.dp))

                    Button(
                        onClick = onCalculate,
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FwwAccent,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("calc_submit_button")
                    ) {
                        Text("CALCULATE MY PLAN", style = MaterialTheme.typography.labelLarge)
                        Spacer(Modifier.size(6.dp))
                        Icon(
                            imageVector = Icons.Filled.Bolt,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    AnimatedVisibility(visible = uiState.calculationResult != null) {
                        uiState.calculationResult?.let { result ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 18.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = FwwAccent.copy(alpha = 0.12f),
                                border = BorderStroke(1.dp, FwwAccent.copy(alpha = 0.35f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = result.advice,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Color.White
                                    )
                                    Spacer(Modifier.height(12.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        CalcStatTile(
                                            value = "${result.bmi}",
                                            label = result.bmiCategory,
                                            modifier = Modifier.weight(1f)
                                        )
                                        CalcStatTile(
                                            value = "${result.dailyCalories}",
                                            label = "Daily kcal",
                                            modifier = Modifier.weight(1f)
                                        )
                                        CalcStatTile(
                                            value = "${result.dailyProteinGrams}g",
                                            label = "Protein / Day",
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalcFeatureBullet(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = FwwSuccess,
            modifier = Modifier.size(17.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = FwwSlateMid
        )
    }
}

@Composable
private fun CalcNumberField(
    label: String,
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = FwwSlateLight
        )
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = FwwSlateMid) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedContainerColor = Color.White.copy(alpha = 0.06f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.06f),
                focusedBorderColor = FwwAccent,
                unfocusedBorderColor = Color.White.copy(alpha = 0.16f)
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun CalcStatTile(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = FwwAccentCoral,
                textAlign = TextAlign.Center
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = FwwSlateLight,
                textAlign = TextAlign.Center
            )
        }
    }
}
