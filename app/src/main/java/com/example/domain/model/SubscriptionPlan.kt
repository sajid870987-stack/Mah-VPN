package com.example.domain.model

data class SubscriptionPlan(
    val productId: String,
    val title: String,
    val priceFormatted: String,
    val period: String,
    val billingNote: String,
    val discountBadge: String? = null,
    val isBestValue: Boolean = false,
    val isSelected: Boolean = false
) {
    companion object {
        const val PRODUCT_ID_MONTHLY = "mahvpn_premium_monthly"
        const val PRODUCT_ID_YEARLY = "mahvpn_premium_yearly"

        val DEFAULT_PLANS = listOf(
            SubscriptionPlan(
                productId = PRODUCT_ID_MONTHLY,
                title = "Monthly",
                priceFormatted = "$4.99",
                period = "/ month",
                billingNote = "Cancel anytime",
                discountBadge = null,
                isBestValue = false,
                isSelected = false
            ),
            SubscriptionPlan(
                productId = PRODUCT_ID_YEARLY,
                title = "Yearly",
                priceFormatted = "$29.99",
                period = "/ year",
                billingNote = "Save 50% • Best Value",
                discountBadge = "SAVE 50%",
                isBestValue = true,
                isSelected = true
            )
        )

        val PREMIUM_BENEFITS = listOf(
            "All available server locations (60+ countries)",
            "Ultra-high speed 10Gbps dedicated servers",
            "Priority routing with zero bandwidth throttling",
            "100% Ad-free browsing & streaming experience",
            "Smart AI server selection for lowest latency",
            "24/7 VIP priority customer support",
            "Up to 10 simultaneous connected devices",
            "Military-grade AES-256 & ChaCha20 encryption"
        )
    }
}
