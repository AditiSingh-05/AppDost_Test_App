package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.Faq

object FaqData {
    val faqs = listOf(
        Faq("faq_01", "How do I place an order?", "Browse the menu, add items to your cart, and proceed to checkout. You can customize items and add special instructions before placing your order.", "Ordering"),
        Faq("faq_02", "Can I modify my order after placing it?", "You can modify your order within 2 minutes of placing it. After that, the restaurant may have already started preparing your food.", "Ordering"),
        Faq("faq_03", "What payment methods are accepted?", "We accept all major credit/debit cards, Apple Pay, Google Pay, PayPal, and FoodDash gift cards.", "Payment"),
        Faq("faq_04", "How is the delivery fee calculated?", "Delivery fees are based on distance from the restaurant and current demand. Orders over \$25 often qualify for free delivery.", "Delivery"),
        Faq("faq_05", "How can I track my order?", "Once your order is confirmed, you can track it in real-time from the Orders tab. You'll see live driver location and estimated arrival time.", "Delivery"),
        Faq("faq_06", "What if my order is late?", "If your order is significantly delayed, you may be eligible for a discount or credit. Contact support through the Help section.", "Delivery"),
        Faq("faq_07", "Can I schedule an order for later?", "Yes! During checkout, you can select a future delivery time up to 7 days in advance.", "Ordering"),
        Faq("faq_08", "How do I apply a promo code?", "Enter your promo code in the 'Promo Code' field during checkout. The discount will be applied to your order total.", "Payment"),
        Faq("faq_09", "What is the tipping policy?", "Tipping is optional but appreciated. You can add a tip during checkout or after delivery. 100% of tips go to your delivery driver.", "Payment"),
        Faq("faq_10", "How do I report a problem with my order?", "Go to Orders > select the order > Report Issue. You can report missing items, wrong items, quality issues, or other problems.", "Support"),
        Faq("faq_11", "Can I get a refund?", "Refunds are evaluated on a case-by-case basis. If there's an issue with your order, report it and our team will review it within 24 hours.", "Payment"),
        Faq("faq_12", "How do I change my delivery address?", "You can manage your saved addresses in Profile > Addresses. During checkout, you can select or add a new delivery address.", "Account"),
        Faq("faq_13", "How do I reset my password?", "Tap 'Forgot Password' on the login screen. Enter your email address and we'll send you a reset link.", "Account"),
        Faq("faq_14", "How do I delete my account?", "Go to Profile > Settings > Delete Account. Note that this action is permanent and cannot be undone.", "Account"),
        Faq("faq_15", "What are FoodDash Rewards?", "FoodDash Rewards is our loyalty program. Earn points on every order and redeem them for discounts, free items, and more!", "Rewards"),
        Faq("faq_16", "How do I earn reward points?", "You earn points on every order based on the order total. Higher reward tiers earn more points per dollar spent.", "Rewards"),
        Faq("faq_17", "Do reward points expire?", "Points expire after 12 months of account inactivity. Keep ordering to maintain your balance!", "Rewards"),
        Faq("faq_18", "What dietary information is available?", "Each food item displays dietary badges (Vegetarian, Vegan, Gluten-Free, etc.), allergen information, and calorie counts.", "Ordering"),
        Faq("faq_19", "Can I order from multiple restaurants?", "Currently, each order is from a single restaurant. You can place separate orders from different restaurants.", "Ordering"),
        Faq("faq_20", "How do I become a delivery driver?", "Visit our website and apply through the Driver section. You'll need a valid license, insurance, and a background check.", "General"),
        Faq("faq_21", "Is there a minimum order amount?", "Minimum order amounts vary by restaurant but are typically between \$10-\$15. This is shown on each restaurant page.", "Ordering"),
        Faq("faq_22", "How do I contact customer support?", "Go to Help > Contact Us. You can reach us via live chat, email, or phone during business hours.", "Support"),
        Faq("faq_23", "Can I leave special instructions?", "Yes! Each item has a special instructions field where you can note allergies, preferences, or modifications.", "Ordering"),
        Faq("faq_24", "What happens if a driver can't find me?", "The driver will call you. Make sure your phone number is up to date and delivery instructions are clear.", "Delivery"),
        Faq("faq_25", "How do I rate my order?", "After delivery, you'll be prompted to rate your food and delivery experience. You can also rate later from your order history.", "Support"),
        Faq("faq_26", "Are there group ordering options?", "Yes! Share your cart link with friends and they can add their own items. Each person pays for their part.", "Ordering"),
        Faq("faq_27", "What are the delivery hours?", "Delivery hours depend on restaurant operating hours. Many restaurants are available from 10 AM to midnight.", "Delivery"),
        Faq("faq_28", "Can I reorder a previous order?", "Yes! Go to Orders > Past Orders and tap 'Reorder' on any previous order to add those items to your cart.", "Ordering"),
        Faq("faq_29", "How do gift cards work?", "Purchase gift cards in-app or online. Recipients can apply the gift card balance during checkout.", "Payment"),
        Faq("faq_30", "Is my payment information secure?", "Yes, we use industry-standard encryption and never store your full card details. All transactions are PCI compliant.", "Payment"),
        Faq("faq_31", "How do I update my email address?", "Go to Profile > Edit Profile to update your email. You'll need to verify the new email address.", "Account"),
        Faq("faq_32", "What if the restaurant is closed?", "If a restaurant is closed, it will be marked as unavailable. You can still browse their menu and order when they reopen.", "Ordering")
    )
}
