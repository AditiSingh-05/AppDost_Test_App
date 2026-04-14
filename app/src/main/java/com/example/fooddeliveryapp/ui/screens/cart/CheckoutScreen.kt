package com.example.fooddeliveryapp.ui.screens.cart

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fooddeliveryapp.ui.components.checkout.AddressStep
import com.example.fooddeliveryapp.ui.components.checkout.ReviewStep
import com.example.fooddeliveryapp.ui.components.checkout.ScheduleStep

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    onNavigateBack: () -> Unit,
    onOrderConfirmed: (String) -> Unit,
    viewModel: CheckoutViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.placedOrder) {
        uiState.placedOrder?.let { order ->
            onOrderConfirmed(order.id)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (uiState.currentStep) {
                            CheckoutStep.ADDRESS -> "Delivery Address"
                            CheckoutStep.SCHEDULE -> "Schedule Delivery"
                            CheckoutStep.REVIEW -> "Review & Pay"
                        },
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (uiState.currentStep == CheckoutStep.ADDRESS) onNavigateBack()
                            else viewModel.onEvent(CheckoutEvent.PreviousStep)
                        }
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            StepIndicator(
                currentStep = uiState.currentStep,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            AnimatedContent(
                targetState = uiState.currentStep,
                transitionSpec = {
                    if (targetState.ordinal > initialState.ordinal) {
                        slideInHorizontally { it } togetherWith slideOutHorizontally { -it }
                    } else {
                        slideInHorizontally { -it } togetherWith slideOutHorizontally { it }
                    }
                },
                label = "checkoutStep",
                modifier = Modifier.weight(1f)
            ) { step ->
                when (step) {
                    CheckoutStep.ADDRESS -> AddressStep(
                        addresses = uiState.addresses,
                        selectedAddress = uiState.selectedAddress,
                        deliveryInstructions = uiState.deliveryInstructions,
                        showAddAddress = uiState.showAddAddress,
                        newAddressLabel = uiState.newAddressLabel,
                        newAddressStreet = uiState.newAddressStreet,
                        newAddressApt = uiState.newAddressApt,
                        newAddressCity = uiState.newAddressCity,
                        newAddressState = uiState.newAddressState,
                        newAddressZip = uiState.newAddressZip,
                        newAddressInstructions = uiState.newAddressInstructions,
                        onSelectAddress = { viewModel.onEvent(CheckoutEvent.SelectAddress(it)) },
                        onInstructionsChange = { viewModel.onEvent(CheckoutEvent.SetDeliveryInstructions(it)) },
                        onToggleAddAddress = { viewModel.onEvent(CheckoutEvent.ToggleAddAddress) },
                        onNewAddressFieldChange = { f, v -> viewModel.onEvent(CheckoutEvent.UpdateNewAddressField(f, v)) },
                        onSaveNewAddress = { viewModel.onEvent(CheckoutEvent.SaveNewAddress) },
                        onNext = { viewModel.onEvent(CheckoutEvent.NextStep) }
                    )
                    CheckoutStep.SCHEDULE -> ScheduleStep(
                        isASAP = uiState.isASAP,
                        scheduledDate = uiState.scheduledDate,
                        scheduledTime = uiState.scheduledTime,
                        onSetASAP = { viewModel.onEvent(CheckoutEvent.SetASAP(it)) },
                        onDateChange = { viewModel.onEvent(CheckoutEvent.SetScheduledDate(it)) },
                        onTimeChange = { viewModel.onEvent(CheckoutEvent.SetScheduledTime(it)) },
                        onNext = { viewModel.onEvent(CheckoutEvent.NextStep) }
                    )
                    CheckoutStep.REVIEW -> ReviewStep(
                        subtotal = uiState.subtotal,
                        deliveryFee = uiState.deliveryFee,
                        serviceFee = uiState.serviceFee,
                        tax = uiState.tax,
                        tip = uiState.tip,
                        couponDiscount = uiState.couponDiscount,
                        total = uiState.total,
                        itemCount = uiState.itemCount,
                        selectedAddress = uiState.selectedAddress,
                        isASAP = uiState.isASAP,
                        scheduledDate = uiState.scheduledDate,
                        scheduledTime = uiState.scheduledTime,
                        isLoading = uiState.isLoading,
                        onChangeAddress = { viewModel.onEvent(CheckoutEvent.PreviousStep); viewModel.onEvent(CheckoutEvent.PreviousStep) },
                        onPlaceOrder = { viewModel.onEvent(CheckoutEvent.PlaceOrder) }
                    )
                }
            }
        }
    }
}

@Composable
private fun StepIndicator(
    currentStep: CheckoutStep,
    modifier: Modifier = Modifier
) {
    val steps = CheckoutStep.entries
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        steps.forEachIndexed { index, step ->
            val isActive = step.ordinal <= currentStep.ordinal
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(
                        if (isActive) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outlineVariant
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${index + 1}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isActive) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (index < steps.size - 1) {
                Box(
                    modifier = Modifier
                        .width(48.dp)
                        .height(2.dp)
                        .background(
                            if (step.ordinal < currentStep.ordinal) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                )
            }
        }
    }
}
