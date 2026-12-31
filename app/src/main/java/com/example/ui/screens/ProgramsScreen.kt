package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.TrainingProgram
import com.example.ui.theme.FwwAccent
import com.example.ui.theme.FwwBackground
import com.example.ui.theme.FwwBorder
import com.example.ui.theme.FwwDark
import com.example.ui.theme.FwwMuted
import com.example.ui.theme.FwwSurface
import com.example.ui.theme.FwwText

@Composable
fun ProgramsScreen(
    programs: List<TrainingProgram>,
    onOpenGuide: (TrainingProgram) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(FwwBackground),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "TRAINING BLUEPRINTS",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Black),
                    color = FwwText
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Structured workout splits designed by certified strength coaches",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FwwMuted
                )
            }
        }

        items(programs, key = { it.id }) { program ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = FwwSurface,
                border = BorderStroke(1.dp, FwwBorder)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = program.imageRes),
                        contentDescription = program.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    )
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = program.tag.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = FwwAccent
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = program.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = FwwText
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = program.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = FwwMuted
                        )
                        Spacer(Modifier.height(14.dp))
                        Button(
                            onClick = { onOpenGuide(program) },
                            shape = RoundedCornerShape(99.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = FwwDark,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("program_guide_${program.id}")
                        ) {
                            Text("Get Free Guide", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }
    }
}
