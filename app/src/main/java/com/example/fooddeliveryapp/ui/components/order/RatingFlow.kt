package com.example.fooddeliveryapp.ui.components.order

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun RatingFlow(
    onDismiss: () -> Unit,
    onSubmit: (
        rating: Float,
        tags: List<String>,
        reviewText: String,
        photos: List<String>,
        driverRating: Float,
        driverTags: List<String>
    ) -> Unit
) {
    var currentStep by remember { mutableIntStateOf(0) }
    var overallRating by remember { mutableFloatStateOf(0f) }
    val selectedTags = remember { mutableStateListOf<String>() }
    var reviewText by remember { mutableStateOf("") }
    val photoUris = remember { mutableStateListOf<String>() }
    var driverRating by remember { mutableFloatStateOf(0f) }
    val driverTags = remember { mutableStateListOf<String>() }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia(maxItems = 4)
    ) { uris ->
        photoUris.addAll(uris.map { it.toString() }.take(4 - photoUris.size))
    }

    val positiveFoodTags = listOf("Tasty", "Fresh", "Hot", "Good Portions", "Well Packaged", "As Described")
    val negativeFoodTags = listOf("Cold", "Stale", "Small Portions", "Wrong Order", "Poorly Packed")
    val allFoodTags = positiveFoodTags + negativeFoodTags
    val allDriverTags = listOf("Friendly", "Fast", "Careful", "Professional")

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedContent(targetState = currentStep, label = "ratingStep") { step ->
                when (step) {
                    0 -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "How was your order?",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        InteractiveStarRating(
                            rating = overallRating,
                            onRatingChange = { overallRating = it },
                            starSize = 48
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        AnimatedContent(targetState = overallRating, label = "ratingLabel") { r ->
                            Text(
                                text = when {
                                    r <= 0f -> ""
                                    r <= 1f -> "Terrible"
                                    r <= 2f -> "Bad"
                                    r <= 3f -> "Okay"
                                    r <= 4f -> "Good"
                                    else -> "Amazing!"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = { currentStep = 1 },
                            enabled = overallRating > 0f,
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Next") }
                    }

                    1 -> Column {
                        Text(
                            text = "What did you think of the food?",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            allFoodTags.forEach { tag ->
                                FilterChip(
                                    selected = tag in selectedTags,
                                    onClick = {
                                        if (tag in selectedTags) selectedTags.remove(tag) else selectedTags.add(tag)
                                    },
                                    label = { Text(tag) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            TextButton(onClick = { currentStep = 0 }) { Text("Back") }
                            Button(onClick = { currentStep = 2 }) { Text("Next") }
                        }
                    }

                    2 -> Column {
                        Text(
                            text = "Write a review (optional)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = reviewText,
                            onValueChange = { if (it.length <= 500) reviewText = it },
                            placeholder = { Text("Tell others about your experience...") },
                            maxLines = 5,
                            supportingText = { Text("${reviewText.length}/500") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            TextButton(onClick = { currentStep = 1 }) { Text("Back") }
                            Button(onClick = { currentStep = 3 }) { Text("Next") }
                        }
                    }

                    3 -> Column {
                        Text(
                            text = "Add photos (optional)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        if (photoUris.size < 4) {
                            OutlinedButton(
                                onClick = {
                                    photoPicker.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                }
                            ) {
                                Icon(Icons.Default.AddAPhoto, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Add photos (${photoUris.size}/4)")
                            }
                        }
                        if (photoUris.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(photoUris, key = { it.toString() }) { uri ->
                                    Box {
                                        AsyncImage(
                                            model = uri,
                                            contentDescription = null,
                                            modifier = Modifier.size(80.dp).clip(RoundedCornerShape(8.dp)),
                                            contentScale = ContentScale.Crop
                                        )
                                        IconButton(
                                            onClick = { photoUris.remove(uri) },
                                            modifier = Modifier.align(Alignment.TopEnd).size(24.dp)
                                        ) {
                                            Icon(Icons.Default.Close, contentDescription = "Remove", modifier = Modifier.size(16.dp))
                                        }
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            TextButton(onClick = { currentStep = 2 }) { Text("Back") }
                            Button(onClick = { currentStep = 4 }) { Text("Next") }
                        }
                    }

                    4 -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Rate your driver",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        InteractiveStarRating(
                            rating = driverRating,
                            onRatingChange = { driverRating = it },
                            starSize = 40
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            allDriverTags.forEach { tag ->
                                FilterChip(
                                    selected = tag in driverTags,
                                    onClick = {
                                        if (tag in driverTags) driverTags.remove(tag) else driverTags.add(tag)
                                    },
                                    label = { Text(tag) }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            TextButton(onClick = { currentStep = 3 }) { Text("Back") }
                            Button(
                                onClick = {
                                    onSubmit(
                                        overallRating,
                                        selectedTags.toList(),
                                        reviewText,
                                        photoUris.toList(),
                                        driverRating,
                                        driverTags.toList()
                                    )
                                },
                                modifier = Modifier.weight(1f).padding(start = 8.dp)
                            ) { Text("Submit Review") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractiveStarRating(
    rating: Float,
    onRatingChange: (Float) -> Unit,
    starSize: Int
) {
    Row(horizontalArrangement = Arrangement.Center) {
        for (i in 1..5) {
            val icon = when {
                rating >= i -> Icons.Default.Star
                rating >= i - 0.5f -> Icons.Default.StarHalf
                else -> Icons.Default.StarBorder
            }
            val starColor by animateColorAsState(
                targetValue = if (rating >= i - 0.5f) Color(0xFFFBBF24) else Color(0xFFD1D5DB),
                label = "starColor$i"
            )
            val scale by animateFloatAsState(
                targetValue = if (rating >= i - 0.5f) 1f else 0.9f,
                animationSpec = spring(dampingRatio = 0.4f),
                label = "starScale$i"
            )
            Icon(
                imageVector = icon,
                contentDescription = "Star $i",
                tint = starColor,
                modifier = Modifier
                    .size(starSize.dp)
                    .scale(scale)
                    .clickable { onRatingChange(i.toFloat()) }
            )
        }
    }
}
