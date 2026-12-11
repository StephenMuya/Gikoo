package com.gikoo.app.data

import com.gikoo.app.R
import com.gikoo.app.model.DeliveryZone
import com.gikoo.app.model.InspectionPoint
import com.gikoo.app.model.LiveChatEvent
import com.gikoo.app.model.LiveSession
import com.gikoo.app.model.LoggedStallRecord
import com.gikoo.app.model.ShoeCategory
import com.gikoo.app.model.ShoeItem

object GikooRepository {

    const val QA_FEE_PER_PAIR = 150
    const val CLEANING_FEE_PER_PAIR = 200

    val deliveryZones = listOf(
        DeliveryZone("Kilimani, Nairobi", 250, "45–60 min"),
        DeliveryZone("Westlands, Nairobi", 250, "45–65 min"),
        DeliveryZone("CBD / Upper Hill", 200, "30–45 min"),
        DeliveryZone("Kileleshwa, Nairobi", 250, "50–65 min"),
        DeliveryZone("Lavington, Nairobi", 300, "55–75 min"),
        DeliveryZone("South B / South C", 250, "45–60 min")
    )

    private fun standardChecklist(
        soleNote: String,
        stitchNote: String,
        insoleNote: String,
        laceNote: String,
        materialNote: String
    ) = listOf(
        InspectionPoint("Sole Integrity", soleNote, true),
        InspectionPoint("Stitching & Bonding", stitchNote, true),
        InspectionPoint("Insole Sanitization", insoleNote, true),
        InspectionPoint("Lace & Eyelet Check", laceNote, true),
        InspectionPoint("Authenticity & Material", materialNote, true)
    )

    val catalogShoes: List<ShoeItem> = listOf(
        ShoeItem(
            id = "shoe_af1_pine",
            title = "Air Force 1 '07 Low — Sail / Pine",
            brand = "Nike",
            category = ShoeCategory.SNEAKERS,
            euSize = 42,
            ukSize = "UK 8",
            conditionGrade = "Grade A+",
            conditionScore = "9.5/10",
            vendorName = "Mama Njeri",
            stallLocation = "Kamukunji Line 4",
            stallCode = "KM-04",
            vendorPriceKes = 3400,
            estimatedRetailKes = 15500,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1600269452121-4f2416e55c28?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_sneaker_hero,
            inspectionId = "GKO-QA-4108",
            inspectorName = "Samuel Mwangi",
            inspectedAt = "Today, 09:42 EAT",
            checklist = standardChecklist(
                "Zero heel drag, crisp pivot circles intact",
                "Original cupsole double-stitch tight throughout",
                "Steam-cleaned & UV ozone sanitized at hub",
                "Fresh woven flat laces, all 16 metal eyelets clean",
                "Full-grain tumbled leather, verified size tag & midsole air unit"
            ),
            description = "Hand-picked from Mama Njeri's fresh UK bale on Kamukunji Line 4. Minimal toe-box creasing, crisp sail midsole, and deep pine accents restored with pH-neutral foam."
        ),
        ShoeItem(
            id = "shoe_dm_chelsea",
            title = "2976 Smooth Leather Chelsea Boot",
            brand = "Dr. Martens",
            category = ShoeCategory.BOOTS,
            euSize = 43,
            ukSize = "UK 9",
            conditionGrade = "Grade A+",
            conditionScore = "9.4/10",
            vendorName = "Otieno Leather Works",
            stallLocation = "Quarry Road Stall #14",
            stallCode = "QR-14",
            vendorPriceKes = 4200,
            estimatedRetailKes = 22000,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1638247025967-b4e38f787b76?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1608256246200-53e635b5b65f?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_boot_hero,
            inspectionId = "GKO-QA-4119",
            inspectorName = "Mercy Wambui",
            inspectedAt = "Today, 10:15 EAT",
            checklist = standardChecklist(
                "AirWair grooved lug tread at 95% depth",
                "Signature heat-sealed Goodyear welt intact",
                "Conditioned leather footbed, UV deodorized",
                "Elasticated side gussets taut with original heel loops",
                "Genuine smooth full-grain cowhide, conditioned with beeswax"
            ),
            description = "Structured espresso-black Chelsea boots sourced directly from Quarry Road Stall #14. Elasticated gussets snap back cleanly and leather has been nourished ready for Nairobi rains."
        ),
        ShoeItem(
            id = "shoe_bass_loafer",
            title = "Weejuns Heritage Penny Loafer",
            brand = "G.H. Bass",
            category = ShoeCategory.FORMAL,
            euSize = 41,
            ukSize = "UK 7.5",
            conditionGrade = "Grade A",
            conditionScore = "9.2/10",
            vendorName = "Amina Classics",
            stallLocation = "Bridge Section B2",
            stallCode = "BR-B2",
            vendorPriceKes = 2950,
            estimatedRetailKes = 18000,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1614252369475-531eba835eb1?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1533867617858-e7b97e060509?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_loafer_hero,
            inspectionId = "GKO-QA-4124",
            inspectorName = "Samuel Mwangi",
            inspectedAt = "Today, 08:55 EAT",
            checklist = standardChecklist(
                "Stacked leather outsole with fresh rubber heel tap",
                "Hand-sewn beefroll moccasin apron fully secure",
                "Leather lining wiped with antibacterial balm",
                "Penny saddle slot crisp with no collar tearing",
                "Burnished mahogany calfskin with authentic stamped outsole"
            ),
            description = "Timeless mahogany penny loafers curated by Amina Classics at Bridge Section B2. Polished by hand and inspected for sole symmetry — effortless from Westlands offices to weekend dinners."
        ),
        ShoeItem(
            id = "shoe_nb_550",
            title = "550 Vintage Court — White / Fog",
            brand = "New Balance",
            category = ShoeCategory.SNEAKERS,
            euSize = 44,
            ukSize = "UK 9.5",
            conditionGrade = "Grade A+",
            conditionScore = "9.6/10",
            vendorName = "Brian O.",
            stallLocation = "Kamukunji Line 2",
            stallCode = "KM-02",
            vendorPriceKes = 3650,
            estimatedRetailKes = 16500,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1551107696-a4b0c5a0d9a2?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1549298916-b41d501d3772?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_sneaker_hero,
            inspectionId = "GKO-QA-4131",
            inspectorName = "Kevin Ochieng",
            inspectedAt = "Today, 11:04 EAT",
            checklist = standardChecklist(
                "Non-marking rubber herringbone tread nearly unworn",
                "Perforated quarter panels & N-logo stitching clean",
                "Ortholite insole steam-refreshed & sanitized",
                "Original cotton laces whitened, collar mesh spotless",
                "Verified NB 550 suede mudguard & tongue woven tag"
            ),
            description = "Clean low-profile 80s basketball silhouette from Brian O.'s top-grade Kamukunji rack. Soft suede toe overlay brushed and waterproofed before packing."
        ),
        ShoeItem(
            id = "shoe_samba_gum",
            title = "Samba OG Classic — Cloud / Gum",
            brand = "Adidas",
            category = ShoeCategory.SNEAKERS,
            euSize = 40,
            ukSize = "UK 6.5",
            conditionGrade = "Grade A",
            conditionScore = "9.1/10",
            vendorName = "Wanjiku Kicks",
            stallLocation = "Gikomba Shade 7",
            stallCode = "GK-07",
            vendorPriceKes = 2400,
            estimatedRetailKes = 13500,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1587563871167-1ee9c731aefb?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1600185365926-3a2ce3cdb9eb?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_sneaker_hero,
            inspectionId = "GKO-QA-4142",
            inspectorName = "Mercy Wambui",
            inspectedAt = "Today, 09:18 EAT",
            checklist = standardChecklist(
                "Natural dark gum outsole flexible with full grip",
                "Serrated 3-stripes & suede T-toe securely stitched",
                "Sanitized textile footbed with zero odor",
                "Fresh crisp white laces & clean brass-free eyelets",
                "Authentic gold-foil Samba stamp & supple leather upper"
            ),
            description = "Everyday Nairobi staple under KES 2,500. Sourced from Wanjiku Kicks at Shade 7, thoroughly scrubbed along the gum sidewall and suede T-toe."
        ),
        ShoeItem(
            id = "shoe_timb_boot",
            title = "6-Inch Heritage Nubuck Boot",
            brand = "Timberland",
            category = ShoeCategory.BOOTS,
            euSize = 44,
            ukSize = "UK 10",
            conditionGrade = "Grade A",
            conditionScore = "9.0/10",
            vendorName = "Kamau Boots",
            stallLocation = "Quarry Road Stall #08",
            stallCode = "QR-08",
            vendorPriceKes = 4450,
            estimatedRetailKes = 24500,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1520639888713-7851133b1ed0?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1605812860427-4024433a70fd?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_boot_hero,
            inspectionId = "GKO-QA-4155",
            inspectorName = "Kevin Ochieng",
            inspectedAt = "Today, 08:20 EAT",
            checklist = standardChecklist(
                "Deep rubber lug outsole intact, zero delamination",
                "Quadruple-stitched waterproof quarter seams solid",
                "Anti-fatigue footbed steam-cleaned & dried",
                "Rustproof hexagonal brass eyelets & Taslan laces",
                "Genuine waterproof wheat nubuck, brushed nap restored"
            ),
            description = "Heavy-duty icon verified at Quarry Road Stall #08. Padded leather collar is supple with zero flaking and full tread depth for rugged wear."
        ),
        ShoeItem(
            id = "shoe_asics_runner",
            title = "Gel-Kayano 14 — Metallic Silver",
            brand = "ASICS",
            category = ShoeCategory.SNEAKERS,
            euSize = 42,
            ukSize = "UK 8",
            conditionGrade = "Grade A",
            conditionScore = "9.3/10",
            vendorName = "Faith Runners",
            stallLocation = "Riverbank Line 3",
            stallCode = "RB-03",
            vendorPriceKes = 2350,
            estimatedRetailKes = 19000,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1539185441755-769473a23570?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_sneaker_hero,
            inspectionId = "GKO-QA-4160",
            inspectorName = "Samuel Mwangi",
            inspectedAt = "Today, 10:49 EAT",
            checklist = standardChecklist(
                "Visible rearfoot GEL pods resilient, AHAR outsole firm",
                "Layered synthetic overlays & open mesh tear-free",
                "Removable cushioned sockliner deep-washed",
                "Original oval running laces intact",
                "Authentic TRUSSTIC midfoot shank & reflective hits"
            ),
            description = "Featherlight Y2K technical runner sourced from Faith Runners along Riverbank Line 3. Breathable mesh deep-cleaned and verified for zero heel-liner wear."
        ),
        ShoeItem(
            id = "shoe_clarks_chukka",
            title = "Desert Suede Chukka — Warm Sand",
            brand = "Clarks Originals",
            category = ShoeCategory.FORMAL,
            euSize = 43,
            ukSize = "UK 9",
            conditionGrade = "Grade A",
            conditionScore = "9.0/10",
            vendorName = "Mzee Kiprono",
            stallLocation = "Bridge Section A5",
            stallCode = "BR-A5",
            vendorPriceKes = 2200,
            estimatedRetailKes = 17500,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1560343090-f0409e92791a?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1614252235316-8c857d38b5f4?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_loafer_hero,
            inspectionId = "GKO-QA-4173",
            inspectorName = "Mercy Wambui",
            inspectedAt = "Today, 07:50 EAT",
            checklist = standardChecklist(
                "Natural plantation crepe sole resilient and level",
                "Stitch-down welt construction secure end to end",
                "Unlined suede interior brushed & UV sanitized",
                "2-eyelet blind lacing with fresh waxed cord laces",
                "Genuine English-style sand suede with leather heel pad"
            ),
            description = "Relaxed smart-casual chukka from Mzee Kiprono's veteran Bridge Section stall. Suede brushed back to velvety texture with clean natural crepe sole."
        ),
        ShoeItem(
            id = "shoe_zara_heel",
            title = "Structured Leather Block Heel",
            brand = "Zara Studio",
            category = ShoeCategory.FORMAL,
            euSize = 38,
            ukSize = "UK 5",
            conditionGrade = "Grade A+",
            conditionScore = "9.5/10",
            vendorName = "Grace W.",
            stallLocation = "Muthurwa Edge #11",
            stallCode = "MT-11",
            vendorPriceKes = 1850,
            estimatedRetailKes = 8900,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1515347619252-60a4bf4fff4f?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_loafer_hero,
            inspectionId = "GKO-QA-4188",
            inspectorName = "Mercy Wambui",
            inspectedAt = "Today, 11:22 EAT",
            checklist = standardChecklist(
                "Architectural 55mm block heel tip unworn & balanced",
                "Vamp seams & cushioned ankle strap reinforced",
                "Memory-foam insole sanitized & polished",
                "Brushed brass buckle clasp operates smoothly",
                "Supple espresso leather upper free of scuffs"
            ),
            description = "Refined square-toe block heel curated by Grace W. at Muthurwa Edge #11. Balanced all-day height inspected for heel stability and spotless lining."
        ),
        ShoeItem(
            id = "shoe_dunk_crimson",
            title = "Dunk Low Retro — Charcoal / Crimson",
            brand = "Nike",
            category = ShoeCategory.SNEAKERS,
            euSize = 43,
            ukSize = "UK 9",
            conditionGrade = "Grade A+",
            conditionScore = "9.7/10",
            vendorName = "Brian O.",
            stallLocation = "Kamukunji Line 2",
            stallCode = "KM-02",
            vendorPriceKes = 3900,
            estimatedRetailKes = 16000,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1597045566677-8cf032ed6634?auto=format&fit=crop&w=900&q=85",
                "https://images.unsplash.com/photo-1552346154-21d32810aba3?auto=format&fit=crop&w=900&q=85"
            ),
            fallbackDrawable = R.drawable.img_live_stage,
            inspectionId = "GKO-QA-4195",
            inspectorName = "Kevin Ochieng",
            inspectedAt = "Today, 11:40 EAT",
            checklist = standardChecklist(
                "Full star pattern on toe outsole — near deadstock",
                "Crisp swoosh overlay & heel Nike embroidery intact",
                "UV sanitized footbed with original size sticker",
                "Extra set of crimson flat laces included in box",
                "Verified leather cut, midsole grain & tongue tag"
            ),
            description = "Standout live-drop highlight from Brian O.'s fresh Kamukunji bale opening. Graded 9.7/10 on the spot with zero heel drag and crisp crimson overlays."
        )
    )

    val initialLiveSessions: List<LiveSession> = listOf(
        LiveSession(
            id = "live_kamukunji",
            title = "Kamukunji Sneaker Bale Opening",
            marketSection = "Kamukunji Line 2",
            vendorName = "Brian O.",
            stallCode = "KM-02",
            viewerCount = 248,
            featuredShoeId = "shoe_dunk_crimson",
            currentBidKes = 3900,
            buyNowKes = 4350,
            minIncrementKes = 100,
            remainingLeft = 1,
            stageImageUrl = "https://images.unsplash.com/photo-1552346154-21d32810aba3?auto=format&fit=crop&w=900&q=85",
            stageFallbackDrawable = R.drawable.img_live_stage,
            chatEvents = listOf(
                LiveChatEvent("c1", "Gikoo QA Agent", "Stall QA passed #GKO-QA-4195 — Grade A+ 9.7/10 verified live", isSystem = true, timeAgo = "2m"),
                LiveChatEvent("c2", "@shiko_kilimani", "Show the heel stitching closer Brian!", timeAgo = "1m"),
                LiveChatEvent("c3", "@kev_westlands", "Placed bid KES 3,800", bidKes = 3800, timeAgo = "42s"),
                LiveChatEvent("c4", "@dennis_kile", "Placed bid KES 3,900", bidKes = 3900, timeAgo = "14s")
            )
        ),
        LiveSession(
            id = "live_quarry",
            title = "Quarry Rd Leather & Chelsea Drop",
            marketSection = "Quarry Road Stall #14",
            vendorName = "Otieno Leather Works",
            stallCode = "QR-14",
            viewerCount = 164,
            featuredShoeId = "shoe_dm_chelsea",
            currentBidKes = 4200,
            buyNowKes = 4600,
            minIncrementKes = 100,
            remainingLeft = 1,
            stageImageUrl = "https://images.unsplash.com/photo-1638247025967-b4e38f787b76?auto=format&fit=crop&w=900&q=85",
            stageFallbackDrawable = R.drawable.img_boot_hero,
            chatEvents = listOf(
                LiveChatEvent("q1", "Gikoo QA Agent", "Goodyear welt & AirWair sole verified on camera (#GKO-QA-4119)", isSystem = true, timeAgo = "3m"),
                LiveChatEvent("q2", "@faith_lavington", "Do these fit true to EU 43?", timeAgo = "1m"),
                LiveChatEvent("q3", "@collins_cbd", "Placed bid KES 4,200", bidKes = 4200, timeAgo = "20s")
            )
        ),
        LiveSession(
            id = "live_bridge",
            title = "Bridge Section Formal & Loafers",
            marketSection = "Bridge Section B2",
            vendorName = "Amina Classics",
            stallCode = "BR-B2",
            viewerCount = 119,
            featuredShoeId = "shoe_bass_loafer",
            currentBidKes = 2950,
            buyNowKes = 3300,
            minIncrementKes = 100,
            remainingLeft = 1,
            stageImageUrl = "https://images.unsplash.com/photo-1614252369475-531eba835eb1?auto=format&fit=crop&w=900&q=85",
            stageFallbackDrawable = R.drawable.img_loafer_hero,
            chatEvents = listOf(
                LiveChatEvent("b1", "Gikoo QA Agent", "Mahogany calfskin & outsole verified (#GKO-QA-4124)", isSystem = true, timeAgo = "4m"),
                LiveChatEvent("b2", "@joy_southb", "Love the sheen on those Weejuns!", timeAgo = "55s"),
                LiveChatEvent("b3", "@mark_upperhill", "Placed bid KES 2,950", bidKes = 2950, timeAgo = "18s")
            )
        )
    )

    val initialAgentLogs = listOf(
        LoggedStallRecord("GKO-QA-4195", "Dunk Low Retro — Charcoal / Crimson", "Kamukunji Line 2", 3900, "11:40 EAT"),
        LoggedStallRecord("GKO-QA-4188", "Structured Leather Block Heel", "Muthurwa Edge #11", 1850, "11:22 EAT"),
        LoggedStallRecord("GKO-QA-4131", "550 Vintage Court — White / Fog", "Kamukunji Line 2", 3650, "11:04 EAT")
    )
}
