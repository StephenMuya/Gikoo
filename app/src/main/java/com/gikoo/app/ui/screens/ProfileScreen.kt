package com.gikoo.app.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.gikoo.app.R
import com.gikoo.app.model.ActiveOrder
import com.gikoo.app.model.DeliveryZone
import com.gikoo.app.model.OrderStage
import com.gikoo.app.model.formatKes
import com.gikoo.app.ui.theme.BorderSand
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.MonoTagStyle
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.SageBorder
import com.gikoo.app.ui.theme.SoftSageTint
import com.gikoo.app.ui.theme.SoftTerracottaTint
import com.gikoo.app.ui.theme.TerracottaBorder
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmTerracotta
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay

@Composable
fun ProfileScreen(
    displayName: String?,
    email: String?,
    photoUrl: String?,
    phoneNumber: String?,
    uid: String,
    isEmailVerified: Boolean,
    providerLabel: String,
    createdAtMillis: Long?,
    lastSignInMillis: Long?,
    selectedZone: DeliveryZone,
    mpesaPhone: String,
    bagCount: Int,
    activeOrder: ActiveOrder?,
    onChangeZoneClick: () -> Unit,
    onOpenBagClick: () -> Unit,
    onOpenGuaranteeClick: () -> Unit,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState(),
) {
    val context = LocalContext.current
    val resolvedName = displayName?.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.profile_default_name)
    val resolvedEmail = email?.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.profile_not_provided)
    val resolvedPhone = phoneNumber?.takeIf { it.isNotBlank() }
        ?: mpesaPhone.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.profile_phone_checkout_hint)
    val initials = remember(resolvedName, email) { computeInitials(resolvedName, email) }
    val memberCode = remember(uid) {
        if (uid.isBlank()) "GKO-MEMBER" else "GKO-${uid.take(10).uppercase(Locale.US)}"
    }
    val memberSinceText = remember(createdAtMillis) { formatDate(createdAtMillis) }
    val lastSignInText = remember(lastSignInMillis) { formatDateTime(lastSignInMillis) }

    var copiedId by remember { mutableStateOf(false) }
    LaunchedEffect(copiedId) {
        if (copiedId) {
            delay(1800)
            copiedId = false
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .background(WarmAlabaster)
            .statusBarsPadding()
            .testTag("profile_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Editorial header
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.profile_title),
                    style = MaterialTheme.typography.headlineMedium,
                )
                Text(
                    text = stringResource(R.string.profile_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }

        // User identity hero card
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSand),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("profile_identity_card"),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    ProfileAvatar(
                        photoUrl = photoUrl,
                        initials = initials,
                        contentDescription = resolvedName,
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = resolvedName,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepCharcoal,
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.testTag("profile_display_name"),
                        )
                        Text(
                            text = resolvedEmail,
                            style = MaterialTheme.typography.bodyMedium.copy(color = MutedSlate),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.testTag("profile_email"),
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = SoftSageTint,
                            border = BorderStroke(1.dp, SageBorder),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Verified,
                                    contentDescription = null,
                                    tint = DeepForestGreen,
                                    modifier = Modifier.size(13.dp),
                                )
                                Text(
                                    text = stringResource(
                                        if (isEmailVerified) R.string.profile_verified_badge
                                        else R.string.profile_google_badge,
                                    ),
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = DeepForestGreen,
                                    ),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick activity stats
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                val bagLabel = when (bagCount) {
                    0 -> stringResource(R.string.profile_stat_bag_empty)
                    1 -> "1 pair"
                    else -> "$bagCount pairs"
                }
                val orderLabel = when (activeOrder?.stage) {
                    OrderStage.SOURCED_AT_STALL -> "At stall QA"
                    OrderStage.CLEANED_AND_PACKED -> "Cleaning"
                    OrderStage.OUT_FOR_DELIVERY -> "En route"
                    OrderStage.DELIVERED -> "Delivered"
                    null -> stringResource(R.string.profile_stat_order_none)
                }

                ProfileStatCard(
                    icon = Icons.Rounded.ShoppingBag,
                    label = stringResource(R.string.profile_stat_bag),
                    value = bagLabel,
                    onClick = onOpenBagClick,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("profile_bag_card"),
                )
                ProfileStatCard(
                    icon = Icons.Rounded.LocalShipping,
                    label = stringResource(R.string.profile_stat_order),
                    value = orderLabel,
                    onClick = onOpenBagClick,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("profile_order_card"),
                )
            }
        }

        // Account details section
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSand),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = stringResource(R.string.profile_section_account),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 12.dp),
                    )

                    AccountDetailRow(
                        icon = Icons.Rounded.Person,
                        label = stringResource(R.string.profile_label_name),
                        value = resolvedName,
                    )
                    HorizontalDivider(color = BorderSand, modifier = Modifier.padding(vertical = 12.dp))
                    AccountDetailRow(
                        icon = Icons.Rounded.Email,
                        label = stringResource(R.string.profile_label_email),
                        value = resolvedEmail,
                    )
                    HorizontalDivider(color = BorderSand, modifier = Modifier.padding(vertical = 12.dp))
                    AccountDetailRow(
                        icon = Icons.Rounded.Phone,
                        label = stringResource(R.string.profile_label_phone),
                        value = resolvedPhone,
                    )
                    HorizontalDivider(color = BorderSand, modifier = Modifier.padding(vertical = 12.dp))
                    AccountDetailRow(
                        icon = Icons.Rounded.Security,
                        label = stringResource(R.string.profile_label_provider),
                        value = providerLabel,
                    )
                    if (memberSinceText != null) {
                        HorizontalDivider(color = BorderSand, modifier = Modifier.padding(vertical = 12.dp))
                        AccountDetailRow(
                            icon = Icons.Rounded.CalendarMonth,
                            label = stringResource(R.string.profile_label_member_since),
                            value = memberSinceText,
                        )
                    }
                    if (lastSignInText != null) {
                        HorizontalDivider(color = BorderSand, modifier = Modifier.padding(vertical = 12.dp))
                        AccountDetailRow(
                            icon = Icons.Rounded.Schedule,
                            label = stringResource(R.string.profile_label_last_sign_in),
                            value = lastSignInText,
                        )
                    }
                    HorizontalDivider(color = BorderSand, modifier = Modifier.padding(vertical = 12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = SoftSageTint,
                            border = BorderStroke(1.dp, SageBorder),
                            modifier = Modifier.size(36.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Badge,
                                    contentDescription = null,
                                    tint = DeepForestGreen,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            Text(
                                text = stringResource(R.string.profile_label_member_id),
                                style = MaterialTheme.typography.bodySmall.copy(color = MutedSlate),
                            )
                            Text(
                                text = memberCode,
                                style = MonoTagStyle.copy(
                                    fontSize = 13.sp,
                                    color = DeepCharcoal,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                            )
                        }
                        IconButton(
                            onClick = {
                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                                clipboard?.setPrimaryClip(ClipData.newPlainText("Gikoo Member ID", memberCode))
                                copiedId = true
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("profile_copy_id_button"),
                        ) {
                            Icon(
                                imageVector = if (copiedId) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                                contentDescription = stringResource(R.string.profile_copy_id_cd),
                                tint = if (copiedId) DeepForestGreen else MutedSlate,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }
        }

        // Delivery zone & Buyer guarantee shortcuts
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = PureWhite,
                border = BorderStroke(1.dp, BorderSand),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(vertical = 14.dp)) {
                    Text(
                        text = stringResource(R.string.profile_section_preferences),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 2.dp),
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    ProfileActionRow(
                        icon = Icons.Rounded.LocationOn,
                        title = selectedZone.name,
                        subtitle = "${stringResource(R.string.profile_delivery_zone_label)} • ${formatKes(selectedZone.riderFeeKes)} (${selectedZone.etaLabel})",
                        onClick = onChangeZoneClick,
                        modifier = Modifier.testTag("profile_delivery_zone_row"),
                    )
                    HorizontalDivider(
                        color = BorderSand,
                        modifier = Modifier.padding(horizontal = 16.dp),
                    )
                    ProfileActionRow(
                        icon = Icons.Rounded.VerifiedUser,
                        title = stringResource(R.string.profile_guarantee_row_title),
                        subtitle = stringResource(R.string.profile_guarantee_row_subtitle),
                        onClick = onOpenGuaranteeClick,
                        modifier = Modifier.testTag("profile_guarantee_row"),
                    )
                }
            }
        }

        // Sign out CTA
        item {
            OutlinedButton(
                onClick = onSignOut,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, TerracottaBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .background(SoftTerracottaTint, RoundedCornerShape(12.dp))
                    .testTag("sign_out_button"),
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Logout,
                    contentDescription = null,
                    tint = WarmTerracotta,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.auth_sign_out),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = WarmTerracotta,
                    ),
                )
            }
        }
    }
}

@Composable
private fun ProfileAvatar(
    photoUrl: String?,
    initials: String,
    contentDescription: String,
) {
    val context = LocalContext.current
    Surface(
        shape = CircleShape,
        color = SoftSageTint,
        border = BorderStroke(1.5.dp, SageBorder),
        modifier = Modifier.size(68.dp),
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(
                text = initials,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = DeepForestGreen,
                ),
            )
            if (!photoUrl.isNullOrBlank()) {
                val request = remember(photoUrl, context) {
                    ImageRequest.Builder(context)
                        .data(photoUrl)
                        .crossfade(true)
                        .build()
                }
                AsyncImage(
                    model = request,
                    contentDescription = contentDescription,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape),
                )
            }
        }
    }
}

@Composable
private fun ProfileStatCard(
    icon: ImageVector,
    label: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = PureWhite,
        border = BorderStroke(1.dp, BorderSand),
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = DeepForestGreen,
                modifier = Modifier.size(20.dp),
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DeepCharcoal,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall.copy(color = MutedSlate),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun AccountDetailRow(
    icon: ImageVector,
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Surface(
            shape = CircleShape,
            color = SoftSageTint,
            border = BorderStroke(1.dp, SageBorder),
            modifier = Modifier.size(36.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = DeepForestGreen,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(color = MutedSlate),
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall.copy(color = DeepCharcoal),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ProfileActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Surface(
            shape = CircleShape,
            color = SoftSageTint,
            border = BorderStroke(1.dp, SageBorder),
            modifier = Modifier.size(36.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = DeepForestGreen,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(color = DeepCharcoal),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(color = MutedSlate),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = MutedSlate,
            modifier = Modifier.size(20.dp),
        )
    }
}

private fun computeInitials(displayName: String, email: String?): String {
    val words = displayName.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
    return when {
        words.size >= 2 -> "${words.first().first()}${words.last().first()}".uppercase(Locale.US)
        words.size == 1 && words.first().length >= 2 -> words.first().take(2).uppercase(Locale.US)
        !email.isNullOrBlank() -> email.take(2).uppercase(Locale.US)
        else -> "GK"
    }
}

private fun formatDate(millis: Long?): String? {
    if (millis == null || millis <= 0L) return null
    return SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(Date(millis))
}

private fun formatDateTime(millis: Long?): String? {
    if (millis == null || millis <= 0L) return null
    return SimpleDateFormat("MMM d, yyyy • HH:mm", Locale.getDefault()).format(Date(millis))
}
