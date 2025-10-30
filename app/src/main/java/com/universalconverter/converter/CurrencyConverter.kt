package com.universalconverter.converter

import com.universalconverter.model.ConversionResult
import com.universalconverter.model.ConversionType
import com.universalconverter.model.CurrencyRate
import com.universalconverter.model.UnitDefinition
import com.universalconverter.model.UnitDefinitions
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CurrencyConverter @Inject constructor() {
    
    private var currencyRates: Map<String, Double> = emptyMap()
    
    // Fallback rates in case API fails
    private val fallbackRates = mapOf(
        "EUR" to 0.85,
        "GBP" to 0.78,
        "JPY" to 148.0,
        "CNY" to 7.14,
        "UAH" to 36.5,
        "RUB" to 95.0,
        "BTC" to 0.000023,
        "ETH" to 0.00037
    )
    
    fun setCurrencyRates(rates: Map<String, Double>) {
        currencyRates = rates
        println("DEBUG: CurrencyConverter - Set ${rates.size} currency rates")
        println("DEBUG: CurrencyConverter - EUR rate: ${rates["eur"]}")
    }
    
    fun convert(value: Double, fromCurrency: String, toCurrency: String): ConversionResult? {
        val fromCode = normalizeCurrencyCode(fromCurrency)
        val toCode = normalizeCurrencyCode(toCurrency)
        
        println("DEBUG: CurrencyConverter - Converting $value $fromCode to $toCode")
        println("DEBUG: Available rates: ${currencyRates.keys}")
        
        if (fromCode == toCode) {
            return ConversionResult(
                inputValue = value,
                inputUnit = fromCode,
                outputValue = value,
                outputUnit = toCode,
                conversionType = ConversionType.CURRENCY
            )
        }
        
        // Check if both currencies are supported
        val fromRate = currencyRates[fromCode.lowercase()] ?: fallbackRates[fromCode]
        val toRate = currencyRates[toCode.lowercase()] ?: fallbackRates[toCode]
        
        println("DEBUG: From rate for $fromCode: $fromRate")
        println("DEBUG: To rate for $toCode: $toRate")
        
        // If both currencies are not in API rates or fallback, return error
        if (fromRate == null && toRate == null) {
            println("DEBUG: Both currencies not found in API rates or fallback")
            return null
        }
        
        // If converting from USD
        if (fromCode == "USD") {
            val rate = toRate ?: return null
            val resultValue = value * rate
            return ConversionResult(
                inputValue = value,
                inputUnit = fromCode,
                outputValue = resultValue,
                outputUnit = toCode,
                conversionType = ConversionType.CURRENCY
            )
        }
        
        // If converting to USD
        if (toCode == "USD") {
            val rate = fromRate ?: return null
            val resultValue = value / rate
            return ConversionResult(
                inputValue = value,
                inputUnit = fromCode,
                outputValue = resultValue,
                outputUnit = toCode,
                conversionType = ConversionType.CURRENCY
            )
        }
        
        // Convert from non-USD to non-USD via USD
        val fromRateValue = fromRate ?: return null
        val toRateValue = toRate ?: return null
        
        // Convert to USD first, then to target currency
        val usdValue = value / fromRateValue
        val resultValue = usdValue * toRateValue
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromCode,
            outputValue = resultValue,
            outputUnit = toCode,
            conversionType = ConversionType.CURRENCY
        )
    }
    
    private fun normalizeCurrencyCode(currency: String): String {
        val upperCurrency = currency.uppercase()
        
        // Check if it's already a valid code
        if (currencyRates.containsKey(upperCurrency)) {
            return upperCurrency
        }
        
        // Try to find by symbol or name
        val unitDef = UnitDefinitions.findUnitByAlias(currency)
        if (unitDef != null && unitDef.category == ConversionType.CURRENCY) {
            return unitDef.symbol.uppercase()
        }
        
        // Common currency mappings
        val currencyMappings = mapOf(
            "доллар" to "USD", "доллары" to "USD", "долларов" to "USD",
            "евро" to "EUR",
            "гривна" to "UAH", "гривны" to "UAH", "гривен" to "UAH",
            "рубль" to "RUB", "рубли" to "RUB", "рублей" to "RUB",
            "фунт" to "GBP", "фунты" to "GBP", "фунтов" to "GBP",
            "йена" to "JPY", "йены" to "JPY", "йен" to "JPY",
            "юань" to "CNY", "юани" to "CNY", "юаней" to "CNY",
            "биткоин" to "BTC", "биткойн" to "BTC",
            "эфириум" to "ETH", "эфир" to "ETH"
        )
        
        return currencyMappings[currency.lowercase()] ?: upperCurrency
    }
    
    fun getSupportedCurrencies(): List<UnitDefinition> = UnitDefinitions.CURRENCY_UNITS
    
    fun isCurrencySupported(currency: String): Boolean {
        val normalizedCode = normalizeCurrencyCode(currency)
        return currencyRates.containsKey(normalizedCode) || 
               UnitDefinitions.CURRENCY_UNITS.any { it.symbol.uppercase() == normalizedCode }
    }
}
