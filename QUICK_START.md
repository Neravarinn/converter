# Быстрый старт Universal Converter

## 🚀 Запуск за 5 минут

### 1. Подготовка окружения

```bash
# Убедитесь, что у вас установлены:
# - Android Studio
# - Java JDK 8+
# - Android SDK

# Проверьте переменные окружения
echo $ANDROID_HOME  # Linux/Mac
echo %ANDROID_HOME% # Windows
```

### 2. Клонирование и сборка

```bash
# Клонируйте проект
git clone <repository-url>
cd converter

# Соберите проект
./gradlew assembleDebug  # Linux/Mac
gradlew.bat assembleDebug  # Windows
```

### 3. Установка на устройство

```bash
# Подключите Android устройство
adb devices

# Установите APK
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 📱 Первое использование

### Основные функции

1. **Откройте приложение**
2. **Введите запрос** в поле ввода
3. **Нажмите "Конвертировать"**
4. **Посмотрите результат**

### Примеры запросов

```
50 USD в UAH
5 дюймов в миллиметры
10 килограмм в фунты
25 градусов цельсия в фаренгейт
```

## 🔧 Настройка

### Переменные окружения

**Windows:**

```cmd
set ANDROID_HOME=C:\Users\%USERNAME%\AppData\Local\Android\Sdk
set PATH=%PATH%;%ANDROID_HOME%\platform-tools
```

**Linux/Mac:**

```bash
export ANDROID_HOME=/home/username/Android/Sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools
```

### Android Studio

1. Откройте проект в Android Studio
2. Дождитесь синхронизации Gradle
3. Выберите устройство для запуска
4. Нажмите "Run"

## 🐛 Решение проблем

### Ошибка "SDK location not found"

```bash
# Создайте local.properties в корне проекта
echo sdk.dir=$ANDROID_HOME > local.properties
```

### Ошибка сборки

```bash
# Очистите проект
./gradlew clean

# Пересоберите
./gradlew assembleDebug
```

### Ошибка установки

```bash
# Проверьте подключение устройства
adb devices

# Переустановите
adb uninstall com.universalconverter
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 📊 Структура проекта

```
converter/
├── app/                    # Основное приложение
│   ├── src/main/java/      # Исходный код Kotlin
│   └── src/main/res/       # Ресурсы (UI, строки, цвета)
├── build.gradle.kts        # Конфигурация проекта
├── settings.gradle.kts     # Настройки Gradle
└── README.md              # Документация
```

## 🎯 Основные возможности

### Конвертация валют

-   200+ валют
-   Актуальные курсы
-   Криптовалюты

### Физические величины

-   Длина, масса, объем
-   Температура, площадь
-   Время, скорость
-   Давление, энергия, мощность

### Умный ввод

-   Естественный язык
-   Поддержка русского и английского
-   Исправление опечаток
-   История конвертаций

## 📱 Требования

-   **Android**: 7.0+ (API 24+)
-   **Память**: 50MB
-   **Интернет**: для курсов валют
-   **Разрешения**: INTERNET, ACCESS_NETWORK_STATE

## 🔄 Обновления

### Курсы валют

-   Обновляются автоматически
-   Кэшируются локально
-   Fallback на альтернативный CDN

### Приложение

-   Проверка обновлений в Google Play
-   Автоматическое обновление (если включено)

## 📞 Поддержка

### Документация

-   [README.md](README.md) - общее описание
-   [EXAMPLES.md](EXAMPLES.md) - примеры использования
-   [TECHNICAL_DETAILS.md](TECHNICAL_DETAILS.md) - технические детали
-   [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md) - инструкции по сборке

### Контакты

-   GitHub Issues для багов
-   Pull Requests для улучшений
-   Discussions для вопросов

## 🎉 Готово!

Теперь вы можете использовать Universal Converter для конвертации любых величин. Приложение поддерживает:

-   ✅ Валюты (USD, EUR, UAH, RUB, BTC, ETH и др.)
-   ✅ Длину (метры, дюймы, футы, мили и др.)
-   ✅ Массу (килограммы, фунты, унции и др.)
-   ✅ Объем (литры, галлоны, чашки и др.)
-   ✅ Температуру (Цельсий, Фаренгейт, Кельвин)
-   ✅ Площадь (квадратные метры, акры и др.)
-   ✅ Время (секунды, минуты, часы, дни и др.)
-   ✅ Скорость (км/ч, мили/ч, узлы и др.)
-   ✅ Давление (паскали, PSI, бары и др.)
-   ✅ Энергию (джоули, калории, кВт⋅ч и др.)
-   ✅ Мощность (ватты, лошадиные силы и др.)

**Удачного использования! 🚀**
