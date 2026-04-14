package com.example.fooddeliveryapp.ui.components.cart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TipSelector(
    selectedTip: Int,
    isCustom: Boolean,
    customTipText: String,
    onTipSelected: (Int) -> Unit,
    onCustomTipChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val presets = listOf(
        "No tip" to 0,
        "$2" to 200,
        "$3" to 300,
        "$5" to 500,
        "$8" to 800
    )

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Add a tip for your driver",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            presets.forEach { (label, amount) ->
                FilterChip(
                    selected = !isCustom && selectedTip == amount,
                    onClick = { onTipSelected(amount) },
                    label = { Text(label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
            FilterChip(
                selected = isCustom,
                onClick = { onCustomTipChanged(customTipText) },
                label = { Text("Custom") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }

        AnimatedVisibility(visible = isCustom) {
            Column {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = customTipText,
                    onValueChange = onCustomTipChanged,
                    placeholder = { Text("Enter amount") },
                    prefix = { Text("$") },
                    singleLine = true,
                    modifier = Modifier.width(150.dp)
                )
            }
        }
    }
}
