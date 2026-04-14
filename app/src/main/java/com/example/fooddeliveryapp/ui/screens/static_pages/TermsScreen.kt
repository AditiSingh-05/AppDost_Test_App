package com.example.fooddeliveryapp.ui.screens.static_pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Terms of Service", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "Terms of Service",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Last updated: January 1, 2024",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            TermsSection("1. Acceptance of Terms")
            TermsBody("By accessing or using the FoodDash application, you agree to be bound by these Terms of Service. If you do not agree to these terms, please do not use our service.")

            TermsSection("2. Account Registration")
            TermsBody("To use FoodDash, you must create an account and provide accurate information. You are responsible for maintaining the confidentiality of your account credentials and for all activities that occur under your account.")

            TermsSection("3. Ordering and Delivery")
            TermsBody("When you place an order through FoodDash, you are entering into a transaction with the restaurant. We act as an intermediary to facilitate the order and delivery. Delivery times are estimates and may vary based on demand, weather, and other factors.")

            TermsSection("4. Pricing and Payments")
            TermsBody("Prices displayed in the app include the food item price as set by the restaurant. Additional charges may apply including delivery fees, service fees, and applicable taxes. Tips are optional but appreciated and go directly to your delivery driver.")

            TermsSection("5. Cancellations and Refunds")
            TermsBody("Orders may be cancelled within 2 minutes of placement. After this window, cancellation may not be possible as the restaurant may have begun preparation. Refunds for quality issues or incorrect orders are evaluated on a case-by-case basis.")

            TermsSection("6. User Conduct")
            TermsBody("You agree to use FoodDash in a lawful manner and not to abuse our platform, harass drivers or restaurant staff, submit fraudulent orders or claims, or attempt to manipulate the rewards system.")

            TermsSection("7. Intellectual Property")
            TermsBody("All content, trademarks, and intellectual property displayed in the FoodDash app are owned by FoodDash Inc. or its licensors. You may not reproduce, distribute, or create derivative works without our written consent.")

            TermsSection("8. Limitation of Liability")
            TermsBody("FoodDash is not liable for food quality issues (which are the responsibility of the restaurant), delivery delays caused by circumstances beyond our control, or any indirect, incidental, or consequential damages arising from your use of the service.")

            TermsSection("9. Privacy")
            TermsBody("Your use of FoodDash is also governed by our Privacy Policy. By using our service, you consent to the collection and use of your information as described in the Privacy Policy.")

            TermsSection("10. Modifications to Terms")
            TermsBody("We reserve the right to modify these terms at any time. Continued use of FoodDash after changes constitutes acceptance of the modified terms. We will notify you of material changes through the app or email.")

            TermsSection("11. Governing Law")
            TermsBody("These terms are governed by and construed in accordance with the laws of the State of California, without regard to its conflict of law provisions.")

            TermsSection("12. Contact Information")
            TermsBody("For questions about these terms, please contact us at legal@fooddash.com or call 1-800-FOOD-DASH.")

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun TermsSection(text: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold
    )
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun TermsBody(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
    )
}
