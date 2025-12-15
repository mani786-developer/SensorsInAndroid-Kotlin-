package com.example.hardwareandsensors

data class PhotoItem(
    val filePath: String,      // path of saved image
    val latitude: Double,      // GPS latitude
    val longitude: Double,     // GPS longitude
    val timestamp: Long        // when photo was taken
)
