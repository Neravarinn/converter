package com.universalconverter.repository

import com.universalconverter.converter.CurrencyConverter
import com.universalconverter.converter.UnitConverter
import com.universalconverter.di.*
import com.universalconverter.model.ConversionResult
import com.universalconverter.model.ConversionType
import com.universalconverter.network.CurrencyApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConversionRepository @Inject constructor(
    private val currencyApiService: CurrencyApiService,
    private val currencyConverter: CurrencyConverter,
    @LengthConverter private val lengthConverter: UnitConverter,
    @MassConverter private val massConverter: UnitConverter,
    @VolumeConverter private val volumeConverter: UnitConverter,
    @TemperatureConverter private val temperatureConverter: UnitConverter,
    @AreaConverter private val areaConverter: UnitConverter,
    @TimeConverter private val timeConverter: UnitConverter,
    @SpeedConverter private val speedConverter: UnitConverter,
    @PressureConverter private val pressureConverter: UnitConverter,
    @EnergyConverter private val energyConverter: UnitConverter,
    @PowerConverter private val powerConverter: UnitConverter
) {
    
    suspend fun loadCurrencyRates(): Result<Map<String, Double>> = withContext(Dispatchers.IO) {
        try {
            println("DEBUG: ConversionRepository - Loading currency rates...")
            val response = currencyApiService.getUsdRates()
            println("DEBUG: ConversionRepository - API response code: ${response.code()}")
            
            if (response.isSuccessful) {
                val currencyResponse = response.body()
                if (currencyResponse != null) {
                    println("DEBUG: ConversionRepository - Loaded ${currencyResponse.usd.size} currency rates")
                    println("DEBUG: ConversionRepository - EUR rate: ${currencyResponse.usd["eur"]}")
                    println("DEBUG: ConversionRepository - GBP rate: ${currencyResponse.usd["gbp"]}")
                    currencyConverter.setCurrencyRates(currencyResponse.usd)
                    Result.success(currencyResponse.usd)
                } else {
                    println("DEBUG: ConversionRepository - Empty response body")
                    Result.failure(Exception("Empty response body"))
                }
            } else {
                println("DEBUG: ConversionRepository - HTTP error: ${response.code()}: ${response.message()}")
                Result.failure(Exception("HTTP ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            println("DEBUG: ConversionRepository - Exception: ${e.message}")
            Result.failure(e)
        }
    }
    
    fun convert(value: Double, fromUnit: String, toUnit: String, type: ConversionType): ConversionResult? {
        println("DEBUG: ConversionRepository - Converting $value $fromUnit to $toUnit (type: $type)")
        
        val result = when (type) {
            ConversionType.CURRENCY -> currencyConverter.convert(value, fromUnit, toUnit)
            ConversionType.LENGTH -> lengthConverter.convert(value, fromUnit, toUnit)
            ConversionType.MASS -> massConverter.convert(value, fromUnit, toUnit)
            ConversionType.VOLUME -> volumeConverter.convert(value, fromUnit, toUnit)
            ConversionType.TEMPERATURE -> temperatureConverter.convert(value, fromUnit, toUnit)
            ConversionType.AREA -> areaConverter.convert(value, fromUnit, toUnit)
            ConversionType.TIME -> timeConverter.convert(value, fromUnit, toUnit)
            ConversionType.SPEED -> speedConverter.convert(value, fromUnit, toUnit)
            ConversionType.PRESSURE -> pressureConverter.convert(value, fromUnit, toUnit)
            ConversionType.ENERGY -> energyConverter.convert(value, fromUnit, toUnit)
            ConversionType.POWER -> powerConverter.convert(value, fromUnit, toUnit)
            ConversionType.UNKNOWN -> null
        }
        
        println("DEBUG: ConversionRepository - Result: $result")
        return result
    }
    
    fun getSupportedUnits(type: ConversionType): List<String> {
        return when (type) {
            ConversionType.CURRENCY -> currencyConverter.getSupportedCurrencies().map { it.symbol }
            ConversionType.LENGTH -> lengthConverter.getSupportedUnits().map { it.symbol }
            ConversionType.MASS -> massConverter.getSupportedUnits().map { it.symbol }
            ConversionType.VOLUME -> volumeConverter.getSupportedUnits().map { it.symbol }
            ConversionType.TEMPERATURE -> temperatureConverter.getSupportedUnits().map { it.symbol }
            ConversionType.AREA -> areaConverter.getSupportedUnits().map { it.symbol }
            ConversionType.TIME -> timeConverter.getSupportedUnits().map { it.symbol }
            ConversionType.SPEED -> speedConverter.getSupportedUnits().map { it.symbol }
            ConversionType.PRESSURE -> pressureConverter.getSupportedUnits().map { it.symbol }
            ConversionType.ENERGY -> energyConverter.getSupportedUnits().map { it.symbol }
            ConversionType.POWER -> powerConverter.getSupportedUnits().map { it.symbol }
            ConversionType.UNKNOWN -> emptyList()
        }
    }
}
