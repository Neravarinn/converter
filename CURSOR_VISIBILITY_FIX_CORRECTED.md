# Исправление видимости курсора в темной теме (исправлено)

## Проблема

Курсор (текстовый курсор) плохо виден в поле ввода при использовании темной темы Android.

## Первоначальная ошибка

Изначально была попытка использовать несуществующий параметр `cursorBrush` в `BasicTextField`, что вызывало ошибку компиляции:

```
Unresolved reference 'cursorBrush'
```

## Правильное решение

### Обернул `BasicTextField` в `CompositionLocalProvider` с настройкой `LocalTextSelectionColors`:

```kotlin
CompositionLocalProvider(
    LocalTextSelectionColors provides TextSelectionColors(
        handleColor = MaterialTheme.colorScheme.primary,
        backgroundColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
    )
) {
    BasicTextField(
        // ... остальные параметры
    )
}
```

### Детали исправления:

1. **`handleColor`** - цвет самого курсора (используется `MaterialTheme.colorScheme.primary`)
2. **`backgroundColor`** - цвет фона выделения текста (полупрозрачный primary цвет)
3. **`CompositionLocalProvider`** - правильный способ настройки цветов курсора в Compose
4. **Адаптивность** - цвета автоматически адаптируются к текущей теме (светлой/темной)

## Добавленные импорты:

```kotlin
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.runtime.CompositionLocalProvider
```

## Результат

### ✅ **Курсор теперь хорошо виден в обеих темах:**

-   **Светлая тема**: курсор отображается в primary цвете темы
-   **Темная тема**: курсор отображается в primary цвете темы (обычно светлый)
-   **Выделение текста**: полупрозрачный фон для лучшей видимости

### ✅ **Улучшенный UX:**

-   Пользователи могут легко видеть позицию курсора в любом режиме
-   Выделение текста также стало более заметным
-   Соответствует Material Design принципам

## Техническая информация

-   Используется `CompositionLocalProvider` с `LocalTextSelectionColors`
-   Цвета автоматически адаптируются к `MaterialTheme.colorScheme`
-   Это стандартный и рекомендуемый способ настройки цветов курсора в Jetpack Compose
