# Исправление определения темы через Android Configuration

## Проблема

Ошибка компиляции: `Unresolved reference 'brightness'` - `MaterialTheme.colorScheme.brightness` не существует.

## Причина

`brightness` не является свойством `MaterialTheme.colorScheme` в Compose.

## Решение

### Использовал Android Configuration API для определения темы:

```kotlin
CompositionLocalProvider(
    LocalTextSelectionColors provides TextSelectionColors(
        handleColor = if (LocalConfiguration.current.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES) {
            // В темной теме - светлый курсор
            Color.White
        } else {
            // В светлой теме - темный курсор
            Color.Black
        },
        backgroundColor = if (LocalConfiguration.current.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES) {
            // В темной теме - светлый фон выделения
            Color.White.copy(alpha = 0.3f)
        } else {
            // В светлой теме - темный фон выделения
            Color.Black.copy(alpha = 0.3f)
        }
    )
) {
    BasicTextField(/* ... */)
}
```

### Добавленные импорты:

```kotlin
import androidx.compose.ui.platform.LocalConfiguration
import android.content.res.Configuration
```

### Детали реализации:

1. **`LocalConfiguration.current.uiMode`** - получает текущий режим UI
2. **`Configuration.UI_MODE_NIGHT_MASK`** - маска для извлечения режима ночи
3. **`Configuration.UI_MODE_NIGHT_YES`** - константа для темной темы
4. **Битовая операция `and`** - извлекает только биты режима ночи

## Результат

### ✅ **Ошибка компиляции устранена:**

-   Используется правильный Android API
-   Код компилируется без ошибок
-   Курсор правильно адаптируется к теме

### ✅ **Правильное отображение курсора:**

-   **Темная тема**: Белый курсор (хорошо виден на темном фоне)
-   **Светлая тема**: Черный курсор (хорошо виден на светлом фоне)
-   **Автоматическое переключение**: Цвета меняются при смене темы

## Техническая информация

-   `LocalConfiguration.current.uiMode` - стандартный способ определения темы в Android
-   `Configuration.UI_MODE_NIGHT_YES` - правильная константа для темной темы
-   Битовая операция обеспечивает точное определение режима ночи
-   Работает с системными настройками темы Android
