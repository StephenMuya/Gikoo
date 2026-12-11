package com.gikoo.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AssignmentTurnedIn
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.GppGood
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gikoo.app.model.AgentInspectionDraft
import com.gikoo.app.model.formatKes
import com.gikoo.app.ui.theme.BorderSand
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.MonoTagStyle
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SageBorder
import com.gikoo.app.ui.theme.SoftSageTint
import com.gikoo.app.ui.theme.TabularPriceStyle
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmStone

@Composable
fun GuaranteeScreen(
    showAgentPreview: Boolean,
    agentDraft: AgentInspectionDraft,
    onToggleAgentPreview: (Boolean) -> Unit,
    onUpdateAgentDraft: ((AgentInspectionDraft) -> AgentInspectionDraft) -> Unit,
    onSubmitAgentInspection: () -> Unit,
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
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Gikoo Guarantee",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = "Bridging Nairobi's Gikomba market stalls with verifiable quality assurance, zero-cut vendor payouts, and instant fault refunds.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        // Mode Switcher: Buyer Guarantee vs Vendor / Agent Preview
        item {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = WarmStone,
                border = BorderStroke(1.dp, BorderSand),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    SegmentTabButton(
                        title = "How Gikoo Works",
                        selected = !showAgentPreview,
                        onClick = { onToggleAgentPreview(false) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("guarantee_buyer_tab")
                    )
                    SegmentTabButton(
                        title = "Vendor / Agent Preview",
                        selected = showAgentPreview,
                        onClick = { onToggleAgentPreview(true) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("guarantee_agent_tab")
                    )
                }
            }
        }

        if (!showAgentPreview) {
            // 100% Vendor Payout Editorial Hero Card
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = DeepForestGreen,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.GppGood,
                                contentDescription = null,
                                tint = SoftSageTint,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "FAIR MARKET COMMERCE",
                                style = MonoTagStyle.copy(
                                    color = SoftSageTint,
                                    letterSpacing = 0.8.sp
                                )
                            )
                        }
                        Text(
                            text = "Vendors set their own price and keep 100% of every shilling.",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                color = PureWhite,
                                lineHeight = 25.sp
                            )
                        )
                        Text(
                            text = "No hidden commissions, no TikTok follower minimums to go live. Gikoo earns only from clearly itemised Quality Assurance, Deep Cleaning, and Nairobi Rider fees at checkout.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = SoftSageTint.copy(alpha = 0.9f),
                                lineHeight = 18.sp
                            )
                        )
                    }
                }
            }

            // 4-Step Editorial Process
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = PureWhite,
                    border = BorderStroke(1.dp, BorderSand),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "From Gikomba Stall to Your Door",
                            style = MaterialTheme.typography.titleMedium
                        )
                        ProcessStepRow(
                            step = "01",
                            icon = Icons.Rounded.Storefront,
                            title = "Direct Stall Sourcing",
                            description = "Trained Nairobi field agents work directly across Kamukunji, Quarry Road, and Bridge Section stalls."
                        )
                        ProcessStepRow(
                            step = "02",
                            icon = Icons.Rounded.FactCheck,
                            title = "On-the-Spot 5-Point QA",
                            description = "Soles, stitching, insoles, eyelets, and leather authenticity are verified while the seller is still present — faults never leave the market."
                        )
                        ProcessStepRow(
                            step = "03",
                            icon = Icons.Rounded.CleaningServices,
                            title = "Deep Cleaning & Eco-Packing",
                            description = "Every pair undergoes pH-neutral foam cleaning, UV ozone sanitization, and tamper-evident packaging."
                        )
                        ProcessStepRow(
                            step = "04",
                            icon = Icons.Rounded.DeliveryDining,
                            title = "Same-Day Rider Delivery & Refunds",
                            description = "Inspect at delivery. If any undisclosed fault appears within 48 hours, our rider returns the pair to the stall and you receive a 100% M-Pesa refund."
                        )
                    }
                }
            }

            // Expandable Return & Dispute Policies
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Return, Refund & Dispute Policies",
                        style = MaterialTheme.typography.titleMedium
                    )
                    PolicyAccordionCard(
                        title = "Faulty or Misgraded Item Refund",
                        body = "If a shoe arrives with sole separation, torn stitching, or condition below its stamped QA grade, reject it with the rider on the spot or open a claim within 48 hours. Gikoo refunds 100% of the item + service fees via M-Pesa within 2 hours and returns the pair directly to the stall."
                    )
                    PolicyAccordionCard(
                        title = "Sizing & Fit Exchange Window",
                        body = "Because secondhand Gikomba pairs are often 1-of-1 finds, every listing includes verified EU & UK measurements. If the size doesn't fit on delivery, you may decline on inspection and pay only the rider dispatch fee (KES 200–300)."
                    )
                    PolicyAccordionCard(
                        title = "Live Selling Escrow Protection",
                        body = "Winning a live auction or tapping Buy Now locks the pair with our on-site field agent immediately. Payment sits in Gikoo escrow until the 5-point QA seal is confirmed and dispatched."
                    )
                }
            }
        } else {
            // Interactive Vendor / Field Agent Preview
            item {
                FieldAgentPreviewSection(
                    draft = agentDraft,
                    onUpdateDraft = onUpdateAgentDraft,
                    onSubmitLog = onSubmitAgentInspection
                )
            }
        }
    }
}

@Composable
private fun SegmentTabButton(
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = if (selected) PureWhite else WarmStone,
        shadowElevation = if (selected) 1.dp else 0.dp,
        modifier = modifier.height(42.dp)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 13.sp,
                    color = if (selected) DeepCharcoal else MutedSlate,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                )
            )
        }
    }
}

@Composable
private fun ProcessStepRow(
    step: String,
    icon: ImageVector,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            color = SoftSageTint,
            shape = CircleShape,
            border = BorderStroke(1.dp, SageBorder),
            modifier = Modifier.size(38.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = DeepForestGreen,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = step,
                    style = MonoTagStyle.copy(color = DeepForestGreen, fontWeight = FontWeight.Bold)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall
                )
            }
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall.copy(lineHeight = 17.sp)
            )
        }
    }
}

@Composable
private fun PolicyAccordionCard(
    title: String,
    body: String
) {
    var expanded by remember { mutableStateOf(false) }
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, BorderSand),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse policy" else "Expand policy",
                    tint = MutedSlate
                )
            }
            AnimatedVisibility(visible = expanded) {
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun FieldAgentPreviewSection(
    draft: AgentInspectionDraft,
    onUpdateDraft: ((AgentInspectionDraft) -> AgentInspectionDraft) -> Unit,
    onSubmitLog: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Agent Mode Banner
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = SoftSageTint,
            border = BorderStroke(1.dp, SageBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AssignmentTurnedIn,
                    contentDescription = null,
                    tint = DeepForestGreen,
                    modifier = Modifier.size(22.dp)
                )
                Column {
                    Text(
                        text = "Field Agent Stall Inspection Terminal",
                        style = MaterialTheme.typography.titleSmall.copy(color = DeepForestGreen)
                    )
                    Text(
                        text = "Preview how Nairobi agents log 5-point inspections at the stall before paying vendors.",
                        style = MaterialTheme.typography.bodySmall.copy(color = DeepCharcoal)
                    )
                }
            }
        }

        // Interactive Stall Inspection Form
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = PureWhite,
            border = BorderStroke(1.dp, BorderSand),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("agent_inspection_form")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Log New Stall Inspection",
                    style = MaterialTheme.typography.titleMedium
                )

                OutlinedTextField(
                    value = draft.stallInput,
                    onValueChange = { value -> onUpdateDraft { it.copy(stallInput = value) } },
                    label = { Text("Gikomba Market Section & Stall") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DeepForestGreen,
                        unfocusedBorderColor = BorderSand
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = draft.itemTitle,
                    onValueChange = { value -> onUpdateDraft { it.copy(itemTitle = value) } },
                    label = { Text("Footwear Model & Size") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DeepForestGreen,
                        unfocusedBorderColor = BorderSand
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = draft.vendorPriceInput,
                    onValueChange = { value ->
                        onUpdateDraft { it.copy(vendorPriceInput = value.filter { c -> c.isDigit() }) }
                    },
                    label = { Text("Vendor Asking Price (100% Payout)") },
                    prefix = { Text("KES ", style = MonoTagStyle) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = DeepForestGreen,
                        unfocusedBorderColor = BorderSand
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                HorizontalDivider(thickness = 1.dp, color = BorderSand)

                Text(
                    text = "Mandatory 5-Point Stall Checklist",
                    style = MaterialTheme.typography.titleSmall
                )

                AgentCheckRow(
                    label = "1. Sole Integrity & Zero Separation",
                    checked = draft.soleChecked,
                    onToggle = { onUpdateDraft { d -> d.copy(soleChecked = !d.soleChecked) } }
                )
                AgentCheckRow(
                    label = "2. Upper Stitching & Bonding Secure",
                    checked = draft.stitchingChecked,
                    onToggle = { onUpdateDraft { d -> d.copy(stitchingChecked = !d.stitchingChecked) } }
                )
                AgentCheckRow(
                    label = "3. Insole Cleanable & Structurally Intact",
                    checked = draft.insoleChecked,
                    onToggle = { onUpdateDraft { d -> d.copy(insoleChecked = !d.insoleChecked) } }
                )
                AgentCheckRow(
                    label = "4. Laces, Eyelets & Heel Collar Verified",
                    checked = draft.lacesChecked,
                    onToggle = { onUpdateDraft { d -> d.copy(lacesChecked = !d.lacesChecked) } }
                )
                AgentCheckRow(
                    label = "5. Authenticity & Material Grade Verified",
                    checked = draft.materialChecked,
                    onToggle = { onUpdateDraft { d -> d.copy(materialChecked = !d.materialChecked) } },
                    testTag = "agent_check_material"
                )

                Button(
                    onClick = onSubmitLog,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepForestGreen,
                        contentColor = PureWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("agent_issue_seal_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Issue QA Verification Seal")
                }
            }
        }

        // Shift Inspection Log
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = PureWhite,
            border = BorderStroke(1.dp, BorderSand),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Today's Stall QA Shift Log (${draft.loggedLogs.size})",
                    style = MaterialTheme.typography.titleMedium
                )
                draft.loggedLogs.forEach { rec ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${rec.inspectionId} • ${rec.timestamp}",
                                style = MonoTagStyle.copy(color = DeepForestGreen, fontSize = 10.5.sp)
                            )
                            Text(
                                text = rec.itemTitle,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = rec.stall,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Text(
                            text = formatKes(rec.vendorPriceKes),
                            style = TabularPriceStyle.copy(fontSize = 13.5.sp, color = DeepCharcoal)
                        )
                    }
                    HorizontalDivider(thickness = 1.dp, color = BorderSand)
                }
            }
        }
    }
}

@Composable
private fun AgentCheckRow(
    label: String,
    checked: Boolean,
    onToggle: () -> Unit,
    testTag: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onToggle)
            .let { if (testTag != null) it.testTag(testTag) else it }
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { onToggle() },
            colors = CheckboxDefaults.colors(
                checkedColor = DeepForestGreen,
                uncheckedColor = MutedSlate
            )
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = if (checked) DeepCharcoal else MutedSlate,
                fontWeight = if (checked) FontWeight.Medium else FontWeight.Normal
            )
        )
    }
}
