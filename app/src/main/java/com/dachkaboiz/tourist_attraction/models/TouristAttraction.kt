package com.dachkaboiz.tourist_attraction.models

data class TouristAttraction(
    val name: String,
    val country: String,
    val city: String,
    val description: String,
    val bestTimeToVisit: String,
    val travelTip: String,
    val imageResId: Int
)
