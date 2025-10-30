package com.universalconverter.parser

import com.universalconverter.model.ConversionType
import com.universalconverter.model.UnitDefinition
import com.universalconverter.model.UnitDefinitions
import java.util.regex.Pattern

data class ParsedInput(
    val value: Double,
    val fromUnit: String,
    val toUnit: String,
    val conversionType: ConversionType,
    val isValid: Boolean = true,
    val errorMessage: String? = null
)

class SmartInputParser {
    
    private val numberPattern = Pattern.compile("\\d+(?:\\.\\d+)?")
    private val unitPattern = Pattern.compile("[a-zA-Zа-яА-ЯёЁ]+")
    
    // Common conversion keywords
    private val conversionKeywords = mapOf(
        "в" to "to",
        "to" to "to",
        "конвертировать" to "to",
        "convert" to "to",
        "перевести" to "to",
        "translate" to "to",
        "из" to "from",
        "from" to "from",
        "от" to "from",
        "с" to "from",
        "в" to "to",
        "к" to "to",
        "на" to "to"
    )
    
    // Common number words in Russian
    private val numberWords = mapOf(
        "один" to 1.0, "одна" to 1.0, "одно" to 1.0,
        "два" to 2.0, "две" to 2.0,
        "три" to 3.0, "четыре" to 4.0, "пять" to 5.0,
        "шесть" to 6.0, "семь" to 7.0, "восемь" to 8.0,
        "девять" to 9.0, "десять" to 10.0,
        "одиннадцать" to 11.0, "двенадцать" to 12.0,
        "тринадцать" to 13.0, "четырнадцать" to 14.0,
        "пятнадцать" to 15.0, "шестнадцать" to 16.0,
        "семнадцать" to 17.0, "восемнадцать" to 18.0,
        "девятнадцать" to 19.0, "двадцать" to 20.0,
        "тридцать" to 30.0, "сорок" to 40.0,
        "пятьдесят" to 50.0, "шестьдесят" to 60.0,
        "семьдесят" to 70.0, "восемьдесят" to 80.0,
        "девяносто" to 90.0, "сто" to 100.0,
        "тысяча" to 1000.0, "миллион" to 1000000.0
    )
    
    fun parseInput(input: String): ParsedInput {
        if (input.isBlank()) {
            return ParsedInput(0.0, "", "", ConversionType.UNKNOWN, false, "Пустой ввод")
        }
        
        val cleanInput = input.trim()
        
        // Try to extract number
        val number = extractNumber(cleanInput)
        if (number == null) {
            return ParsedInput(0.0, "", "", ConversionType.UNKNOWN, false, "Не удалось найти число")
        }
        
        // Try to extract units
        val units = extractUnits(cleanInput)
        if (units.size < 2) {
            return ParsedInput(number, "", "", ConversionType.UNKNOWN, false, "Не удалось найти две единицы измерения")
        }
        
        val fromUnit = units[0]
        val toUnit = units[1]
        
        // Find unit definitions
        val fromUnitDef = UnitDefinitions.findUnitByAlias(fromUnit)
        val toUnitDef = UnitDefinitions.findUnitByAlias(toUnit)
        
        if (fromUnitDef == null) {
            return ParsedInput(number, fromUnit, toUnit, ConversionType.UNKNOWN, false, "Неизвестная единица измерения: $fromUnit")
        }
        
        if (toUnitDef == null) {
            return ParsedInput(number, fromUnit, toUnit, ConversionType.UNKNOWN, false, "Неизвестная единица измерения: $toUnit")
        }
        
        if (fromUnitDef.category != toUnitDef.category) {
            return ParsedInput(number, fromUnit, toUnit, ConversionType.UNKNOWN, false, "Нельзя конвертировать ${fromUnitDef.category} в ${toUnitDef.category}")
        }
        
        return ParsedInput(
            value = number,
            fromUnit = fromUnitDef.symbol,
            toUnit = toUnitDef.symbol,
            conversionType = fromUnitDef.category,
            isValid = true
        )
    }
    
    private fun extractNumber(input: String): Double? {
        // First try to find numeric value
        val matcher = numberPattern.matcher(input)
        if (matcher.find()) {
            return matcher.group().toDoubleOrNull()
        }
        
        // Try to find number words
        val words = input.lowercase().split("\\s+".toRegex())
        for (word in words) {
            if (numberWords.containsKey(word)) {
                return numberWords[word]
            }
        }
        
        return null
    }
    
    private fun extractUnits(input: String): List<String> {
        val units = mutableListOf<String>()
        val cleanInput = input.trim()
        
        // Try different patterns
        val patterns = listOf(
            // Pattern: "50 usd в byn" or "50 usd to byn"
            Regex("(\\d+(?:\\.\\d+)?)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+?)\\s+(в|to|к|на)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+)", RegexOption.IGNORE_CASE),
            // Pattern: "50 usd byn" (without separator)
            Regex("(\\d+(?:\\.\\d+)?)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+?)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+)", RegexOption.IGNORE_CASE),
            // Pattern: "usd в byn 50" or "usd to byn 50"
            Regex("([a-zA-Zа-яА-ЯёЁ\\s]+?)\\s+(в|to|к|на)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+?)\\s+(\\d+(?:\\.\\d+)?)", RegexOption.IGNORE_CASE),
            // Pattern: "из usd в byn 50" or "from usd to byn 50"
            Regex("(из|from|от|с)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+?)\\s+(в|to|к|на)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+?)\\s+(\\d+(?:\\.\\d+)?)", RegexOption.IGNORE_CASE),
            // Pattern: "50 из usd в byn" or "50 from usd to byn"
            Regex("(\\d+(?:\\.\\d+)?)\\s+(из|from|от|с)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+?)\\s+(в|to|к|на)\\s+([a-zA-Zа-яА-ЯёЁ\\s]+)", RegexOption.IGNORE_CASE)
        )
        
        for (pattern in patterns) {
            val match = pattern.find(cleanInput)
            if (match != null) {
                val groups = match.groupValues
                when (pattern) {
                    patterns[0] -> {
                        // "50 usd в byn" format
                        val fromUnit = groups[2].trim()
                        val toUnit = groups[4].trim()
                        if (isValidUnit(fromUnit) && isValidUnit(toUnit)) {
                            units.add(fromUnit)
                            units.add(toUnit)
                            return units
                        }
                    }
                    patterns[1] -> {
                        // "50 usd byn" format
                        val fromUnit = groups[2].trim()
                        val toUnit = groups[3].trim()
                        if (isValidUnit(fromUnit) && isValidUnit(toUnit)) {
                            units.add(fromUnit)
                            units.add(toUnit)
                            return units
                        }
                    }
                    patterns[2] -> {
                        // "usd в byn 50" format
                        val fromUnit = groups[1].trim()
                        val toUnit = groups[3].trim()
                        if (isValidUnit(fromUnit) && isValidUnit(toUnit)) {
                            units.add(fromUnit)
                            units.add(toUnit)
                            return units
                        }
                    }
                    patterns[3] -> {
                        // "из usd в byn 50" format
                        val fromUnit = groups[2].trim()
                        val toUnit = groups[4].trim()
                        if (isValidUnit(fromUnit) && isValidUnit(toUnit)) {
                            units.add(fromUnit)
                            units.add(toUnit)
                            return units
                        }
                    }
                    patterns[4] -> {
                        // "50 из usd в byn" format
                        val fromUnit = groups[3].trim()
                        val toUnit = groups[5].trim()
                        if (isValidUnit(fromUnit) && isValidUnit(toUnit)) {
                            units.add(fromUnit)
                            units.add(toUnit)
                            return units
                        }
                    }
                }
            }
        }
        
        // Fallback to original logic
        val words = cleanInput.split("\\s+".toRegex())
        
        // Look for conversion keywords to split input
        var conversionKeywordIndex = -1
        for (i in words.indices) {
            val word = words[i].lowercase()
            if (conversionKeywords.containsKey(word)) {
                conversionKeywordIndex = i
                break
            }
        }
        
        if (conversionKeywordIndex > 0) {
            // Split by conversion keyword
            val beforeKeyword = words.subList(0, conversionKeywordIndex).joinToString(" ")
            val afterKeyword = words.subList(conversionKeywordIndex + 1, words.size).joinToString(" ")
            
            val beforeUnit = findUnitInText(beforeKeyword)
            val afterUnit = findUnitInText(afterKeyword)
            
            if (beforeUnit != null) units.add(beforeUnit)
            if (afterUnit != null) units.add(afterUnit)
        } else {
            // Try to find units in the whole text
            val foundUnits = findUnitsInText(cleanInput)
            if (foundUnits.size >= 2) {
                units.addAll(foundUnits.take(2))
            }
        }
        
        return units
    }
    
    private fun isValidUnit(unit: String): Boolean {
        return UnitDefinitions.findUnitByAlias(unit) != null
    }
    
    private fun findUnitInText(text: String): String? {
        val cleanText = text.trim()
        val words = cleanText.split("\\s+".toRegex())
        
        // Try the whole text as one unit first (for multi-word units)
        val unit = UnitDefinitions.findUnitByAlias(cleanText)
        if (unit != null) {
            return cleanText
        }
        
        // Try combinations of words (case insensitive) - up to 4 words
        for (wordCount in 2..4) {
            for (i in 0..(words.size - wordCount)) {
                val combinedWords = words.subList(i, i + wordCount).joinToString(" ")
                val unit = UnitDefinitions.findUnitByAlias(combinedWords)
                if (unit != null) {
                    return combinedWords
                }
            }
        }
        
        // Try single words (case insensitive)
        for (word in words) {
            val unit = UnitDefinitions.findUnitByAlias(word)
            if (unit != null) {
                return word
            }
        }
        
        return null
    }
    
    private fun findUnitsInText(text: String): List<String> {
        val units = mutableListOf<String>()
        val words = text.split("\\s+".toRegex())
        
        // Try combinations of words first (up to 4 words) - longer matches are more specific
        for (wordCount in 4 downTo 2) {
            for (i in 0..(words.size - wordCount)) {
                val combinedWords = words.subList(i, i + wordCount).joinToString(" ")
                val unit = UnitDefinitions.findUnitByAlias(combinedWords)
                if (unit != null && !units.contains(combinedWords)) {
                    units.add(combinedWords)
                }
            }
        }
        
        // Try single words
        for (word in words) {
            val unit = UnitDefinitions.findUnitByAlias(word)
            if (unit != null && !units.contains(word)) {
                units.add(word)
            }
        }
        
        return units
    }
    
    fun suggestCorrections(input: String): List<String> {
        val suggestions = mutableListOf<String>()
        val words = input.split("\\s+".toRegex())
        
        for (word in words) {
            if (word.matches("[a-zA-Zа-яА-ЯёЁ]+".toRegex())) {
                val similarUnits = findSimilarUnits(word)
                suggestions.addAll(similarUnits)
            }
        }
        
        return suggestions.distinct().take(5)
    }
    
    private fun findSimilarUnits(word: String): List<String> {
        val suggestions = mutableListOf<String>()
        val lowerWord = word.lowercase()
        
        for (unit in UnitDefinitions.getAllUnits()) {
            // Check if word is similar to unit name or symbol
            if (isSimilar(lowerWord, unit.name.lowercase()) || 
                isSimilar(lowerWord, unit.symbol.lowercase())) {
                suggestions.add(unit.symbol)
            }
            
            // Check aliases
            for (alias in unit.aliases) {
                if (isSimilar(lowerWord, alias.lowercase())) {
                    suggestions.add(unit.symbol)
                }
            }
        }
        
        return suggestions
    }
    
    private fun isSimilar(word1: String, word2: String): Boolean {
        if (word1 == word2) return true
        
        // Simple similarity check based on common characters
        val commonChars = word1.toSet().intersect(word2.toSet()).size
        val maxLength = maxOf(word1.length, word2.length)
        
        return commonChars.toDouble() / maxLength > 0.6
    }
}
