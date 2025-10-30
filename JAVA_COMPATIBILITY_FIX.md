# Исправление проблемы совместимости Java и Gradle

## 🚨 Проблема

```
Your build is currently configured to use incompatible Java 21.0.7 and Gradle 8.2.
Cannot sync the project.

We recommend upgrading to Gradle version 9.0-milestone-1.
The minimum compatible Gradle version is 8.5.
The maximum compatible Gradle JVM version is 19.
```

## ✅ Решение

### Вариант 1: Обновление Gradle (Рекомендуется)

Я уже обновил конфигурацию проекта:

-   **Android Gradle Plugin**: 8.2.0 → 8.5.0
-   **Gradle Wrapper**: 8.2 → 8.5

### Вариант 2: Использование Java 19 или ниже

Если вы хотите использовать Java 21, обновите Gradle до версии 9.0+:

```bash
# Обновите gradle-wrapper.properties
distributionUrl=https\://services.gradle.org/distributions/gradle-9.0-milestone-1-bin.zip

# И обновите build.gradle.kts
id("com.android.application") version "8.5.0" apply false
```

### Вариант 3: Переключение на Java 19

```bash
# Установите Java 19
# Windows: Скачайте с https://adoptium.net/
# Linux: sudo apt install openjdk-19-jdk
# macOS: brew install openjdk@19

# Установите JAVA_HOME
export JAVA_HOME=/path/to/java19
```

## 🔧 Проверка исправления

### 1. Очистите проект

```bash
./gradlew clean
```

### 2. Синхронизируйте Gradle

В Android Studio:

-   File → Sync Project with Gradle Files
-   Или нажмите кнопку "Sync Now"

### 3. Проверьте версии

```bash
./gradlew --version
```

Должно показать:

```
Gradle 8.5
Build time: ...
Revision: ...
Kotlin: 1.9.20
Groovy: 3.0.17
Ant: Apache Ant(TM) version 1.10.11
JVM: 21.0.7 (Eclipse Adoptium 21.0.7+7)
OS: Windows 10 10.0 amd64
```

## 📱 Сборка проекта

После исправления совместимости:

```bash
# Debug сборка
./gradlew assembleDebug

# Release сборка
./gradlew assembleRelease
```

## 🐛 Дополнительные проблемы

### Если все еще есть ошибки:

1. **Очистите кэш Gradle**:

    ```bash
    ./gradlew clean
    rm -rf .gradle
    rm -rf app/build
    ```

2. **Перезапустите Android Studio**

3. **Проверьте настройки проекта**:
    - File → Project Structure → SDK Location
    - Убедитесь, что JDK указан правильно

### Если проблема с Hilt:

```kotlin
// В app/build.gradle.kts добавьте:
kapt {
    correctErrorTypes = true
}
```

## 🎯 Готово!

Теперь проект должен синхронизироваться без ошибок. Вы можете:

-   ✅ Синхронизировать проект в Android Studio
-   ✅ Собрать APK файл
-   ✅ Запустить приложение на устройстве

**Удачной разработки! 🚀**
