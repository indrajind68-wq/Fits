package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.TrainingProgram
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSuccess
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText

@Composable
fun ProgramGuideDialog(
    program: TrainingProgram,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        title = {
            Column {
                Text(
                    text = program.tag.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = FwwAccent
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = program.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = FwwText
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = program.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = FwwMuted
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = FwwSurface
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "WEEKLY SPLIT BLUEPRINT",
                            style = MaterialTheme.typography.labelMedium,
                            color = FwwDark
                        )
                        program.schedule.forEach { step ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = FwwSuccess,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(15.dp)
                                )
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = FwwText
                                )
                            }
                        }
                    }
                }

                Text(
                    text = "Coach Note: ${program.coachingNote}",
                    style = MaterialTheme.typography.bodySmall,
                    color = FwwMuted
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = FwwDark),
                modifier = Modifier.height(48.dp)
            ) {
                Text("Got It")
            }
        }
    )
}

@Composable
fun OrderConfirmedDialog(
    totalFormatted: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        title = {
            Text(
                text = "Order Confirmed!",
                style = MaterialTheme.typography.headlineMedium,
                color = FwwText
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Thank you for training with FitnessWorksWorld.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = FwwText
                )
                Text(
                    text = "Payable Total: $totalFormatted (FWW25 25% OFF applied)",
                    style = MaterialTheme.typography.titleSmall,
                    color = FwwSuccess
                )
                Text(
                    text = "Your gear is queued for express dispatch within 24 hours.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FwwMuted
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = FwwAccent),
                modifier = Modifier.height(48.dp)
            ) {
                Text("Continue Shopping")
            }
        }
    )
}
