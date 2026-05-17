package com.dachkaboiz.tourist_attraction.models

data class User(
    val name: String,
    val surname: String,
    val username: String,
    val password: String,
    val country : String,
    val travelInterest: String
)
