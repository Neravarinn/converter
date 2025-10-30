#!/bin/bash

echo "Building Universal Converter Android App..."
echo

# Check if Android SDK is available
if [ -z "$ANDROID_HOME" ]; then
    echo "ERROR: ANDROID_HOME is not set. Please set it to your Android SDK path."
    echo "Example: export ANDROID_HOME=/home/username/Android/Sdk"
    exit 1
fi

# Check if Java is available
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH."
    echo "Please install Java JDK 8 or higher."
    exit 1
fi

echo "Android SDK found at: $ANDROID_HOME"
echo

# Make gradlew executable
if [ -f "gradlew" ]; then
    echo "Making gradlew executable..."
    chmod +x gradlew
    ./gradlew --version
fi

echo
echo "Building the project..."
echo

# Build the project
if [ -f "gradlew" ]; then
    ./gradlew assembleDebug
elif [ -f "gradlew.bat" ]; then
    ./gradlew.bat assembleDebug
else
    echo "ERROR: Gradle wrapper not found."
    echo "Please run this from the project root directory."
    exit 1
fi

if [ $? -eq 0 ]; then
    echo
    echo "Build successful! APK created in app/build/outputs/apk/debug/"
    echo
    echo "To install on device:"
    echo "1. Enable Developer Options and USB Debugging on your Android device"
    echo "2. Connect device via USB"
    echo "3. Run: adb install app/build/outputs/apk/debug/app-debug.apk"
    echo
else
    echo
    echo "Build failed! Please check the error messages above."
    echo
fi
