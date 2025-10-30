# Инструкции по сборке Universal Converter

## Требования

### Системные требования

-   **Android Studio** Arctic Fox (2020.3.1) или новее
-   **Java JDK 8** или выше
-   **Android SDK** с API 24+ (Android 7.0)
-   **Gradle 8.2** (включен в проект)

### Настройка окружения

1. **Установите Android Studio**

    - Скачайте с [developer.android.com](https://developer.android.com/studio)
    - Установите Android SDK через SDK Manager

2. **Настройте переменные окружения**

    **Windows:**

    ```cmd
    set ANDROID_HOME=C:\Users\%USERNAME%\AppData\Local\Android\Sdk
    set PATH=%PATH%;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools
    ```

    **Linux/Mac:**

    ```bash
    export ANDROID_HOME=/home/username/Android/Sdk
    export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools
    ```

## Сборка проекта

### Способ 1: Через Android Studio

1. Откройте Android Studio
2. Выберите "Open an existing project"
3. Выберите папку с проектом
4. Дождитесь синхронизации Gradle
5. Нажмите "Build" → "Build Bundle(s) / APK(s)" → "Build APK(s)"

### Способ 2: Через командную строку

**Windows:**

```cmd
run.bat
```

**Linux/Mac:**

```bash
chmod +x run.sh
./run.sh
```

**Или напрямую через Gradle:**

```bash
./gradlew assembleDebug
```

## Установка на устройство

1. **Включите режим разработчика на Android устройстве:**

    - Перейдите в "Настройки" → "О телефоне"
    - Нажмите 7 раз на "Номер сборки"

2. **Включите USB отладку:**

    - Перейдите в "Настройки" → "Для разработчиков"
    - Включите "USB отладка"

3. **Подключите устройство и установите APK:**
    ```bash
    adb install app/build/outputs/apk/debug/app-debug.apk
    ```

## Структура проекта

```
converter/
├── app/
│   ├── src/main/
│   │   ├── java/com/universalconverter/
│   │   │   ├── converter/          # Конвертеры единиц измерения
│   │   │   ├── di/                 # Dependency Injection модули
│   │   │   ├── model/              # Модели данных
│   │   │   ├── network/            # Сетевые запросы
│   │   │   ├── parser/             # Парсер пользовательского ввода
│   │   │   ├── repository/         # Репозиторий данных
│   │   │   ├── ui/                 # UI компоненты
│   │   │   └── viewmodel/          # ViewModel
│   │   └── res/                    # Ресурсы (макеты, строки, цвета)
│   └── build.gradle.kts            # Конфигурация модуля
├── build.gradle.kts                # Конфигурация проекта
└── settings.gradle.kts             # Настройки проекта
```

## Возможные проблемы

### Ошибка "SDK location not found"

Убедитесь, что переменная `ANDROID_HOME` установлена правильно.

### Ошибка "Gradle sync failed"

1. Проверьте подключение к интернету
2. Очистите кэш: `./gradlew clean`
3. Перезапустите Android Studio

### Ошибка "Build failed"

1. Проверьте версию Java: `java -version`
2. Убедитесь, что Android SDK установлен
3. Проверьте логи сборки в Android Studio

## Дополнительные команды

```bash
# Очистка проекта
./gradlew clean

# Сборка release версии
./gradlew assembleRelease

# Запуск тестов
./gradlew test

# Проверка зависимостей
./gradlew dependencies
```

## Поддержка

При возникновении проблем:

1. Проверьте логи в Android Studio
2. Убедитесь, что все зависимости установлены
3. Проверьте версии Android SDK и Java
