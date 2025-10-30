@echo off
echo Building Universal Converter Android App...
echo.

REM Check if Android SDK is available
if not defined ANDROID_HOME (
    echo ERROR: ANDROID_HOME is not set. Please set it to your Android SDK path.
    echo Example: set ANDROID_HOME=C:\Users\YourName\AppData\Local\Android\Sdk
    pause
    exit /b 1
)

REM Check if Java is available
java -version >nul 2>&1
if %ERRORLEVEL% neq 0 (
    echo ERROR: Java is not installed or not in PATH.
    echo Please install Java JDK 8 or higher.
    pause
    exit /b 1
)

echo Android SDK found at: %ANDROID_HOME%
echo.

REM Make gradlew executable (for Unix-like systems)
if exist gradlew (
    echo Making gradlew executable...
    gradlew --version
)

echo.
echo Building the project...
echo.

REM Build the project
if exist gradlew.bat (
    gradlew.bat assembleDebug
) else if exist gradlew (
    ./gradlew assembleDebug
) else (
    echo ERROR: Gradle wrapper not found.
    echo Please run this from the project root directory.
    pause
    exit /b 1
)

if %ERRORLEVEL% equ 0 (
    echo.
    echo Build successful! APK created in app/build/outputs/apk/debug/
    echo.
    echo To install on device:
    echo 1. Enable Developer Options and USB Debugging on your Android device
    echo 2. Connect device via USB
    echo 3. Run: adb install app/build/outputs/apk/debug/app-debug.apk
    echo.
) else (
    echo.
    echo Build failed! Please check the error messages above.
    echo.
)

pause
