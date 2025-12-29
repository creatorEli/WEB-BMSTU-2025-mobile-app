package com.example.timesandarmies

import com.google.gson.annotations.SerializedName

data class ArmyResponse(
    @SerializedName("Armies")
    val armies: List<Army>
)
