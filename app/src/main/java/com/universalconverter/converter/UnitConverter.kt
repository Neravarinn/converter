package com.universalconverter.converter

import com.universalconverter.model.ConversionResult
import com.universalconverter.model.ConversionType
import com.universalconverter.model.UnitDefinition
import com.universalconverter.model.UnitDefinitions

interface UnitConverter {
    fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult?
    fun getSupportedUnits(): List<UnitDefinition>
}

class LengthConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.LENGTH || 
            toDef.category != ConversionType.LENGTH) {
            return null
        }
        
        // Convert to base unit (meter) then to target unit
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.LENGTH
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.LENGTH_UNITS
}

class MassConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.MASS || 
            toDef.category != ConversionType.MASS) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.MASS
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.MASS_UNITS
}

class VolumeConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.VOLUME || 
            toDef.category != ConversionType.VOLUME) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.VOLUME
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.VOLUME_UNITS
}

class TemperatureConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.TEMPERATURE || 
            toDef.category != ConversionType.TEMPERATURE) {
            return null
        }
        
        // Convert to Celsius first
        val celsius = when (fromDef.symbol) {
            "°C" -> value
            "°F" -> (value - 32) * 5 / 9
            "K" -> value - 273.15
            else -> return null
        }
        
        // Convert from Celsius to target unit
        val resultValue = when (toDef.symbol) {
            "°C" -> celsius
            "°F" -> celsius * 9 / 5 + 32
            "K" -> celsius + 273.15
            else -> return null
        }
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.TEMPERATURE
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.TEMPERATURE_UNITS
}

class AreaConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.AREA || 
            toDef.category != ConversionType.AREA) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.AREA
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.AREA_UNITS
}

class TimeConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.TIME || 
            toDef.category != ConversionType.TIME) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.TIME
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.TIME_UNITS
}

class SpeedConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.SPEED || 
            toDef.category != ConversionType.SPEED) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.SPEED
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.SPEED_UNITS
}

class PressureConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.PRESSURE || 
            toDef.category != ConversionType.PRESSURE) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.PRESSURE
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.PRESSURE_UNITS
}

class EnergyConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.ENERGY || 
            toDef.category != ConversionType.ENERGY) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.ENERGY
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.ENERGY_UNITS
}

class PowerConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        val fromDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromDef == null || toDef == null || 
            fromDef.category != ConversionType.POWER || 
            toDef.category != ConversionType.POWER) {
            return null
        }
        
        val baseValue = value * fromDef.conversionFactor
        val resultValue = baseValue / toDef.conversionFactor
        
        return ConversionResult(
            inputValue = value,
            inputUnit = fromDef.symbol,
            outputValue = resultValue,
            outputUnit = toDef.symbol,
            conversionType = ConversionType.POWER
        )
    }
    
    override fun getSupportedUnits(): List<UnitDefinition> = UnitDefinitions.POWER_UNITS
}
