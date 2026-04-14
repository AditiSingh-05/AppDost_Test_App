package com.example.fooddeliveryapp.ui.screens.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fooddeliveryapp.data.model.OrderStatus
import com.example.fooddeliveryapp.ui.components.order.OrderCard
import com.example.fooddeliveryapp.ui.components.shared.EmptyState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderHistoryScreen(
    onNavigateToDetail: (String) -> Unit,
    onNavigateToTracking: (String) -> Unit,
    onNavigateToCart: () -> Unit,
    viewModel: OrderHistoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val filters = OrderFilter.entries

    val fixedTabFontSize = with(LocalDensity.current) { 13.dp.toSp() }

    Column(modifier = Modifier.fillMaxSize()) {
        ScrollableTabRow(
            selectedTabIndex = filters.indexOf(uiState.activeFilter),
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            filters.forEach { filter ->
                Tab(
                    selected = uiState.activeFilter == filter,
                    onClick = { viewModel.onEvent(OrderHistoryEvent.SetFilter(filter)) },
                    text = {
                        Text(
                            text = filter.name.lowercase().replaceFirstChar { it.uppercase() },
                            fontWeight = if (uiState.activeFilter == filter) FontWeight.Bold else FontWeight.Normal,
                            fontSize = fixedTabFontSize,
                            maxLines = 1
                        )
                    }
                )
            }
        }

        PullToRefreshBox(
            isRefreshing = uiState.isRefreshing,
            onRefresh = { viewModel.onEvent(OrderHistoryEvent.RefreshOrders) },
            modifier = Modifier.fillMaxSize()
        ) {
            if (uiState.filteredOrders.isEmpty() && !uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyState(
                        icon = Icons.Default.Receipt,
                        title = "No orders found",
                        description = when (uiState.activeFilter) {
                            OrderFilter.ALL -> "You haven't placed any orders yet"
                            OrderFilter.ACTIVE -> "No active orders right now"
                            OrderFilter.COMPLETED -> "No completed orders yet"
                            OrderFilter.CANCELLED -> "No cancelled orders"
                        }
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.filteredOrders, key = { it.id }) { order ->
                        val isActive = order.status in listOf(
                            OrderStatus.PLACED, OrderStatus.CONFIRMED, OrderStatus.PREPARING,
                            OrderStatus.READY, OrderStatus.PICKED_UP, OrderStatus.ON_THE_WAY
                        )
                        OrderCard(
                            order = order,
                            onViewDetails = { onNavigateToDetail(order.id) },
                            onTrack = if (isActive) {
                                { onNavigateToTracking(order.id) }
                            } else null,
                            onReorder = {
                                viewModel.onEvent(OrderHistoryEvent.Reorder(order))
                                onNavigateToCart()
                            }
                        )
                    }
                }
            }
        }
    }
}
