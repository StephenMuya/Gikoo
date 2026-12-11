package com.gikoo.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.RadioButtonChecked
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.ReportProblem
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gikoo.app.model.ActiveOrder
import com.gikoo.app.model.CartItem
import com.gikoo.app.model.DeliveryZone
import com.gikoo.app.model.OrderStage
import com.gikoo.app.model.PaymentMethod
import com.gikoo.app.model.formatKes
import com.gikoo.app.ui.components.EditorialShoeImage
import com.gikoo.app.ui.theme.BorderSand
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.MonoTagStyle
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SageBorder
import com.gikoo.app.ui.theme.SoftSageTint
import com.gikoo.app.ui.theme.SoftTerracottaTint
import com.gikoo.app.ui.theme.SubtleInk
import com.gikoo.app.ui.theme.TabularPriceStyle
import com.gikoo.app.ui.theme.TerracottaBorder
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmStone
import com.gikoo.app.ui.theme.WarmTerracotta

@Composable
fun BagScreen(
    cartItems: List<CartItem>,
    selectedZone: DeliveryZone,
    vendorSubtotalKes: Int,
    qaFeeKes: Int,
    cleaningFeeKes: Int,
    deliveryFeeKes: Int,
    totalPayableKes: Int,
    selectedPaymentMethod: PaymentMethod,
    mpesaPhone: String,
    isProcessingCheckout: Boolean,
    activeOrder: ActiveOrder?,
    onRemoveItem: (String) -> Unit,
    onChangeZoneClick: () -> Unit,
    onSelectPayment: (PaymentMethod) -> Unit,
    onMpesaPhoneChange: (String) -> Unit,
    onPlaceOrder: () -> Unit,
    onAdvanceOrderStage: () -> Unit,
    onReportFault: () -> Unit,
    onContinueShopping: () -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState(),
    trackerListState: LazyListState = rememberLazyListState()
) {
    if (activeOrder != null) {
        OrderTrackerView(
            order = activeOrder,
            onAdvanceStage = onAdvanceOrderStage,
            onReportFault = onReportFault,
            onContinueShopping = onContinueShopping,
            modifier = modifier,
            listState = trackerListState
        )
        return
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .background(WarmAlabaster)
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(contentType = "bag_header") {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Your Bag & Checkout",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Vendors keep 100% of their item price. Gikoo service fees are itemised below.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        if (cartItems.isEmpty()) {
            item(contentType = "empty_bag") {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, BorderSand),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ShoppingBag,
                            contentDescription = null,
                            tint = SubtleInk,
                            modifier = Modifier.size(38.dp)
                        )
                        Text(
                            text = "Your Gikoo bag is empty",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Text(
                            text = "Explore stall-verified sneakers, boots, and loafers from Nairobi's Gikomba vendors.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Button(
                            onClick = onContinueShopping,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DeepCharcoal,
                                contentColor = PureWhite
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("bag_explore_button")
                        ) {
                            Text("Browse Verified Drops")
                        }
                    }
                }
            }
        } else {
            // Itemized Cart
            items(
                items = cartItems,
                key = { it.shoe.id },
                contentType = { "cart_item" }
            ) { item ->
                CartItemCard(
                    item = item,
                    onRemove = { onRemoveItem(item.shoe.id) }
                )
            }

            // Transparent Fee Breakdown Card
            item(contentType = "fee_breakdown") {
                TransparentFeeBreakdownCard(
                    pairCount = cartItems.size,
                    vendorSubtotalKes = vendorSubtotalKes,
                    qaFeeKes = qaFeeKes,
                    cleaningFeeKes = cleaningFeeKes,
                    deliveryFeeKes = deliveryFeeKes,
                    totalPayableKes = totalPayableKes,
                    selectedZone = selectedZone,
                    onChangeZoneClick = onChangeZoneClick
                )
            }

            // Simulated M-Pesa / Pay on Inspection Selector
            item(contentType = "payment_method") {
                PaymentMethodCard(
                    selectedPaymentMethod = selectedPaymentMethod,
                    mpesaPhone = mpesaPhone,
                    onSelectPayment = onSelectPayment,
                    onMpesaPhoneChange = onMpesaPhoneChange
                )
            }

            // Primary Checkout CTA
            item(contentType = "checkout_cta") {
                Button(
                    onClick = onPlaceOrder,
                    enabled = !isProcessingCheckout,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepForestGreen,
                        contentColor = PureWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("checkout_confirm_button")
                ) {
                    if (isProcessingCheckout) {
                        CircularProgressIndicator(
                            color = PureWhite,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = if (selectedPaymentMethod == PaymentMethod.MPESA_EXPRESS) {
                                "Sending M-Pesa STK Push…"
                            } else {
                                "Locking Pair at Stall…"
                            },
                            style = MaterialTheme.typography.labelLarge.copy(color = PureWhite)
                        )
                    } else {
                        val ctaText = if (selectedPaymentMethod == PaymentMethod.MPESA_EXPRESS) {
                            "Pay ${formatKes(totalPayableKes)} via M-Pesa Express"
                        } else {
                            "Confirm Order • Pay ${formatKes(totalPayableKes)} on Delivery"
                        }
                        Text(
                            text = ctaText,
                            style = TabularPriceStyle.copy(fontSize = 15.sp, color = PureWhite)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CartItemCard(
    item: CartItem,
    onRemove: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, BorderSand),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cart_item_${item.shoe.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            EditorialShoeImage(
                imageUrl = item.shoe.thumbnailUrl,
                fallbackDrawable = item.shoe.fallbackDrawable,
                contentDescription = item.shoe.title,
                targetSizePx = 240,
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = item.shoe.stallCode,
                        style = MonoTagStyle.copy(fontSize = 10.sp, color = DeepForestGreen)
                    )
                    if (item.wasBargained) {
                        Surface(
                            color = SoftSageTint,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "Agreed Offer",
                                style = MonoTagStyle.copy(fontSize = 9.5.sp, color = DeepForestGreen),
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                            )
                        }
                    } else if (item.wonFromLive) {
                        Surface(
                            color = SoftTerracottaTint,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = "Live Drop",
                                style = MonoTagStyle.copy(fontSize = 9.5.sp, color = WarmTerracotta),
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Text(
                    text = "${item.shoe.brand} ${item.shoe.title}",
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "EU ${item.shoe.euSize} (${item.shoe.ukSize}) • ${item.shoe.vendorName}, ${item.shoe.stallLocation}",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = formatKes(item.agreedPriceKes),
                    style = TabularPriceStyle.copy(fontSize = 15.sp, color = DeepCharcoal)
                )
            }

            IconButton(
                onClick = onRemove,
                modifier = Modifier.testTag("remove_cart_${item.shoe.id}")
            ) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = "Remove ${item.shoe.title} from bag",
                    tint = MutedSlate
                )
            }
        }
    }
}

@Composable
private fun TransparentFeeBreakdownCard(
    pairCount: Int,
    vendorSubtotalKes: Int,
    qaFeeKes: Int,
    cleaningFeeKes: Int,
    deliveryFeeKes: Int,
    totalPayableKes: Int,
    selectedZone: DeliveryZone,
    onChangeZoneClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, BorderSand),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("transparent_fee_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(11.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Transparent Fee Breakdown",
                    style = MaterialTheme.typography.titleMedium
                )
                Surface(
                    color = SoftSageTint,
                    shape = RoundedCornerShape(999.dp)
                ) {
                    Text(
                        text = "0% Seller Cut",
                        style = MonoTagStyle.copy(
                            color = DeepForestGreen,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            FeeRow(
                label = "Vendor Item Total",
                sublabel = "100% paid directly to Gikomba stall owner",
                amountKes = vendorSubtotalKes,
                highlightGreen = true
            )
            FeeRow(
                label = "Stall QA Inspection Fee",
                sublabel = "5-point on-the-spot agent check (KES 150 × $pairCount)",
                amountKes = qaFeeKes
            )
            FeeRow(
                label = "Deep Cleaning & Eco-Packaging",
                sublabel = "UV sanitization, foam scrub & sealed box (KES 200 × $pairCount)",
                amountKes = cleaningFeeKes
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Nairobi Rider Delivery",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = DeepCharcoal,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Text(
                        text = "${selectedZone.name} • ${selectedZone.etaLabel} (Change)",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = DeepForestGreen,
                            fontWeight = FontWeight.Medium
                        ),
                        modifier = Modifier
                            .padding(top = 1.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .testTag("bag_change_zone")
                    )
                }
                OutlinedButton(
                    onClick = onChangeZoneClick,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, BorderSand),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text(
                        text = formatKes(deliveryFeeKes),
                        style = TabularPriceStyle.copy(fontSize = 13.sp, color = DeepCharcoal)
                    )
                }
            }

            HorizontalDivider(thickness = 1.dp, color = BorderSand)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Total Payable",
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp)
                )
                Text(
                    text = formatKes(totalPayableKes),
                    style = TabularPriceStyle.copy(fontSize = 20.sp, color = DeepCharcoal)
                )
            }
        }
    }
}

@Composable
private fun FeeRow(
    label: String,
    sublabel: String,
    amountKes: Int,
    highlightGreen: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = DeepCharcoal,
                    fontWeight = FontWeight.Medium
                )
            )
            Text(
                text = sublabel,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = if (highlightGreen) DeepForestGreen else MutedSlate
                )
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = formatKes(amountKes),
            style = TabularPriceStyle.copy(
                fontSize = 14.sp,
                color = if (highlightGreen) DeepForestGreen else DeepCharcoal
            )
        )
    }
}

@Composable
private fun PaymentMethodCard(
    selectedPaymentMethod: PaymentMethod,
    mpesaPhone: String,
    onSelectPayment: (PaymentMethod) -> Unit,
    onMpesaPhoneChange: (String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, BorderSand),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Payment Method",
                style = MaterialTheme.typography.titleMedium
            )

            PaymentMethod.entries.forEach { method ->
                val selected = method == selectedPaymentMethod
                Surface(
                    onClick = { onSelectPayment(method) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (selected) SoftSageTint else WarmAlabaster,
                    border = BorderStroke(1.dp, if (selected) DeepForestGreen else BorderSand),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("payment_${method.name.lowercase()}")
                ) {
                    Column(
                        modifier = Modifier.padding(13.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = if (selected) Icons.Rounded.RadioButtonChecked else Icons.Rounded.RadioButtonUnchecked,
                                contentDescription = method.title,
                                tint = if (selected) DeepForestGreen else MutedSlate,
                                modifier = Modifier.size(20.dp)
                            )
                            Icon(
                                imageVector = if (method == PaymentMethod.MPESA_EXPRESS) Icons.Rounded.PhoneAndroid else Icons.Rounded.Payments,
                                contentDescription = null,
                                tint = DeepCharcoal,
                                modifier = Modifier.size(18.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = method.title,
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = method.subtitle,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }

                        if (selected && method == PaymentMethod.MPESA_EXPRESS) {
                            OutlinedTextField(
                                value = mpesaPhone,
                                onValueChange = onMpesaPhoneChange,
                                label = { Text("Safaricom M-Pesa Number") },
                                prefix = { Text("+254 ", style = MonoTagStyle) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = DeepForestGreen,
                                    unfocusedBorderColor = SageBorder,
                                    focusedContainerColor = PureWhite,
                                    unfocusedContainerColor = PureWhite
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("mpesa_phone_input")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OrderTrackerView(
    order: ActiveOrder,
    onAdvanceStage: () -> Unit,
    onReportFault: () -> Unit,
    onContinueShopping: () -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState()
) {
    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .background(WarmAlabaster)
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SoftSageTint,
                border = BorderStroke(1.dp, SageBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = "Order confirmed",
                            tint = DeepForestGreen,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "Order Confirmed • ${order.orderCode}",
                            style = MonoTagStyle.copy(
                                fontSize = 13.sp,
                                color = DeepForestGreen,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                    Text(
                        text = order.stage.title,
                        style = MaterialTheme.typography.headlineSmall.copy(color = DeepCharcoal)
                    )
                    Text(
                        text = "Delivering to ${order.deliveryZone.name} • ${order.paymentMethod.title}",
                        style = MaterialTheme.typography.bodySmall.copy(color = DeepForestGreen)
                    )
                }
            }
        }

        // Live 4-Stage Fulfillment Tracker
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSand),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("live_order_tracker")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Live Gikoo Fulfillment",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Surface(
                            onClick = onAdvanceStage,
                            shape = RoundedCornerShape(999.dp),
                            color = WarmStone,
                            modifier = Modifier.testTag("simulate_next_stage_button")
                        ) {
                            Text(
                                text = "Simulate Next Stage →",
                                style = MonoTagStyle.copy(fontSize = 10.sp, color = DeepCharcoal),
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                            )
                        }
                    }

                    OrderStage.entries.forEach { stage ->
                        val completed = stage.stepIndex <= order.stage.stepIndex
                        val isCurrent = stage == order.stage
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(11.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(if (completed) DeepForestGreen else WarmStone),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isCurrent) Icons.Rounded.LocalShipping else Icons.Rounded.CheckCircle,
                                    contentDescription = stage.title,
                                    tint = if (completed) PureWhite else SubtleInk,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stage.title,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        color = if (completed) DeepCharcoal else SubtleInk
                                    )
                                )
                                Text(
                                    text = stage.subtitle,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = if (completed) MutedSlate else SubtleInk
                                    )
                                )
                            }
                        }
                    }

                    HorizontalDivider(thickness = 1.dp, color = BorderSand)

                    // Rider info
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(9.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeliveryDining,
                                contentDescription = null,
                                tint = DeepForestGreen,
                                modifier = Modifier.size(22.dp)
                            )
                            Column {
                                Text(
                                    text = "Gikoo Rider: ${order.riderName}",
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "Bike ${order.riderPlate} • ETA ${order.deliveryZone.etaLabel}",
                                    style = MonoTagStyle.copy(fontSize = 10.5.sp, color = MutedSlate)
                                )
                            }
                        }
                        Text(
                            text = formatKes(order.totalPayableKes),
                            style = TabularPriceStyle.copy(fontSize = 15.sp, color = DeepCharcoal)
                        )
                    }
                }
            }
        }

        // Fault Refund Guarantee Action
        item {
            if (order.faultReported) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SoftTerracottaTint,
                    border = BorderStroke(1.dp, TerracottaBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Fault Refund Claim Active",
                            style = MaterialTheme.typography.titleSmall.copy(color = WarmTerracotta)
                        )
                        Text(
                            text = "Rider return pickup assigned. Full refund of ${formatKes(order.totalPayableKes)} queued to ${order.mpesaPhone}.",
                            style = MaterialTheme.typography.bodySmall.copy(color = DeepCharcoal)
                        )
                    }
                }
            } else {
                OutlinedButton(
                    onClick = onReportFault,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, TerracottaBorder),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmTerracotta),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("report_fault_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ReportProblem,
                        contentDescription = null,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Spot a Fault? Request Instant Refund")
                }
            }
        }

        item {
            Button(
                onClick = onContinueShopping,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DeepCharcoal,
                    contentColor = PureWhite
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("order_continue_shopping")
            ) {
                Text("Explore More Gikomba Drops")
            }
        }
    }
}
