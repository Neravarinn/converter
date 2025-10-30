package com.universalconverter.model

import com.google.gson.annotations.SerializedName

data class CurrencyResponse(
    @SerializedName("date")
    val date: String,
    @SerializedName("usd")
    val usd: Map<String, Double>
)

data class CurrencyRate(
    val code: String,
    val name: String,
    val rate: Double,
    val symbol: String = ""
)
