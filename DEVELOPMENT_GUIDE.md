# Руководство по разработке Universal Converter

## 🏗️ Архитектура проекта

### MVVM Pattern

```
View (Compose UI) ↔ ViewModel ↔ Repository ↔ Data Sources
```

### Модульная структура

```
app/
├── converter/          # Конвертеры единиц измерения
├── di/                 # Dependency Injection
├── model/              # Модели данных
├── network/            # Сетевой слой
├── parser/             # Парсер пользовательского ввода
├── repository/         # Репозиторий данных
├── ui/                 # UI компоненты
└── viewmodel/          # ViewModel
```

## 🔧 Настройка среды разработки

### Требования

-   **Android Studio** Arctic Fox (2020.3.1) или новее
-   **Java JDK 8** или выше
-   **Android SDK** с API 24+
-   **Gradle 8.2**

### Установка

1. Клонируйте репозиторий
2. Откройте в Android Studio
3. Дождитесь синхронизации Gradle
4. Запустите приложение

## 📱 Основные компоненты

### 1. SmartInputParser

```kotlin
class SmartInputParser {
    fun parseInput(input: String): ParsedInput
    fun suggestCorrections(input: String): List<String>
}
```

**Функции:**

-   Парсинг пользовательского ввода
-   Извлечение чисел и единиц измерения
-   Определение типа конвертации
-   Предложение исправлений

### 2. UnitConverter

```kotlin
interface UnitConverter {
    fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult?
    fun getSupportedUnits(): List<UnitDefinition>
}
```

**Реализации:**

-   `LengthConverter` - длина
-   `MassConverter` - масса
-   `VolumeConverter` - объем
-   `TemperatureConverter` - температура
-   `CurrencyConverter` - валюты

### 3. ConversionRepository

```kotlin
class ConversionRepository {
    suspend fun loadCurrencyRates(): Result<Map<String, Double>>
    fun convert(value: Double, fromUnit: String, toUnit: String, type: ConversionType): ConversionResult?
}
```

**Функции:**

-   Загрузка курсов валют
-   Выполнение конвертаций
-   Управление данными

### 4. ConversionViewModel

```kotlin
class ConversionViewModel {
    val uiState: StateFlow<ConversionUiState>
    val conversionHistory: StateFlow<List<ConversionResult>>

    fun convert(input: String)
    fun onInputChanged(input: String)
    fun clearInput()
}
```

**Функции:**

-   Управление состоянием UI
-   Обработка пользовательских действий
-   Управление историей

## 🎨 UI компоненты

### 1. ConverterScreen

```kotlin
@Composable
fun ConverterScreen(
    modifier: Modifier = Modifier,
    viewModel: ConversionViewModel = hiltViewModel()
)
```

**Элементы:**

-   Поле ввода
-   Кнопка конвертации
-   Отображение результата
-   История конвертаций
-   Справка

### 2. Тема

```kotlin
@Composable
fun UniversalConverterTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
)
```

**Особенности:**

-   Material Design 3
-   Elegant Gray цветовая схема
-   Поддержка темной темы
-   Адаптивный дизайн

## 🔌 Dependency Injection

### Hilt модули

```kotlin
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideCurrencyApiService(): CurrencyApiService
}
```

**Модули:**

-   `NetworkModule` - сетевые зависимости
-   `ConverterModule` - конвертеры
-   `ParserModule` - парсер
-   `AppModule` - основные зависимости

## 🌐 Сетевой слой

### API сервис

```kotlin
interface CurrencyApiService {
    @GET("latest/v1/currencies/usd.json")
    suspend fun getUsdRates(): Response<CurrencyResponse>
}
```

**Особенности:**

-   Retrofit для HTTP запросов
-   Gson для JSON парсинга
-   OkHttp для HTTP клиента
-   Логирование запросов

### Обработка ошибок

```kotlin
suspend fun loadCurrencyRates(): Result<Map<String, Double>> {
    try {
        val response = currencyApiService.getUsdRates()
        if (response.isSuccessful) {
            // Обработка успешного ответа
        } else {
            // Обработка ошибки HTTP
        }
    } catch (e: Exception) {
        // Обработка исключений
    }
}
```

## 🧪 Тестирование

### Unit тесты

```kotlin
@Test
fun testLengthConversion() {
    val converter = LengthConverter()
    val result = converter.convert(1.0, "m", "cm")
    assertEquals(100.0, result?.outputValue)
}
```

### UI тесты

```kotlin
@Test
fun testConversionInput() {
    composeTestRule.setContent {
        ConverterScreen()
    }

    composeTestRule.onNodeWithText("Введите запрос")
        .performTextInput("1 m в cm")

    composeTestRule.onNodeWithText("Конвертировать")
        .performClick()

    composeTestRule.onNodeWithText("100 cm")
        .assertIsDisplayed()
}
```

## 📊 Добавление новых единиц

### 1. Добавьте в UnitDefinitions

```kotlin
val NEW_UNITS = listOf(
    UnitDefinition("new_unit", "nu", listOf("новая единица"), 1.0, ConversionType.NEW_TYPE)
)
```

### 2. Создайте конвертер

```kotlin
class NewConverter : UnitConverter {
    override fun convert(value: Double, fromUnit: String, toUnit: String): ConversionResult? {
        // Логика конвертации
    }

    override fun getSupportedUnits(): List<UnitDefinition> = NEW_UNITS
}
```

### 3. Добавьте в репозиторий

```kotlin
fun convert(value: Double, fromUnit: String, toUnit: String, type: ConversionType): ConversionResult? {
    return when (type) {
        ConversionType.NEW_TYPE -> newConverter.convert(value, fromUnit, toUnit)
        // ... другие типы
    }
}
```

## 🔄 Добавление новых типов конвертации

### 1. Обновите enum

```kotlin
enum class ConversionType {
    // ... существующие типы
    NEW_TYPE
}
```

### 2. Добавьте в парсер

```kotlin
fun findUnitsByCategory(category: ConversionType): List<UnitDefinition> {
    return getAllUnits().filter { it.category == category }
}
```

### 3. Обновите UI

```kotlin
private fun getConversionTypeName(type: ConversionType): String {
    return when (type) {
        ConversionType.NEW_TYPE -> "Новый тип"
        // ... другие типы
    }
}
```

## 🚀 Сборка и развертывание

### Debug сборка

```bash
./gradlew assembleDebug
```

### Release сборка

```bash
./gradlew assembleRelease
```

### Подписание APK

1. Создайте keystore
2. Настройте signing config
3. Соберите release APK

## 📈 Мониторинг и аналитика

### Логирование

```kotlin
private val logger = Logger.getLogger("UniversalConverter")

fun convert(input: String) {
    logger.info("Converting: $input")
    // ... логика конвертации
}
```

### Метрики

-   Время конвертации
-   Популярные единицы
-   Ошибки парсинга
-   Использование функций

## 🔒 Безопасность

### Валидация ввода

```kotlin
fun parseInput(input: String): ParsedInput {
    if (input.isBlank()) {
        return ParsedInput(0.0, "", "", ConversionType.UNKNOWN, false, "Пустой ввод")
    }
    // ... валидация
}
```

### Сетевые запросы

-   HTTPS для всех API
-   Валидация ответов
-   Таймауты
-   Retry механизм

## 🎯 Лучшие практики

### Код

-   Используйте meaningful имена
-   Добавляйте комментарии
-   Следуйте Kotlin conventions
-   Пишите тесты

### UI

-   Используйте Material Design
-   Поддерживайте accessibility
-   Тестируйте на разных экранах
-   Оптимизируйте производительность

### Архитектура

-   Разделяйте ответственности
-   Используйте DI
-   Следуйте SOLID принципам
-   Документируйте API

## 🐛 Отладка

### Логи

```kotlin
Log.d("Converter", "Input: $input, Result: $result")
```

### Breakpoints

-   Установите в критических местах
-   Используйте conditional breakpoints
-   Проверяйте переменные

### Профилирование

-   Используйте Android Studio Profiler
-   Мониторьте память
-   Проверяйте производительность

## 🎉 Готово!

Теперь вы знаете, как разрабатывать Universal Converter:

-   ✅ **Понимаете архитектуру** проекта
-   ✅ **Можете добавлять** новые функции
-   ✅ **Знаете, как тестировать** код
-   ✅ **Умеете собирать** и развертывать приложение
-   ✅ **Следуете лучшим практикам** разработки

**Удачной разработки! 🚀**
