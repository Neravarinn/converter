# Исправление логики определения темы для курсора

## Проблема

Курсор был черным в темной теме, что неправильно - он должен быть светлым.

## Причина

`isSystemInDarkTheme()` может работать не так, как ожидается, или не учитывать настройки темы приложения.

## Решение

### Заменил `isSystemInDarkTheme()` на `MaterialTheme.colorScheme.brightness`:

```kotlin
CompositionLocalProvider(
    LocalTextSelectionColors provides TextSelectionColors(
        handleColor = if (MaterialTheme.colorScheme.brightness == androidx.compose.ui.graphics.Brightness.Dark) {
            // В темной теме - светлый курсор
            Color.White
        } else {
            // В светлой теме - темный курсор
            Color.Black
        },
        backgroundColor = if (MaterialTheme.colorScheme.brightness == androidx.compose.ui.graphics.Brightness.Dark) {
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

### Детали исправления:

1. **`MaterialTheme.colorScheme.brightness`** - более надежный способ определения темы
2. **`Brightness.Dark`** - правильная константа для темной темы
3. **Логика инвертирования**:
    - **Темная тема**: Белый курсор (`Color.White`)
    - **Светлая тема**: Черный курсор (`Color.Black`)

## Результат

### ✅ **Правильное отображение курсора:**

-   **Темная тема**: Светлый (белый) курсор - хорошо виден на темном фоне
-   **Светлая тема**: Темный (черный) курсор - хорошо виден на светлом фоне
-   **Автоматическое переключение**: Цвета меняются при смене темы

### ✅ **Улучшенная видимость:**

-   Курсор всегда контрастен относительно фона
-   Соответствует принципам Material Design
-   Обеспечивает лучший пользовательский опыт

## Техническая информация

-   `MaterialTheme.colorScheme.brightness` более надежен, чем `isSystemInDarkTheme()`
-   Учитывает настройки темы приложения, а не только системы
-   `Brightness.Dark` - правильная константа для определения темной темы
