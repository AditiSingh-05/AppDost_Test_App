package com.example.fooddeliveryapp.ui.screens.account

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fooddeliveryapp.ui.components.account.AddressCard
import com.example.fooddeliveryapp.ui.components.shared.ConfirmDialog
import com.example.fooddeliveryapp.ui.components.shared.EmptyState
import com.example.fooddeliveryapp.ui.components.shared.LoadingIndicator
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddressesScreen(
    onBack: () -> Unit,
    viewModel: AddressesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var deleteTargetId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Addresses") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (uiState.maxReached) {
                        scope.launch { snackbarHostState.showSnackbar("Maximum 10 addresses allowed") }
                    } else {
                        viewModel.showAddForm()
                    }
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Address")
            }
        }
    ) { padding ->
        when {
            uiState.isLoading -> {
                LoadingIndicator(modifier = Modifier.fillMaxSize().padding(padding))
            }
            uiState.addresses.isEmpty() -> {
                EmptyState(
                    icon = Icons.Default.Add,
                    title = "No Addresses",
                    description = "Add your first delivery address",
                    modifier = Modifier.fillMaxSize().padding(padding)
                )
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.addresses, key = { it.id }) { address ->
                        AddressCard(
                            address = address,
                            onEdit = { viewModel.showEditForm(address) },
                            onDelete = { deleteTargetId = address.id },
                            onSetDefault = { viewModel.setDefault(address.id) }
                        )
                    }
                }
            }
        }
    }

    if (deleteTargetId != null) {
        ConfirmDialog(
            title = "Delete Address",
            description = "Are you sure you want to delete this address?",
            confirmText = "Delete",
            onConfirm = {
                deleteTargetId?.let { viewModel.deleteAddress(it) }
                deleteTargetId = null
            },
            onDismiss = { deleteTargetId = null }
        )
    }

    if (uiState.showForm) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val labels = listOf("Home", "Work", "Other")

        ModalBottomSheet(
            onDismissRequest = { viewModel.hideForm() },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp).padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (uiState.editingAddress != null) "Edit Address" else "Add Address",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text("Label", style = MaterialTheme.typography.bodySmall)
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    labels.forEachIndexed { index, label ->
                        SegmentedButton(
                            shape = SegmentedButtonDefaults.itemShape(index = index, count = labels.size),
                            onClick = { viewModel.updateFormLabel(label) },
                            selected = uiState.formLabel == label
                        ) {
                            Text(label)
                        }
                    }
                }

                OutlinedTextField(
                    value = uiState.formStreet,
                    onValueChange = { viewModel.updateFormStreet(it) },
                    label = { Text("Street Address *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = uiState.formApt,
                    onValueChange = { viewModel.updateFormApt(it) },
                    label = { Text("Apt/Suite/Floor") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = uiState.formCity,
                        onValueChange = { viewModel.updateFormCity(it) },
                        label = { Text("City *") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = uiState.formState,
                        onValueChange = { viewModel.updateFormState(it) },
                        label = { Text("State *") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }

                OutlinedTextField(
                    value = uiState.formZipCode,
                    onValueChange = { if (it.length <= 5 && it.all { c -> c.isDigit() }) viewModel.updateFormZipCode(it) },
                    label = { Text("Zip Code *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = uiState.formInstructions,
                    onValueChange = { if (it.length <= 200) viewModel.updateFormInstructions(it) },
                    label = { Text("Delivery Instructions") },
                    maxLines = 3,
                    supportingText = { Text("${uiState.formInstructions.length}/200") },
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = { viewModel.saveAddress() },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    enabled = uiState.formStreet.isNotBlank() && uiState.formCity.isNotBlank() && uiState.formState.isNotBlank() && uiState.formZipCode.matches(Regex("^\\d{5}$"))
                ) {
                    Text(if (uiState.editingAddress != null) "Update Address" else "Save Address")
                }
            }
        }
    }
}
