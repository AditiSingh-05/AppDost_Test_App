package com.example.fooddeliveryapp.ui.screens.cart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fooddeliveryapp.ui.components.cart.CartItemRow
import com.example.fooddeliveryapp.ui.components.cart.CartSummary
import com.example.fooddeliveryapp.ui.components.cart.CouponInput
import com.example.fooddeliveryapp.ui.components.cart.TipSelector
import com.example.fooddeliveryapp.ui.components.shared.ConfirmDialog
import com.example.fooddeliveryapp.ui.components.shared.EmptyState
import com.example.fooddeliveryapp.util.toCurrencyString

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onNavigateBack: () -> Unit,
    onNavigateToCheckout: () -> Unit,
    onNavigateToItem: (String) -> Unit,
    onNavigateToSearch: () -> Unit,
    viewModel: CartViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.showClearCartDialog) {
        ConfirmDialog(
            title = "Clear Cart",
            description = "Are you sure you want to remove all items from your cart?",
            confirmText = "Clear All",
            onConfirm = { viewModel.onEvent(CartEvent.ConfirmClearCart) },
            onDismiss = { viewModel.onEvent(CartEvent.DismissClearCartDialog) }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (uiState.isEmpty) "Cart" else "Cart (${uiState.itemCount})",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (!uiState.isEmpty) {
                        IconButton(onClick = { viewModel.onEvent(CartEvent.ClearCart) }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Clear Cart",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            AnimatedVisibility(
                visible = !uiState.isEmpty,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .navigationBarsPadding()
                ) {
                    Button(
                        onClick = onNavigateToCheckout,
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        val fixedFontSize = with(androidx.compose.ui.platform.LocalDensity.current) { 15.dp.toSp() }
                        Text(
                            text = "Proceed to Checkout — ${uiState.total.toCurrencyString()}",
                            fontSize = fixedFontSize,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        if (uiState.isEmpty) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                EmptyState(
                    icon = Icons.Default.ShoppingCart,
                    title = "Your cart is empty",
                    description = "Add some delicious food items to get started!",
                    action = {
                        Button(onClick = onNavigateToSearch) {
                            Text("Discover Food")
                        }
                    }
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.items, key = { it.id }) { cartItem ->
                    CartItemRow(
                        cartItem = cartItem,
                        onQuantityChange = { qty ->
                            viewModel.onEvent(CartEvent.UpdateQuantity(cartItem.id, qty))
                        },
                        onRemove = { viewModel.onEvent(CartEvent.RemoveItem(cartItem.id)) },
                        onEdit = { onNavigateToItem(cartItem.foodItem.id) }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    CouponInput(
                        couponCode = uiState.couponCode,
                        appliedCoupon = uiState.appliedCoupon,
                        couponDiscount = uiState.couponDiscount,
                        error = uiState.couponError,
                        onCodeChange = { viewModel.onEvent(CartEvent.UpdateCouponCode(it)) },
                        onApply = { viewModel.onEvent(CartEvent.ApplyCoupon(uiState.couponCode)) },
                        onRemove = { viewModel.onEvent(CartEvent.RemoveCoupon) }
                    )
                }

                item {
                    TipSelector(
                        selectedTip = uiState.tip,
                        isCustom = uiState.isCustomTip,
                        customTipText = uiState.customTipText,
                        onTipSelected = { viewModel.onEvent(CartEvent.SetTip(it)) },
                        onCustomTipChanged = { viewModel.onEvent(CartEvent.SetCustomTip(it)) }
                    )
                }

                item {
                    CartSummary(
                        subtotal = uiState.subtotal,
                        deliveryFee = uiState.deliveryFee,
                        serviceFee = uiState.serviceFee,
                        tax = uiState.tax,
                        tip = uiState.tip,
                        couponDiscount = uiState.couponDiscount,
                        total = uiState.total,
                        freeDelivery = uiState.deliveryFee == 0
                    )
                }

                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}
