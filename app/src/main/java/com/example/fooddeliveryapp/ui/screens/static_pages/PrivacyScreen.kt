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
fun PrivacyScreen(
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacy Policy", fontWeight = FontWeight.Bold) },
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
                text = "Privacy Policy",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Last updated: January 1, 2024",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            SectionTitle("1. Information We Collect")
            SectionBody("We collect information you provide directly to us, including your name, email address, phone number, delivery address, payment information, and order history. We also collect device information, usage data, and location data when you use our app.")

            SectionTitle("2. How We Use Your Information")
            SectionBody("We use your information to process and deliver your orders, communicate with you about your orders and account, improve our services, personalize your experience, send promotional offers (with your consent), and ensure the safety and security of our platform.")

            SectionTitle("3. Information Sharing")
            SectionBody("We share your information with restaurant partners to fulfill your orders, delivery drivers to complete deliveries, payment processors to process transactions, and service providers who assist in operating our platform. We do not sell your personal information to third parties.")

            SectionTitle("4. Data Security")
            SectionBody("We implement industry-standard security measures to protect your personal information, including encryption of data in transit and at rest, secure payment processing through PCI-compliant providers, regular security audits, and access controls for employee data access.")

            SectionTitle("5. Your Rights")
            SectionBody("You have the right to access, correct, or delete your personal information. You can update your profile information directly in the app or contact us for data deletion requests. You may also opt out of promotional communications at any time.")

            SectionTitle("6. Cookies and Tracking")
            SectionBody("We use cookies and similar technologies to improve your experience, remember your preferences, and analyze app usage. You can manage cookie preferences in your device settings.")

            SectionTitle("7. Children's Privacy")
            SectionBody("Our service is not directed to children under 13. We do not knowingly collect personal information from children under 13. If you believe we have collected such information, please contact us immediately.")

            SectionTitle("8. Changes to This Policy")
            SectionBody("We may update this privacy policy from time to time. We will notify you of any material changes by posting the new policy in the app and sending you a notification.")

            SectionTitle("9. Contact Us")
            SectionBody("If you have questions about this privacy policy or our data practices, please contact us at privacy@fooddash.com or call 1-800-FOOD-DASH.")

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Spacer(modifier = Modifier.height(16.dp))
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold
    )
    Spacer(modifier = Modifier.height(4.dp))
}

@Composable
private fun SectionBody(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
    )
}
