# Обновленные инструкции по сборке Universal Converter

## 🚀 Быстрый старт

### 1. Подготовка окружения

```bash
# Убедитесь, что у вас установлены:
# - Android Studio
# - Java JDK 8-19 (рекомендуется Java 17)
# - Android SDK

# Проверьте переменные окружения
echo $ANDROID_HOME  # Linux/Mac
echo %ANDROID_HOME% # Windows
```

### 2. Клонирование проекта

```bash
# Клонируйте репозиторий
git clone <repository-url>
cd converter

# Или скачайте ZIP архив и распакуйте
```

### 3. Открытие в Android Studio

1. Запустите Android Studio
2. Выберите "Open an existing project"
3. Выберите папку с проектом
4. Дождитесь синхронизации Gradle

### 4. Сборка проекта

```bash
# Через командную строку
./gradlew assembleDebug  # Linux/Mac
gradlew.bat assembleDebug  # Windows

# Или через Android Studio
# Build → Build Bundle(s) / APK(s) → Build APK(s)
```

## 🔧 Настройка окружения

### Windows

```cmd
# Установите Android Studio
# Скачайте с https://developer.android.com/studio

# Установите Java 17 (рекомендуется)
# Скачайте с https://adoptium.net/

# Настройте переменные окружения
set ANDROID_HOME=C:\Users\%USERNAME%\AppData\Local\Android\Sdk
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.9.9-hotspot
set PATH=%PATH%;%ANDROID_HOME%\platform-tools;%ANDROID_HOME%\tools;%JAVA_HOME%\bin

# Проверьте установку
java -version
adb version
```

### Linux

```bash
# Установите Android Studio
# Скачайте с https://developer.android.com/studio

# Установите Java 17
sudo apt update
sudo apt install openjdk-17-jdk

# Настройте переменные окружения
export ANDROID_HOME=/home/username/Android/Sdk
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools:$JAVA_HOME/bin

# Добавьте в ~/.bashrc
echo 'export ANDROID_HOME=/home/username/Android/Sdk' >> ~/.bashrc
echo 'export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64' >> ~/.bashrc
echo 'export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools:$JAVA_HOME/bin' >> ~/.bashrc
source ~/.bashrc

# Проверьте установку
java -version
adb version
```

### macOS

```bash
# Установите Android Studio
# Скачайте с https://developer.android.com/studio

# Установите Java 17
brew install openjdk@17

# Настройте переменные окружения
export ANDROID_HOME=/Users/username/Library/Android/sdk
export JAVA_HOME=/opt/homebrew/opt/openjdk@17
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools:$JAVA_HOME/bin

# Добавьте в ~/.zshrc или ~/.bash_profile
echo 'export ANDROID_HOME=/Users/username/Library/Android/sdk' >> ~/.zshrc
echo 'export JAVA_HOME=/opt/homebrew/opt/openjdk@17' >> ~/.zshrc
echo 'export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools:$JAVA_HOME/bin' >> ~/.zshrc
source ~/.zshrc

# Проверьте установку
java -version
adb version
```

## 📱 Установка на устройство

### 1. Подготовка устройства

1. Включите "Режим разработчика":

    - Перейдите в "Настройки" → "О телефоне"
    - Нажмите 7 раз на "Номер сборки"

2. Включите "USB отладку":
    - Перейдите в "Настройки" → "Для разработчиков"
    - Включите "USB отладку"

### 2. Подключение устройства

```bash
# Подключите устройство через USB
adb devices

# Должно показать что-то вроде:
# List of devices attached
# 1234567890ABCDEF    device
```

### 3. Установка APK

```bash
# Установите APK
adb install app/build/outputs/apk/debug/app-debug.apk

# Или переустановите
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## 🏗️ Типы сборки

### Debug APK

```bash
./gradlew assembleDebug
```

-   **Размер**: ~15-20 MB
-   **Оптимизация**: Минимальная
-   **Отладка**: Включена
-   **Подпись**: Debug ключ

### Release APK

```bash
./gradlew assembleRelease
```

-   **Размер**: ~10-15 MB
-   **Оптимизация**: Максимальная
-   **Отладка**: Отключена
-   **Подпись**: Требуется release ключ

## 🔐 Создание подписанного APK

### 1. Создайте keystore

```bash
keytool -genkey -v -keystore universal-converter.keystore -alias universal-converter -keyalg RSA -keysize 2048 -validity 10000
```

### 2. Настройте signing config

Создайте файл `app/signing.properties`:

```properties
storeFile=../universal-converter.keystore
storePassword=your_store_password
keyAlias=universal-converter
keyPassword=your_key_password
```

### 3. Обновите build.gradle.kts

```kotlin
android {
    signingConfigs {
        create("release") {
            val properties = Properties()
            properties.load(FileInputStream(file("../signing.properties")))

            storeFile = file(properties["storeFile"] as String)
            storePassword = properties["storePassword"] as String
            keyAlias = properties["keyAlias"] as String
            keyPassword = properties["keyPassword"] as String
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.getByName("release")
        }
    }
}
```

### 4. Соберите release APK

```bash
./gradlew assembleRelease
```

## 🐛 Решение проблем

### Ошибка совместимости Java/Gradle

```
Your build is currently configured to use incompatible Java 21.0.7 and Gradle 8.2
```

**Решение:**

1. Обновите Gradle до 8.5+ (уже сделано в проекте)
2. Или используйте Java 17-19
3. Очистите проект: `./gradlew clean`

### Ошибка "SDK location not found"

```bash
# Создайте local.properties в корне проекта
echo sdk.dir=$ANDROID_HOME > local.properties
```

### Ошибка "Gradle sync failed"

```bash
# Очистите проект
./gradlew clean

# Пересоберите
./gradlew assembleDebug
```

### Ошибка "Build failed"

1. Проверьте версию Java: `java -version`
2. Убедитесь, что Android SDK установлен
3. Проверьте логи сборки в Android Studio
4. Очистите кэш: `./gradlew clean`

### Ошибка установки APK

```bash
# Удалите старую версию
adb uninstall com.universalconverter

# Установите новую
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Ошибка "Device not found"

```bash
# Проверьте подключение
adb devices

# Перезапустите adb
adb kill-server
adb start-server

# Проверьте USB драйверы (Windows)
```

## 📊 Оптимизация APK

### Уменьшение размера

```kotlin
// В app/build.gradle.kts:
android {
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}
```

### Анализ размера

```bash
# Анализируйте APK
./gradlew analyzeDebugApk
```

## 🚀 Автоматизация сборки

### Скрипт сборки (build.sh)

```bash
#!/bin/bash
echo "Building Universal Converter..."

# Очистка
./gradlew clean

# Сборка debug
./gradlew assembleDebug

# Проверка результата
if [ -f "app/build/outputs/apk/debug/app-debug.apk" ]; then
    echo "✅ Build successful!"
    echo "APK location: app/build/outputs/apk/debug/app-debug.apk"
    echo "Size: $(du -h app/build/outputs/apk/debug/app-debug.apk | cut -f1)"
else
    echo "❌ Build failed!"
    exit 1
fi
```

### Скрипт установки (install.sh)

```bash
#!/bin/bash
echo "Installing Universal Converter..."

# Проверка устройства
if ! adb devices | grep -q "device$"; then
    echo "❌ No Android device connected!"
    exit 1
fi

# Установка
adb install -r app/build/outputs/apk/debug/app-debug.apk

if [ $? -eq 0 ]; then
    echo "✅ Installation successful!"
    echo "Launching app..."
    adb shell am start -n com.universalconverter/.MainActivity
else
    echo "❌ Installation failed!"
    exit 1
fi
```

## 📱 Тестирование

### Установка на устройство

1. Включите "Режим разработчика"
2. Включите "USB отладку"
3. Подключите устройство
4. Установите APK

### Проверка работы

1. Откройте приложение
2. Попробуйте конвертировать валюты
3. Проверьте физические величины
4. Убедитесь в работе истории

## 🎯 Готово!

Теперь у вас есть готовый APK файл Universal Converter, который можно:

-   Установить на любое Android устройство
-   Распространять среди пользователей
-   Загрузить в Google Play Store
-   Использовать для тестирования

**Удачной сборки! 🚀**
