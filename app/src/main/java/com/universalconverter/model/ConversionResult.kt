package com.universalconverter.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ConversionResult(
    val inputValue: Double,
    val inputUnit: String,
    val outputValue: Double,
    val outputUnit: String,
    val conversionType: ConversionType,
    val timestamp: Long = System.currentTimeMillis()
) : Parcelable

enum class ConversionType {
    CURRENCY,
    LENGTH,
    MASS,
    VOLUME,
    TEMPERATURE,
    AREA,
    TIME,
    SPEED,
    PRESSURE,
    ENERGY,
    POWER,
    UNKNOWN
}
