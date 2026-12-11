package com.gikoo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.LiveTv
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gikoo.app.auth.authStateFlow
import com.gikoo.app.auth.signOutFromGoogle
import com.gikoo.app.data.GikooRepository
import com.gikoo.app.model.GikooTab
import com.gikoo.app.ui.components.DeliveryZonePickerSheet
import com.gikoo.app.ui.components.GikooBottomNavBar
import com.gikoo.app.ui.components.GikooToastOverlay
import com.gikoo.app.ui.screens.AuthScreen
import com.gikoo.app.ui.screens.BagScreen
import com.gikoo.app.ui.screens.DiscoverScreen
import com.gikoo.app.ui.screens.GuaranteeScreen
import com.gikoo.app.ui.screens.LiveScreen
import com.gikoo.app.ui.screens.ProductDetailSheet
import com.gikoo.app.ui.screens.ProfileScreen
import com.gikoo.app.ui.screens.SplashScreen
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.gikoo.app.ui.theme.DeepCharcoal
import com.gikoo.app.ui.theme.DeepForestGreen
import com.gikoo.app.ui.theme.GikooTheme
import com.gikoo.app.ui.theme.MutedSlate
import com.gikoo.app.ui.theme.PureWhite
import com.gikoo.app.ui.theme.WarmAlabaster
import com.gikoo.app.ui.theme.WarmStone
import com.gikoo.app.viewmodel.GikooUiState
import com.gikoo.app.viewmodel.GikooViewModel

private enum class RootStage {
    SPLASH,
    AUTH,
    MAIN
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            val currentUser by remember { Firebase.auth.authStateFlow() }
                .collectAsStateWithLifecycle(initialValue = Firebase.auth.currentUser)
            var splashDismissed by rememberSaveable { mutableStateOf(false) }

            val rootStage = when {
                !splashDismissed -> RootStage.SPLASH
                currentUser == null -> RootStage.AUTH
                else -> RootStage.MAIN
            }

            val isDarkBars = rootStage == RootStage.SPLASH
            LaunchedEffect(isDarkBars) {
                if (isDarkBars) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(
                            android.graphics.Color.TRANSPARENT,
                            android.graphics.Color.TRANSPARENT
                        ),
                        navigationBarStyle = SystemBarStyle.light(
                            android.graphics.Color.TRANSPARENT,
                            android.graphics.Color.TRANSPARENT
                        )
                    )
                }
            }

            GikooTheme {
                AnimatedContent(
                    targetState = rootStage,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(280)) togetherWith
                            fadeOut(animationSpec = tween(220))
                    },
                    label = "gikoo_root_transition"
                ) { stage ->
                    when (stage) {
                        RootStage.SPLASH -> {
                            SplashScreen(
                                onGetStarted = { splashDismissed = true }
                            )
                        }
                        RootStage.AUTH -> {
                            AuthScreen(
                                onBackToSplash = { splashDismissed = false },
                                onSignedIn = { splashDismissed = true }
                            )
                        }
                        RootStage.MAIN -> {
                            val user = currentUser
                            if (user != null) {
                                val context = LocalContext.current
                                val credentialManager = remember(context) {
                                    CredentialManager.create(context)
                                }
                                val coroutineScope = rememberCoroutineScope()
                                key(user.uid) {
                                    val viewModel: GikooViewModel = viewModel(key = user.uid)
                                    GikooApp(
                                        viewModel = viewModel,
                                        currentUser = user,
                                        onSignOut = {
                                            signOutFromGoogle(
                                                credentialManager = credentialManager,
                                                scope = coroutineScope,
                                                onSignOutComplete = { splashDismissed = true }
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GikooApp(
    viewModel: GikooViewModel = viewModel(),
    currentUser: FirebaseUser? = null,
    onSignOut: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Handle system back navigation across modal sheets and secondary tabs
    BackHandler(enabled = state.selectedShoeId != null) {
        viewModel.closeShoeDetail()
    }
    BackHandler(enabled = state.selectedShoeId == null && state.activeTab != GikooTab.DISCOVER) {
        viewModel.selectTab(GikooTab.DISCOVER)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmAlabaster)
    ) {
        val isExpanded = maxWidth >= 700.dp

        if (isExpanded) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = PureWhite,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    GikooTab.entries.forEach { tab ->
                        val selected = state.activeTab == tab
                        val icon = when (tab) {
                            GikooTab.DISCOVER -> if (selected) Icons.Rounded.Explore else Icons.Outlined.Explore
                            GikooTab.LIVE -> if (selected) Icons.Rounded.LiveTv else Icons.Outlined.LiveTv
                            GikooTab.BAG -> if (selected) Icons.Rounded.ShoppingBag else Icons.Outlined.ShoppingBag
                            GikooTab.GUARANTEE -> if (selected) Icons.Rounded.VerifiedUser else Icons.Outlined.VerifiedUser
                            GikooTab.PROFILE -> if (selected) Icons.Rounded.Person else Icons.Outlined.Person
                        }
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(tab) },
                            icon = {
                                if (tab == GikooTab.BAG && state.cartItems.isNotEmpty()) {
                                    BadgedBox(
                                        badge = {
                                            Badge(
                                                containerColor = DeepForestGreen,
                                                contentColor = PureWhite
                                            ) {
                                                Text(state.cartItems.size.toString())
                                            }
                                        }
                                    ) {
                                        Icon(icon, contentDescription = tab.label)
                                    }
                                } else {
                                    Icon(icon, contentDescription = tab.label)
                                }
                            },
                            label = { Text(tab.label) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = DeepCharcoal,
                                selectedTextColor = DeepCharcoal,
                                indicatorColor = WarmStone,
                                unselectedIconColor = MutedSlate,
                                unselectedTextColor = MutedSlate
                            )
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    GikooScreenContent(
                        state = state,
                        viewModel = viewModel,
                        currentUser = currentUser,
                        onSignOut = onSignOut,
                        modifier = Modifier
                            .widthIn(max = 640.dp)
                            .fillMaxHeight()
                    )
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxSize()) {
                GikooScreenContent(
                    state = state,
                    viewModel = viewModel,
                    currentUser = currentUser,
                    onSignOut = onSignOut,
                    modifier = Modifier.fillMaxSize()
                )

                GikooBottomNavBar(
                    activeTab = state.activeTab,
                    bagCount = state.cartItems.size,
                    onSelectTab = viewModel::selectTab,
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }

        // Global Toast Feedback Banner
        GikooToastOverlay(
            message = state.toastMessage,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 12.dp)
        )

        // Product Detail & Bargaining Sheet
        val selectedShoe = state.selectedShoe
        if (selectedShoe != null) {
            ProductDetailSheet(
                shoe = selectedShoe,
                showOfferPanel = state.showOfferPanel,
                bargainStatus = state.bargainStatus,
                onDismiss = viewModel::closeShoeDetail,
                onToggleOfferPanel = viewModel::toggleOfferPanel,
                onSubmitOffer = { proposed -> viewModel.submitOffer(selectedShoe, proposed) },
                onAddToBag = { agreedKes, wasBargained ->
                    viewModel.addToBag(
                        shoe = selectedShoe,
                        agreedPriceKes = agreedKes,
                        wasBargained = wasBargained
                    )
                }
            )
        }

        // Delivery Location Picker Sheet
        if (state.showLocationSheet) {
            DeliveryZonePickerSheet(
                zones = GikooRepository.deliveryZones,
                selectedZone = state.selectedZone,
                onSelect = viewModel::selectDeliveryZone,
                onDismiss = { viewModel.openLocationSheet(false) }
            )
        }
    }
}

@Composable
private fun GikooScreenContent(
    state: GikooUiState,
    viewModel: GikooViewModel,
    currentUser: FirebaseUser?,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Hoisted scroll states preserve scroll offset instantaneously across tab switches
    val discoverGridState = rememberLazyGridState()
    val bagListState = rememberLazyListState()
    val trackerListState = rememberLazyListState()
    val guaranteeListState = rememberLazyListState()
    val profileListState = rememberLazyListState()

    val openLocationPicker = remember(viewModel) { { viewModel.openLocationSheet(true) } }
    val jumpToLive = remember(viewModel) { { viewModel.selectTab(GikooTab.LIVE) } }
    val jumpToBag = remember(viewModel) { { viewModel.selectTab(GikooTab.BAG) } }
    val jumpToGuarantee = remember(viewModel) { { viewModel.selectTab(GikooTab.GUARANTEE) } }

    AnimatedContent(
        targetState = state.activeTab,
        transitionSpec = {
            (fadeIn(animationSpec = tween(150)) togetherWith fadeOut(animationSpec = tween(120)))
                .using(SizeTransform(clip = false))
        },
        label = "gikoo_tab_transition",
        modifier = modifier
    ) { tab ->
        when (tab) {
            GikooTab.DISCOVER -> {
                DiscoverScreen(
                    selectedZone = state.selectedZone,
                    searchQuery = state.searchQuery,
                    selectedCategory = state.selectedCategory,
                    shoes = state.filteredCatalog,
                    liveSessionCount = state.liveSessions.size,
                    onLocationClick = openLocationPicker,
                    onSearchChange = viewModel::updateSearchQuery,
                    onCategorySelect = viewModel::selectCategory,
                    onShoeClick = viewModel::openShoeDetail,
                    onJumpToLive = jumpToLive,
                    gridState = discoverGridState
                )
            }
            GikooTab.LIVE -> {
                val activeSession = state.activeLiveSession
                val featuredShoe = remember(activeSession.featuredShoeId, state.catalog) {
                    state.catalog.find { it.id == activeSession.featuredShoeId }
                }
                LiveScreen(
                    sessions = state.liveSessions,
                    activeSession = activeSession,
                    featuredShoe = featuredShoe,
                    showBidDrawer = state.showLiveBidDrawer,
                    onSelectSession = viewModel::selectLiveSession,
                    onOpenBidDrawer = viewModel::toggleLiveBidDrawer,
                    onPlaceBid = viewModel::placeLiveBid,
                    onBuyNow = viewModel::buyNowFromLive,
                    onSendChat = viewModel::sendLiveChatMessage,
                    onInspectFeaturedShoe = viewModel::openShoeDetail
                )
            }
            GikooTab.BAG -> {
                BagScreen(
                    cartItems = state.cartItems,
                    selectedZone = state.selectedZone,
                    vendorSubtotalKes = state.vendorSubtotalKes,
                    qaFeeKes = state.qaFeeKes,
                    cleaningFeeKes = state.cleaningFeeKes,
                    deliveryFeeKes = state.deliveryFeeKes,
                    totalPayableKes = state.totalPayableKes,
                    selectedPaymentMethod = state.selectedPaymentMethod,
                    mpesaPhone = state.mpesaPhone,
                    isProcessingCheckout = state.isProcessingCheckout,
                    activeOrder = state.activeOrder,
                    onRemoveItem = viewModel::removeFromBag,
                    onChangeZoneClick = openLocationPicker,
                    onSelectPayment = viewModel::selectPaymentMethod,
                    onMpesaPhoneChange = viewModel::updateMpesaPhone,
                    onPlaceOrder = viewModel::placeOrder,
                    onAdvanceOrderStage = viewModel::advanceOrderStage,
                    onReportFault = viewModel::reportOrderFault,
                    onContinueShopping = viewModel::startNewShoppingSession,
                    listState = bagListState,
                    trackerListState = trackerListState
                )
            }
            GikooTab.GUARANTEE -> {
                GuaranteeScreen(
                    showAgentPreview = state.showAgentPreview,
                    agentDraft = state.agentDraft,
                    onToggleAgentPreview = viewModel::toggleAgentPreview,
                    onUpdateAgentDraft = viewModel::updateAgentDraft,
                    onSubmitAgentInspection = viewModel::submitAgentInspectionLog,
                    listState = guaranteeListState
                )
            }
            GikooTab.PROFILE -> {
                val providerLabel = remember(currentUser) {
                    val hasGoogle = currentUser?.providerData?.any { it.providerId == "google.com" } == true
                    if (hasGoogle) "Google" else "Firebase Account"
                }
                ProfileScreen(
                    displayName = currentUser?.displayName,
                    email = currentUser?.email,
                    photoUrl = currentUser?.photoUrl?.toString(),
                    phoneNumber = currentUser?.phoneNumber,
                    uid = currentUser?.uid.orEmpty(),
                    isEmailVerified = currentUser?.isEmailVerified == true,
                    providerLabel = providerLabel,
                    createdAtMillis = currentUser?.metadata?.creationTimestamp,
                    lastSignInMillis = currentUser?.metadata?.lastSignInTimestamp,
                    selectedZone = state.selectedZone,
                    mpesaPhone = state.mpesaPhone,
                    bagCount = state.cartItems.size,
                    activeOrder = state.activeOrder,
                    onChangeZoneClick = openLocationPicker,
                    onOpenBagClick = jumpToBag,
                    onOpenGuaranteeClick = jumpToGuarantee,
                    onSignOut = onSignOut,
                    listState = profileListState
                )
            }
        }
    }
}
