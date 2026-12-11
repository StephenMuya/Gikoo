package com.gikoo.app.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

enum class GikooTab(val route: String, val label: String) {
    DISCOVER("discover", "Discover"),
    LIVE("live", "Live"),
    BAG("bag", "Bag"),
    GUARANTEE("guarantee", "Guarantee"),
    PROFILE("profile", "Profile")
}

enum class ShoeCategory(val label: String) {
    ALL("All Shoes"),
    SNEAKERS("Sneakers"),
    BOOTS("Boots"),
    FORMAL("Formal"),
    UNDER_2500("Under KES 2,500")
}

@Immutable
data class InspectionPoint(
    val title: String,
    val detail: String,
    val passed: Boolean = true
)

@Immutable
data class ShoeItem(
    val id: String,
    val title: String,
    val brand: String,
    val category: ShoeCategory,
    val euSize: Int,
    val ukSize: String,
    val conditionGrade: String,
    val conditionScore: String,
    val vendorName: String,
    val stallLocation: String,
    val stallCode: String,
    val vendorPriceKes: Int,
    val estimatedRetailKes: Int,
    val imageUrls: List<String>,
    @DrawableRes val fallbackDrawable: Int,
    val inspectionId: String,
    val inspectorName: String,
    val inspectedAt: String,
    val checklist: List<InspectionPoint>,
    val description: String,
    val stockLeft: Int = 1
) {
    val thumbnailUrl: String = imageUrls.firstOrNull()?.replace("w=900&q=85", "w=540&q=80") ?: ""
}

@Immutable
sealed interface BargainStatus {
    data object Idle : BargainStatus
    data object CheckingWithStall : BargainStatus
    data class Accepted(val agreedKes: Int, val vendorNote: String) : BargainStatus
    data class Countered(val counterKes: Int, val vendorNote: String) : BargainStatus
    data class Declined(val floorHintKes: Int, val vendorNote: String) : BargainStatus
}

@Immutable
data class LiveChatEvent(
    val id: String,
    val sender: String,
    val message: String,
    val bidKes: Int? = null,
    val isUser: Boolean = false,
    val isSystem: Boolean = false,
    val timeAgo: String = "now"
)

@Immutable
data class LiveSession(
    val id: String,
    val title: String,
    val marketSection: String,
    val vendorName: String,
    val stallCode: String,
    val viewerCount: Int,
    val featuredShoeId: String,
    val currentBidKes: Int,
    val buyNowKes: Int,
    val minIncrementKes: Int,
    val remainingLeft: Int,
    val stageImageUrl: String,
    @DrawableRes val stageFallbackDrawable: Int,
    val chatEvents: List<LiveChatEvent>
)

@Immutable
data class DeliveryZone(
    val name: String,
    val riderFeeKes: Int,
    val etaLabel: String
)

@Immutable
data class CartItem(
    val shoe: ShoeItem,
    val agreedPriceKes: Int,
    val wasBargained: Boolean = false,
    val wonFromLive: Boolean = false
)

enum class PaymentMethod(val title: String, val subtitle: String) {
    MPESA_EXPRESS(
        title = "M-Pesa Express (STK Push)",
        subtitle = "Instant prompt on your Safaricom phone • Held in Gikoo escrow until delivery"
    ),
    PAY_ON_INSPECTION(
        title = "Pay on Inspection",
        subtitle = "Inspect the cleaned pair with our rider before paying via M-Pesa or cash"
    )
}

enum class OrderStage(val title: String, val subtitle: String, val stepIndex: Int) {
    SOURCED_AT_STALL(
        title = "Sourced & QA Verified at Stall",
        subtitle = "Field agent verified 5-point seal and paid vendor 100% of item price",
        stepIndex = 0
    ),
    CLEANED_AND_PACKED(
        title = "Deep Cleaned & Eco-Packed",
        subtitle = "UV insole sanitization, sole scrub, and tamper-evident Gikoo dust box",
        stepIndex = 1
    ),
    OUT_FOR_DELIVERY(
        title = "Out for Delivery in Nairobi",
        subtitle = "Rider en route to your drop-off point with inspection receipt",
        stepIndex = 2
    ),
    DELIVERED(
        title = "Delivered & Inspected",
        subtitle = "48-hour fault refund guarantee active on this order",
        stepIndex = 3
    )
}

@Immutable
data class ActiveOrder(
    val orderCode: String,
    val items: List<CartItem>,
    val vendorSubtotalKes: Int,
    val qaFeeKes: Int,
    val cleaningFeeKes: Int,
    val deliveryFeeKes: Int,
    val totalPayableKes: Int,
    val paymentMethod: PaymentMethod,
    val mpesaPhone: String,
    val deliveryZone: DeliveryZone,
    val stage: OrderStage,
    val riderName: String,
    val riderPlate: String,
    val faultReported: Boolean = false
)

@Immutable
data class AgentInspectionDraft(
    val stallInput: String = "Kamukunji Line 4 • Stall #19",
    val itemTitle: String = "Nike Air Max 90 — Wolf Grey (EU 42)",
    val vendorPriceInput: String = "3200",
    val soleChecked: Boolean = true,
    val stitchingChecked: Boolean = true,
    val insoleChecked: Boolean = true,
    val lacesChecked: Boolean = true,
    val materialChecked: Boolean = false,
    val loggedLogs: List<LoggedStallRecord> = emptyList()
)

@Immutable
data class LoggedStallRecord(
    val inspectionId: String,
    val itemTitle: String,
    val stall: String,
    val vendorPriceKes: Int,
    val timestamp: String
)

fun formatKes(amount: Int): String {
    if (amount < 1000 && amount > -1000) return "KES $amount"
    val negative = amount < 0
    val absVal = if (negative) -amount else amount
    val digits = absVal.toString()
    val len = digits.length
    val sb = StringBuilder(len + len / 3 + 5)
    sb.append("KES ")
    if (negative) sb.append('-')
    for (i in 0 until len) {
        if (i > 0 && (len - i) % 3 == 0) {
            sb.append(',')
        }
        sb.append(digits[i])
    }
    return sb.toString()
}
