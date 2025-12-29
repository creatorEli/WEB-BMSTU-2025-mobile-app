package com.example.timesandarmies

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName

/*
* {
    "Armies": [
        {
            "ArmyID": 1,
            "NameArmy": "Пехота",
            "DescriptionArmy": "",
            "StatusArmy": "действует",
            "ImageArmyUrl": "http://127.0.0.1:9000/armies/infantry.jpg",
            "ClassArmy": "step",
            "MinPlainSpeed": 20,
            "MaxPlainSpeed": 30,
            "MinMountSpeed": 10,
            "MaxMountSpeed": 15,
            "MinForestSpeed": 8,
            "MaxForestSpeed": 12,
            "MinRiverSpeed": 5,
            "MaxRiverSpeed": 15,
            "MinDesertSpeed": 15,
            "MaxDesertSpeed": 25
        }, ...
     }
* */

data class Army(
    @SerializedName("ArmyID")
    val ArmyID: Int,
    @SerializedName("NameArmy")
    val NameArmy: String,
    @SerializedName("DescriptionArmy")
    val DescriptionArmy: String,
    @SerializedName("StatusArmy")
    val StatusArmy: String,
    @SerializedName("ImageArmyUrl")
    val ImageArmyUrl: String,
    @SerializedName("ClassArmy")
    val ClassArmy: String,


    @SerializedName("MinPlainSpeed")
    val MinPlainSpeed: Int,
    @SerializedName("MaxPlainSpeed")
    val MaxPlainSpeed: Int,
    @SerializedName("MinMountSpeed")
    val MinMountSpeed: Int,
    @SerializedName("MaxMountSpeed")
    val MaxMountSpeed: Int,
    @SerializedName("MinForestSpeed")
    val MinForestSpeed: Int,
    @SerializedName("MaxForestSpeed")
    val MaxForestSpeed: Int,
    @SerializedName("MinRiverSpeed")
    val MinRiverSpeed: Int,
    @SerializedName("MaxRiverSpeed")
    val MaxRiverSpeed: Int,
    @SerializedName("MinDesertSpeed")
    val MinDesertSpeed: Int,
    @SerializedName("MaxDesertSpeed")
    val MaxDesertSpeed: Int
)
