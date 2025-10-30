# Сборка APK для Universal Converter

## 🚀 Быстрая сборка

### Windows

```cmd
# 1. Откройте командную строку в папке проекта
# 2. Запустите сборку
gradlew.bat assembleDebug

# 3. APK будет создан в:
# app/build/outputs/apk/debug/app-debug.apk
```

### Linux/Mac

```bash
# 1. Откройте терминал в папке проекта
# 2. Сделайте gradlew исполняемым
chmod +x gradlew

# 3. Запустите сборку
./gradlew assembleDebug

# 4. APK будет создан в:
# app/build/outputs/apk/debug/app-debug.apk
```

## 📱 Установка APK

### Через ADB

```bash
# 1. Подключите Android устройство
adb devices

# 2. Установите APK
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Через файловый менеджер

1. Скопируйте APK на устройство
2. Откройте файловый менеджер
3. Найдите APK файл
4. Нажмите для установки
5. Разрешите установку из неизвестных источников

## 🔧 Настройка окружения

### Переменные окружения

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

### Проверка установки

```bash
# Проверьте Java
java -version

# Проверьте Android SDK
adb version

# Проверьте Gradle
./gradlew --version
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

## 📦 Создание подписанного APK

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

### Ошибка "SDK location not found"

```bash
# Создайте local.properties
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
3. Проверьте логи сборки
4. Очистите кэш: `./gradlew clean`

### Ошибка установки APK

```bash
# Удалите старую версию
adb uninstall com.universalconverter

# Установите новую
adb install app/build/outputs/apk/debug/app-debug.apk
```

## 📊 Оптимизация APK

### Уменьшение размера

```bash
# Включите R8 оптимизацию
# В app/build.gradle.kts:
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
