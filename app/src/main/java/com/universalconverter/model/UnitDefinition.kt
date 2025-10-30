package com.universalconverter.model

data class UnitDefinition(
    val name: String,
    val symbol: String,
    val aliases: List<String>,
    val conversionFactor: Double, // Factor to convert to base unit
    val category: ConversionType
)

object UnitDefinitions {
    
    // Length units (base unit: meter)
    val LENGTH_UNITS = listOf(
        UnitDefinition("meter", "m", listOf(
            "метр", "метры", "метров", "м", "m", "meter", "meters"
        ), 1.0, ConversionType.LENGTH),
        UnitDefinition("kilometer", "km", listOf(
            "километр", "км", "километры", "километров", "km", "kilometer", "kilometers"
        ), 1000.0, ConversionType.LENGTH),
        UnitDefinition("centimeter", "cm", listOf(
            "сантиметр", "см", "сантиметры", "сантиметров", "cm", "centimeter", "centimeters"
        ), 0.01, ConversionType.LENGTH),
        UnitDefinition("millimeter", "mm", listOf(
            "миллиметр", "мм", "миллиметры", "миллиметров", "mm", "millimeter", "millimeters"
        ), 0.001, ConversionType.LENGTH),
        UnitDefinition("inch", "in", listOf(
            "дюйм", "дюймы", "дюймов", "дюйм", "in", "inch", "inches"
        ), 0.0254, ConversionType.LENGTH),
        UnitDefinition("foot", "ft", listOf(
            "фут", "футы", "футов", "фут", "ft", "foot", "feet"
        ), 0.3048, ConversionType.LENGTH),
        UnitDefinition("yard", "yd", listOf(
            "ярд", "ярды", "ярдов", "ярд", "yd", "yard", "yards"
        ), 0.9144, ConversionType.LENGTH),
        UnitDefinition("mile", "mi", listOf(
            "миля", "мили", "миль", "миля", "mi", "mile", "miles"
        ), 1609.344, ConversionType.LENGTH)
    )
    
    // Mass units (base unit: kilogram)
    val MASS_UNITS = listOf(
        UnitDefinition("kilogram", "kg", listOf(
            "килограмм", "кг", "килограммы", "килограммов", "kg", "kilogram", "kilograms"
        ), 1.0, ConversionType.MASS),
        UnitDefinition("gram", "g", listOf(
            "грамм", "г", "граммы", "граммов", "g", "gram", "grams"
        ), 0.001, ConversionType.MASS),
        UnitDefinition("pound", "lb", listOf(
            "фунт", "фунты", "фунтов", "фунт", "lb", "pound", "pounds"
        ), 0.453592, ConversionType.MASS),
        UnitDefinition("ounce", "oz", listOf(
            "унция", "унции", "унций", "унция", "oz", "ounce", "ounces"
        ), 0.0283495, ConversionType.MASS),
        UnitDefinition("ton", "t", listOf(
            "тонна", "тонны", "тонн", "т", "t", "ton", "tons"
        ), 1000.0, ConversionType.MASS)
    )
    
    // Volume units (base unit: liter)
    val VOLUME_UNITS = listOf(
        UnitDefinition("liter", "l", listOf(
            "литр", "л", "литры", "литров", "l", "liter", "liters"
        ), 1.0, ConversionType.VOLUME),
        UnitDefinition("milliliter", "ml", listOf(
            "миллилитр", "мл", "миллилитры", "миллилитров", "ml", "milliliter", "milliliters"
        ), 0.001, ConversionType.VOLUME),
        UnitDefinition("gallon", "gal", listOf(
            "галлон", "галлоны", "галлонов", "галлон", "gal", "gallon", "gallons"
        ), 3.78541, ConversionType.VOLUME),
        UnitDefinition("quart", "qt", listOf(
            "кварта", "кварты", "кварт", "кварта", "qt", "quart", "quarts"
        ), 0.946353, ConversionType.VOLUME),
        UnitDefinition("pint", "pt", listOf(
            "пинта", "пинты", "пинт", "пинта", "pt", "pint", "pints"
        ), 0.473176, ConversionType.VOLUME),
        UnitDefinition("cup", "cup", listOf(
            "чашка", "чашки", "чашек", "чашка", "cup", "cups"
        ), 0.236588, ConversionType.VOLUME)
    )
    
    // Temperature units
    val TEMPERATURE_UNITS = listOf(
        UnitDefinition("celsius", "°C", listOf(
            "цельсий", "градус цельсия", "градусы цельсия", "градусов цельсия", "цельсия",
            "celsius", "c", "°c", "градус c", "градусы c"
        ), 1.0, ConversionType.TEMPERATURE),
        UnitDefinition("fahrenheit", "°F", listOf(
            "фаренгейт", "градус фаренгейта", "градусы фаренгейта", "градусов фаренгейта", "фаренгейта",
            "fahrenheit", "f", "°f", "градус f", "градусы f"
        ), 1.0, ConversionType.TEMPERATURE),
        UnitDefinition("kelvin", "K", listOf(
            "кельвин", "градус кельвина", "градусы кельвина", "градусов кельвина", "кельвина",
            "kelvin", "k", "градус k", "градусы k"
        ), 1.0, ConversionType.TEMPERATURE)
    )
    
    // Area units (base unit: square meter)
    val AREA_UNITS = listOf(
        UnitDefinition("square meter", "m²", listOf(
            "квадратный метр", "м²", "кв.м", "кв м", "квадратный метр", "m²", "square meter", "square meters"
        ), 1.0, ConversionType.AREA),
        UnitDefinition("square kilometer", "km²", listOf(
            "квадратный километр", "км²", "кв.км", "кв км", "квадратный километр", "km²", "square kilometer", "square kilometers"
        ), 1000000.0, ConversionType.AREA),
        UnitDefinition("square centimeter", "cm²", listOf(
            "квадратный сантиметр", "см²", "кв.см", "кв см", "квадратный сантиметр", "cm²", "square centimeter", "square centimeters"
        ), 0.0001, ConversionType.AREA),
        UnitDefinition("square inch", "in²", listOf(
            "квадратный дюйм", "дюйм²", "кв.дюйм", "кв дюйм", "квадратный дюйм", "in²", "square inch", "square inches"
        ), 0.00064516, ConversionType.AREA),
        UnitDefinition("square foot", "ft²", listOf(
            "квадратный фут", "фут²", "кв.фут", "кв фут", "квадратный фут", "ft²", "square foot", "square feet"
        ), 0.092903, ConversionType.AREA),
        UnitDefinition("acre", "ac", listOf(
            "акр", "акры", "акров", "акр", "ac", "acre", "acres"
        ), 4046.86, ConversionType.AREA)
    )
    
    // Time units (base unit: second)
    val TIME_UNITS = listOf(
        UnitDefinition("second", "s", listOf(
            "секунда", "сек", "секунды", "секунд", "s", "second", "seconds"
        ), 1.0, ConversionType.TIME),
        UnitDefinition("minute", "min", listOf(
            "минута", "мин", "минуты", "минут", "min", "minute", "minutes"
        ), 60.0, ConversionType.TIME),
        UnitDefinition("hour", "h", listOf(
            "час", "ч", "часы", "часов", "h", "hour", "hours"
        ), 3600.0, ConversionType.TIME),
        UnitDefinition("day", "d", listOf(
            "день", "дн", "дни", "дней", "d", "day", "days"
        ), 86400.0, ConversionType.TIME),
        UnitDefinition("week", "wk", listOf(
            "неделя", "нед", "недели", "недель", "wk", "week", "weeks"
        ), 604800.0, ConversionType.TIME),
        UnitDefinition("month", "mo", listOf(
            "месяц", "мес", "месяцы", "месяцев", "mo", "month", "months"
        ), 2629746.0, ConversionType.TIME),
        UnitDefinition("year", "y", listOf(
            "год", "г", "годы", "лет", "y", "year", "years"
        ), 31556952.0, ConversionType.TIME)
    )
    
    // Speed units (base unit: meter per second)
    val SPEED_UNITS = listOf(
        UnitDefinition("meter per second", "m/s", listOf(
            "метр в секунду", "м/с", "метр/сек", "м/сек", "m/s", "meter per second", "meters per second"
        ), 1.0, ConversionType.SPEED),
        UnitDefinition("kilometer per hour", "km/h", listOf(
            "километр в час", "км/ч", "км/час", "километр/час", "km/h", "kilometer per hour", "kilometers per hour"
        ), 0.277778, ConversionType.SPEED),
        UnitDefinition("mile per hour", "mph", listOf(
            "миля в час", "миль/ч", "миль/час", "миля/час", "mph", "mile per hour", "miles per hour"
        ), 0.44704, ConversionType.SPEED),
        UnitDefinition("foot per second", "ft/s", listOf(
            "фут в секунду", "фут/с", "фут/сек", "фут/секунда", "ft/s", "foot per second", "feet per second"
        ), 0.3048, ConversionType.SPEED),
        UnitDefinition("knot", "kn", listOf(
            "узел", "узлы", "узлов", "узел", "kn", "knot", "knots"
        ), 0.514444, ConversionType.SPEED)
    )
    
    // Pressure units (base unit: pascal)
    val PRESSURE_UNITS = listOf(
        UnitDefinition("pascal", "Pa", listOf(
            "паскаль", "па", "pascal", "pascals", "pa"
        ), 1.0, ConversionType.PRESSURE),
        UnitDefinition("kilopascal", "kPa", listOf(
            "килопаскаль", "кпа", "kilopascal", "kilopascals", "kpa"
        ), 1000.0, ConversionType.PRESSURE),
        UnitDefinition("bar", "bar", listOf(
            "бар", "bar", "bars"
        ), 100000.0, ConversionType.PRESSURE),
        UnitDefinition("atmosphere", "atm", listOf(
            "атмосфера", "атм", "atmosphere", "atmospheres", "atm"
        ), 101325.0, ConversionType.PRESSURE),
        UnitDefinition("pound per square inch", "psi", listOf(
            "фунт на квадратный дюйм", "пси", "pound per square inch", "pounds per square inch", "psi"
        ), 6894.76, ConversionType.PRESSURE)
    )
    
    // Energy units (base unit: joule)
    val ENERGY_UNITS = listOf(
        UnitDefinition("joule", "J", listOf(
            "джоуль", "дж", "joule", "joules", "j"
        ), 1.0, ConversionType.ENERGY),
        UnitDefinition("kilojoule", "kJ", listOf(
            "килоджоуль", "кдж", "kilojoule", "kilojoules", "kj"
        ), 1000.0, ConversionType.ENERGY),
        UnitDefinition("calorie", "cal", listOf(
            "калория", "кал", "calorie", "calories", "cal"
        ), 4.184, ConversionType.ENERGY),
        UnitDefinition("kilocalorie", "kcal", listOf(
            "килокалория", "ккал", "kilocalorie", "kilocalories", "kcal"
        ), 4184.0, ConversionType.ENERGY),
        UnitDefinition("watt hour", "Wh", listOf(
            "ватт-час", "вт⋅ч", "вт ч", "ватт час", "watt hour", "watt hours", "wh"
        ), 3600.0, ConversionType.ENERGY),
        UnitDefinition("kilowatt hour", "kWh", listOf(
            "киловатт-час", "квт⋅ч", "квт ч", "киловатт час", "kilowatt hour", "kilowatt hours", "kwh"
        ), 3600000.0, ConversionType.ENERGY)
    )
    
    // Power units (base unit: watt)
    val POWER_UNITS = listOf(
        UnitDefinition("watt", "W", listOf(
            "ватт", "вт", "watt", "watts", "w"
        ), 1.0, ConversionType.POWER),
        UnitDefinition("kilowatt", "kW", listOf(
            "киловатт", "квт", "kilowatt", "kilowatts", "kw"
        ), 1000.0, ConversionType.POWER),
        UnitDefinition("horsepower", "hp", listOf(
            "лошадиная сила", "л.с.", "лс", "лошадиная сила", "horsepower", "hp"
        ), 745.7, ConversionType.POWER),
        UnitDefinition("megawatt", "MW", listOf(
            "мегаватт", "мвт", "megawatt", "megawatts", "mw"
        ), 1000000.0, ConversionType.POWER)
    )
    
    // Currency units (special handling)
    val CURRENCY_UNITS = listOf(
        UnitDefinition("US Dollar", "USD", listOf(
            "доллар", "доллары", "долларов", "доллар сша", "американский доллар", 
            "usd", "dollar", "dollars", "us dollar", "американский доллар сша"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Euro", "EUR", listOf(
            "евро", "eur", "euro", "европейская валюта", "евро валюта"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Ukrainian Hryvnia", "UAH", listOf(
            "гривна", "гривны", "гривен", "украинская гривна", "украинский гривна",
            "uah", "hryvnia", "ukrainian hryvnia", "гривна украины"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Russian Ruble", "RUB", listOf(
            "рубль", "рубли", "рублей", "российский рубль", "русский рубль",
            "rub", "ruble", "russian ruble", "рубль россии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Belarusian Ruble", "BYN", listOf(
            "белорусский рубль", "бел рубль", "белорусский рубль", "бел. рубль",
            "byn", "belarusian ruble", "бел руб", "белорусский руб"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("British Pound", "GBP", listOf(
            "фунт стерлингов", "британский фунт", "английский фунт", "фунт",
            "gbp", "pound", "pounds", "british pound", "sterling pound"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Japanese Yen", "JPY", listOf(
            "йена", "йены", "йен", "японская йена", "японский йена",
            "jpy", "yen", "japanese yen", "йена японии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Chinese Yuan", "CNY", listOf(
            "юань", "юани", "юаней", "китайский юань", "китайский юань",
            "cny", "yuan", "chinese yuan", "юань китая", "женьминьби"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Polish Zloty", "PLN", listOf(
            "злотый", "злотые", "злотых", "польский злотый", "польский злотый",
            "pln", "zloty", "polish zloty", "злотый польши", "польский злотый"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Swiss Franc", "CHF", listOf(
            "швейцарский франк", "швейцарский франк", "франк", "франки",
            "chf", "franc", "swiss franc", "франк швейцарии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Canadian Dollar", "CAD", listOf(
            "канадский доллар", "канадский доллар", "канадский доллар",
            "cad", "canadian dollar", "доллар канады"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Australian Dollar", "AUD", listOf(
            "австралийский доллар", "австралийский доллар", "австралийский доллар",
            "aud", "australian dollar", "доллар австралии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Norwegian Krone", "NOK", listOf(
            "норвежская крона", "норвежская крона", "крона", "кроны",
            "nok", "krone", "norwegian krone", "крона норвегии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Swedish Krona", "SEK", listOf(
            "шведская крона", "шведская крона", "крона", "кроны",
            "sek", "krona", "swedish krona", "крона швеции"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Danish Krone", "DKK", listOf(
            "датская крона", "датская крона", "крона", "кроны",
            "dkk", "krone", "danish krone", "крона дании"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Czech Koruna", "CZK", listOf(
            "чешская крона", "чешская крона", "крона", "кроны",
            "czk", "koruna", "czech koruna", "крона чехии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Hungarian Forint", "HUF", listOf(
            "венгерский форинт", "венгерский форинт", "форинт", "форинты",
            "huf", "forint", "hungarian forint", "форинт венгрии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Turkish Lira", "TRY", listOf(
            "турецкая лира", "турецкая лира", "лира", "лиры",
            "try", "lira", "turkish lira", "лира турции"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Indian Rupee", "INR", listOf(
            "индийская рупия", "индийская рупия", "рупия", "рупии",
            "inr", "rupee", "indian rupee", "рупия индии"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("South Korean Won", "KRW", listOf(
            "южнокорейская вона", "южнокорейская вона", "вона", "воны",
            "krw", "won", "south korean won", "вона южной кореи"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Bitcoin", "BTC", listOf(
            "биткоин", "биткойн", "биткоин", "биткойн",
            "btc", "bitcoin", "криптовалюта биткоин"
        ), 1.0, ConversionType.CURRENCY),
        UnitDefinition("Ethereum", "ETH", listOf(
            "эфириум", "эфир", "эфириум", "эфир",
            "eth", "ethereum", "криптовалюта эфириум"
        ), 1.0, ConversionType.CURRENCY)
    )
    
    fun getAllUnits(): List<UnitDefinition> {
        return LENGTH_UNITS + MASS_UNITS + VOLUME_UNITS + TEMPERATURE_UNITS + 
               AREA_UNITS + TIME_UNITS + SPEED_UNITS + PRESSURE_UNITS + 
               ENERGY_UNITS + POWER_UNITS + CURRENCY_UNITS
    }
    
    fun findUnitByAlias(alias: String): UnitDefinition? {
        val lowerAlias = alias.lowercase().trim()
        return getAllUnits().find { unit ->
            unit.name.lowercase() == lowerAlias ||
            unit.symbol.lowercase() == lowerAlias ||
            unit.aliases.any { it.lowercase() == lowerAlias }
        }
    }
    
    fun findUnitsByCategory(category: ConversionType): List<UnitDefinition> {
        return getAllUnits().filter { it.category == category }
    }
}
