# Исправление импорта для isSystemInDarkTheme

## Проблема

Ошибка компиляции: `Unresolved reference 'isSystemInDarkTheme'`

## Причина

Функция `isSystemInDarkTheme()` не была импортирована.

## Решение

### Добавлен недостающий импорт:

```kotlin
import androidx.compose.foundation.isSystemInDarkTheme
```

### Полный список импортов для настройки курсора:

```kotlin
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
```

## Результат

### ✅ **Ошибка компиляции устранена:**

-   `isSystemInDarkTheme()` теперь доступна
-   Код компилируется без ошибок
-   Курсор динамически адаптируется к теме

### ✅ **Функциональность:**

-   В темной теме: белый курсор
-   В светлой теме: черный курсор
-   Автоматическое переключение при смене темы

## Техническая информация

-   `isSystemInDarkTheme()` находится в пакете `androidx.compose.foundation`
-   Это стандартная функция Compose для определения темы системы
-   Не требует дополнительных зависимостей
