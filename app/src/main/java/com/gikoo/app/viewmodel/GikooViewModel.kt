package com.gikoo.app.viewmodel

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gikoo.app.data.GikooRepository
import com.gikoo.app.model.ActiveOrder
import com.gikoo.app.model.AgentInspectionDraft
import com.gikoo.app.model.BargainStatus
import com.gikoo.app.model.CartItem
import com.gikoo.app.model.DeliveryZone
import com.gikoo.app.model.GikooTab
import com.gikoo.app.model.LiveChatEvent
import com.gikoo.app.model.LiveSession
import com.gikoo.app.model.LoggedStallRecord
import com.gikoo.app.model.OrderStage
import com.gikoo.app.model.PaymentMethod
import com.gikoo.app.model.ShoeCategory
import com.gikoo.app.model.ShoeItem
import com.gikoo.app.model.formatKes
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Immutable
data class GikooUiState(
    val activeTab: GikooTab = GikooTab.DISCOVER,
    val selectedZone: DeliveryZone = GikooRepository.deliveryZones.first(),
    val showLocationSheet: Boolean = false,
    val searchQuery: String = "",
    val selectedCategory: ShoeCategory = ShoeCategory.ALL,
    val catalog: List<ShoeItem> = GikooRepository.catalogShoes,
    val filteredCatalog: List<ShoeItem> = GikooRepository.catalogShoes,
    val selectedShoeId: String? = null,
    val showOfferPanel: Boolean = false,
    val bargainStatus: BargainStatus = BargainStatus.Idle,
    val liveSessions: List<LiveSession> = GikooRepository.initialLiveSessions,
    val activeLiveSessionId: String = GikooRepository.initialLiveSessions.first().id,
    val showLiveBidDrawer: Boolean = false,
    val cartItems: List<CartItem> = listOf(
        CartItem(
            shoe = GikooRepository.catalogShoes.first(),
            agreedPriceKes = GikooRepository.catalogShoes.first().vendorPriceKes,
            wasBargained = false
        )
    ),
    val selectedPaymentMethod: PaymentMethod = PaymentMethod.MPESA_EXPRESS,
    val mpesaPhone: String = "0712 345 678",
    val isProcessingCheckout: Boolean = false,
    val activeOrder: ActiveOrder? = null,
    val showAgentPreview: Boolean = false,
    val agentDraft: AgentInspectionDraft = AgentInspectionDraft(
        loggedLogs = GikooRepository.initialAgentLogs
    ),
    val toastMessage: String? = null
) {
    val selectedShoe: ShoeItem?
        get() = if (selectedShoeId == null) null else catalog.find { it.id == selectedShoeId }

    val activeLiveSession: LiveSession
        get() = liveSessions.find { it.id == activeLiveSessionId } ?: liveSessions.first()

    val vendorSubtotalKes: Int
        get() = cartItems.sumOf { it.agreedPriceKes }

    val qaFeeKes: Int
        get() = if (cartItems.isEmpty()) 0 else cartItems.size * GikooRepository.QA_FEE_PER_PAIR

    val cleaningFeeKes: Int
        get() = if (cartItems.isEmpty()) 0 else cartItems.size * GikooRepository.CLEANING_FEE_PER_PAIR

    val deliveryFeeKes: Int
        get() = if (cartItems.isEmpty()) 0 else selectedZone.riderFeeKes

    val totalPayableKes: Int
        get() = vendorSubtotalKes + qaFeeKes + cleaningFeeKes + deliveryFeeKes
}

class GikooViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GikooUiState())
    val uiState: StateFlow<GikooUiState> = _uiState.asStateFlow()

    private var toastJob: Job? = null
    private var bargainJob: Job? = null
    private var liveCounterBidJob: Job? = null
    private var bidEventCounter = 100
    private var inspectionCounter = 4201

    private val competingBidders = listOf(
        "@kev_westlands",
        "@shiko_kilimani",
        "@brian_kileleshwa",
        "@mercy_lavington",
        "@tony_upperhill"
    )

    private fun computeFilteredCatalog(
        catalog: List<ShoeItem>,
        searchQuery: String,
        selectedCategory: ShoeCategory
    ): List<ShoeItem> {
        val q = searchQuery.trim()
        if (q.isEmpty() && selectedCategory == ShoeCategory.ALL) return catalog
        return catalog.filter { shoe ->
            val matchesCategory = when (selectedCategory) {
                ShoeCategory.ALL -> true
                ShoeCategory.UNDER_2500 -> shoe.vendorPriceKes <= 2500
                else -> shoe.category == selectedCategory
            }
            if (!matchesCategory) return@filter false
            q.isEmpty() ||
                shoe.title.contains(q, ignoreCase = true) ||
                shoe.brand.contains(q, ignoreCase = true) ||
                shoe.vendorName.contains(q, ignoreCase = true) ||
                shoe.stallLocation.contains(q, ignoreCase = true)
        }
    }

    fun selectTab(tab: GikooTab) {
        if (_uiState.value.activeTab == tab) return
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun openLocationSheet(open: Boolean) {
        _uiState.update { it.copy(showLocationSheet = open) }
    }

    fun selectDeliveryZone(zone: DeliveryZone) {
        _uiState.update { it.copy(selectedZone = zone, showLocationSheet = false) }
        showToast("Delivery zone set to ${zone.name} (${formatKes(zone.riderFeeKes)})")
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            if (state.searchQuery == query) return@update state
            state.copy(
                searchQuery = query,
                filteredCatalog = computeFilteredCatalog(state.catalog, query, state.selectedCategory)
            )
        }
    }

    fun selectCategory(category: ShoeCategory) {
        _uiState.update { state ->
            if (state.selectedCategory == category) return@update state
            state.copy(
                selectedCategory = category,
                filteredCatalog = computeFilteredCatalog(state.catalog, state.searchQuery, category)
            )
        }
    }

    fun openShoeDetail(shoeId: String) {
        bargainJob?.cancel()
        _uiState.update {
            it.copy(
                selectedShoeId = shoeId,
                showOfferPanel = false,
                bargainStatus = BargainStatus.Idle
            )
        }
    }

    fun closeShoeDetail() {
        bargainJob?.cancel()
        _uiState.update {
            it.copy(
                selectedShoeId = null,
                showOfferPanel = false,
                bargainStatus = BargainStatus.Idle
            )
        }
    }

    fun toggleOfferPanel(show: Boolean) {
        _uiState.update {
            it.copy(
                showOfferPanel = show,
                bargainStatus = if (!show) BargainStatus.Idle else it.bargainStatus
            )
        }
    }

    fun submitOffer(shoe: ShoeItem, proposedKes: Int) {
        if (proposedKes <= 0) return
        bargainJob?.cancel()
        _uiState.update { it.copy(bargainStatus = BargainStatus.CheckingWithStall) }

        bargainJob = viewModelScope.launch {
            delay(280)
            val ratio = proposedKes.toDouble() / shoe.vendorPriceKes.toDouble()
            val result: BargainStatus = when {
                proposedKes >= shoe.vendorPriceKes || ratio >= 0.92 -> {
                    val agreed = proposedKes.coerceAtMost(shoe.vendorPriceKes)
                    BargainStatus.Accepted(
                        agreedKes = agreed,
                        vendorNote = "Sawa! ${shoe.vendorName} (${shoe.stallCode}) accepted your offer of ${formatKes(agreed)}."
                    )
                }
                ratio >= 0.80 -> {
                    val midpoint = ((shoe.vendorPriceKes + proposedKes) / 2.0 / 50.0).roundToInt() * 50
                    val counter = midpoint.coerceAtLeast((shoe.vendorPriceKes * 0.89).roundToInt() / 50 * 50)
                    BargainStatus.Countered(
                        counterKes = counter,
                        vendorNote = "${shoe.vendorName} says Grade ${shoe.conditionGrade} leather is clean — best counter is ${formatKes(counter)}."
                    )
                }
                else -> {
                    val floorPrice = ((shoe.vendorPriceKes * 0.88) / 50.0).roundToInt() * 50
                    BargainStatus.Declined(
                        floorHintKes = floorPrice,
                        vendorNote = "Too low for ${shoe.stallLocation} stock. Try ${formatKes(floorPrice)} or higher."
                    )
                }
            }
            _uiState.update { it.copy(bargainStatus = result) }
        }
    }

    fun addToBag(
        shoe: ShoeItem,
        agreedPriceKes: Int = shoe.vendorPriceKes,
        wasBargained: Boolean = false,
        wonFromLive: Boolean = false
    ) {
        val current = _uiState.value.cartItems
        val existingIndex = current.indexOfFirst { it.shoe.id == shoe.id }
        val updated = if (existingIndex >= 0) {
            current.toMutableList().apply {
                this[existingIndex] = CartItem(shoe, agreedPriceKes, wasBargained, wonFromLive)
            }
        } else {
            current + CartItem(shoe, agreedPriceKes, wasBargained, wonFromLive)
        }
        _uiState.update {
            it.copy(
                cartItems = updated,
                selectedShoeId = null,
                showOfferPanel = false,
                bargainStatus = BargainStatus.Idle,
                showLiveBidDrawer = false
            )
        }
        val tag = if (wasBargained) " at agreed ${formatKes(agreedPriceKes)}" else ""
        showToast("Added ${shoe.brand} ${shoe.title.substringBefore("—").trim()} to Bag$tag")
    }

    fun removeFromBag(shoeId: String) {
        _uiState.update { state ->
            state.copy(cartItems = state.cartItems.filterNot { it.shoe.id == shoeId })
        }
        showToast("Removed item from your bag")
    }

    // --- Live Selling Room ---

    fun selectLiveSession(sessionId: String) {
        if (_uiState.value.activeLiveSessionId == sessionId) return
        _uiState.update {
            it.copy(
                activeLiveSessionId = sessionId,
                showLiveBidDrawer = false
            )
        }
    }

    fun toggleLiveBidDrawer(show: Boolean) {
        _uiState.update { it.copy(showLiveBidDrawer = show) }
    }

    fun placeLiveBid(incrementKes: Int) {
        val session = _uiState.value.activeLiveSession
        val newBid = session.currentBidKes + incrementKes
        val userEvent = LiveChatEvent(
            id = "bid_${++bidEventCounter}",
            sender = "You (Nairobi)",
            message = "Placed bid ${formatKes(newBid)}",
            bidKes = newBid,
            isUser = true,
            timeAgo = "just now"
        )
        updateSession(session.id) { current ->
            current.copy(
                currentBidKes = newBid,
                viewerCount = current.viewerCount + 1,
                chatEvents = (current.chatEvents + userEvent).takeLast(12)
            )
        }
        showToast("You're the highest bidder at ${formatKes(newBid)}!")

        liveCounterBidJob?.cancel()
        if (newBid + 100 < session.buyNowKes) {
            liveCounterBidJob = viewModelScope.launch {
                delay(1500)
                val refreshed = _uiState.value.liveSessions.find { it.id == session.id } ?: return@launch
                if (refreshed.currentBidKes == newBid && refreshed.currentBidKes + 100 <= refreshed.buyNowKes) {
                    val rivalBid = refreshed.currentBidKes + 100
                    val rival = competingBidders[bidEventCounter % competingBidders.size]
                    val rivalEvent = LiveChatEvent(
                        id = "bid_${++bidEventCounter}",
                        sender = rival,
                        message = "Outbid! Placed ${formatKes(rivalBid)}",
                        bidKes = rivalBid,
                        isUser = false,
                        timeAgo = "now"
                    )
                    updateSession(session.id) { current ->
                        current.copy(
                            currentBidKes = rivalBid,
                            viewerCount = current.viewerCount + 2,
                            chatEvents = (current.chatEvents + rivalEvent).takeLast(12)
                        )
                    }
                }
            }
        }
    }

    fun sendLiveChatMessage(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return
        val session = _uiState.value.activeLiveSession
        val event = LiveChatEvent(
            id = "msg_${++bidEventCounter}",
            sender = "You",
            message = clean,
            isUser = true,
            timeAgo = "now"
        )
        updateSession(session.id) { current ->
            current.copy(chatEvents = (current.chatEvents + event).takeLast(12))
        }
    }

    fun buyNowFromLive() {
        val session = _uiState.value.activeLiveSession
        val shoe = _uiState.value.catalog.find { it.id == session.featuredShoeId } ?: return
        addToBag(shoe = shoe, agreedPriceKes = session.buyNowKes, wonFromLive = true)
        updateSession(session.id) { current ->
            current.copy(
                chatEvents = (current.chatEvents + LiveChatEvent(
                    id = "sys_${++bidEventCounter}",
                    sender = "Gikoo Live",
                    message = "Reserved in your Bag at ${formatKes(session.buyNowKes)} • Complete checkout to lock stall hold",
                    isSystem = true,
                    timeAgo = "now"
                )).takeLast(12)
            )
        }
        _uiState.update { it.copy(activeTab = GikooTab.BAG) }
    }

    private fun updateSession(sessionId: String, transform: (LiveSession) -> LiveSession) {
        _uiState.update { state ->
            state.copy(
                liveSessions = state.liveSessions.map { s ->
                    if (s.id == sessionId) transform(s) else s
                }
            )
        }
    }

    // --- Bag & Checkout ---

    fun selectPaymentMethod(method: PaymentMethod) {
        if (_uiState.value.selectedPaymentMethod == method) return
        _uiState.update { it.copy(selectedPaymentMethod = method) }
    }

    fun updateMpesaPhone(phone: String) {
        _uiState.update { it.copy(mpesaPhone = phone) }
    }

    fun placeOrder() {
        val state = _uiState.value
        if (state.cartItems.isEmpty() || state.isProcessingCheckout) return
        if (state.selectedPaymentMethod == PaymentMethod.MPESA_EXPRESS && state.mpesaPhone.count { it.isDigit() } < 9) {
            showToast("Enter a valid Safaricom M-Pesa number (e.g. 0712 345 678)")
            return
        }

        _uiState.update { it.copy(isProcessingCheckout = true) }
        viewModelScope.launch {
            delay(450)
            val snap = _uiState.value
            val orderCode = "GKO-${(10420..98999).random()}"
            val order = ActiveOrder(
                orderCode = orderCode,
                items = snap.cartItems,
                vendorSubtotalKes = snap.vendorSubtotalKes,
                qaFeeKes = snap.qaFeeKes,
                cleaningFeeKes = snap.cleaningFeeKes,
                deliveryFeeKes = snap.deliveryFeeKes,
                totalPayableKes = snap.totalPayableKes,
                paymentMethod = snap.selectedPaymentMethod,
                mpesaPhone = snap.mpesaPhone,
                deliveryZone = snap.selectedZone,
                stage = OrderStage.SOURCED_AT_STALL,
                riderName = "Josephat Kamau",
                riderPlate = "KMGF 412J"
            )
            _uiState.update {
                it.copy(
                    isProcessingCheckout = false,
                    activeOrder = order,
                    cartItems = emptyList()
                )
            }
            val msg = if (snap.selectedPaymentMethod == PaymentMethod.MPESA_EXPRESS) {
                "M-Pesa confirmed • Order $orderCode locked at stall"
            } else {
                "Order $orderCode placed • Pay rider on inspection"
            }
            showToast(msg)
        }
    }

    fun advanceOrderStage() {
        _uiState.update { state ->
            val order = state.activeOrder ?: return@update state
            val next = when (order.stage) {
                OrderStage.SOURCED_AT_STALL -> OrderStage.CLEANED_AND_PACKED
                OrderStage.CLEANED_AND_PACKED -> OrderStage.OUT_FOR_DELIVERY
                OrderStage.OUT_FOR_DELIVERY -> OrderStage.DELIVERED
                OrderStage.DELIVERED -> OrderStage.SOURCED_AT_STALL
            }
            state.copy(activeOrder = order.copy(stage = next))
        }
    }

    fun reportOrderFault() {
        _uiState.update { state ->
            val order = state.activeOrder ?: return@update state
            state.copy(activeOrder = order.copy(faultReported = true))
        }
        showToast("Fault claim opened — 100% M-Pesa refund initiated & rider return scheduled")
    }

    fun startNewShoppingSession() {
        _uiState.update { it.copy(activeOrder = null, activeTab = GikooTab.DISCOVER) }
    }

    // --- Tab 4: Guarantee & Field Agent Preview ---

    fun toggleAgentPreview(show: Boolean) {
        if (_uiState.value.showAgentPreview == show) return
        _uiState.update { it.copy(showAgentPreview = show) }
    }

    fun updateAgentDraft(transform: (AgentInspectionDraft) -> AgentInspectionDraft) {
        _uiState.update { it.copy(agentDraft = transform(it.agentDraft)) }
    }

    fun submitAgentInspectionLog() {
        val draft = _uiState.value.agentDraft
        val allChecked = draft.soleChecked && draft.stitchingChecked &&
            draft.insoleChecked && draft.lacesChecked && draft.materialChecked
        if (!allChecked) {
            showToast("All 5 stall QA checks must pass before issuing a Gikoo seal")
            return
        }
        val price = draft.vendorPriceInput.filter { it.isDigit() }.toIntOrNull() ?: 3200
        val newRecord = LoggedStallRecord(
            inspectionId = "GKO-QA-${inspectionCounter++}",
            itemTitle = draft.itemTitle.ifBlank { "Verified Footwear Pair" },
            stall = draft.stallInput.ifBlank { "Kamukunji Line 4" },
            vendorPriceKes = price,
            timestamp = "Just now • EAT"
        )
        _uiState.update { state ->
            state.copy(
                agentDraft = state.agentDraft.copy(
                    loggedLogs = listOf(newRecord) + state.agentDraft.loggedLogs
                )
            )
        }
        showToast("QA Seal ${newRecord.inspectionId} issued • Ready for cleaning hub")
    }

    fun showToast(message: String) {
        toastJob?.cancel()
        _uiState.update { it.copy(toastMessage = message) }
        toastJob = viewModelScope.launch {
            delay(2200)
            _uiState.update { it.copy(toastMessage = null) }
        }
    }
}
