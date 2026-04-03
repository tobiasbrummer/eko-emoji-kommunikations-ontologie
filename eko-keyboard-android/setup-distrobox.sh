#!/bin/bash
# EKO Keyboard Android Build Environment
#
# Create the container (run on host):
#   distrobox create -n eko-android -i ubuntu:22.04 -H ~/distrobox/eko-android
#   distrobox enter eko-android
#
# Then run this script inside the container:
#   chmod +x /path/to/setup-distrobox.sh && /path/to/setup-distrobox.sh

set -e

echo "=== Installing Android SDK Build Tools ==="

# Prerequisites
sudo apt-get update
sudo apt-get install -y \
    openjdk-17-jdk \
    wget \
    unzip \
    git \
    curl

# Set JAVA_HOME
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
echo "export JAVA_HOME=$JAVA_HOME" >> ~/.bashrc

# Android SDK
export ANDROID_HOME=$HOME/Android/Sdk
mkdir -p $ANDROID_HOME/cmdline-tools

echo "=== Downloading Android Command Line Tools ==="
cd /tmp
wget -q https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip -O cmdline-tools.zip
unzip -q cmdline-tools.zip
mv cmdline-tools $ANDROID_HOME/cmdline-tools/latest

# Add to PATH
export PATH=$PATH:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools
echo "export ANDROID_HOME=$ANDROID_HOME" >> ~/.bashrc
echo "export PATH=\$PATH:\$ANDROID_HOME/cmdline-tools/latest/bin:\$ANDROID_HOME/platform-tools" >> ~/.bashrc

echo "=== Accepting Licenses ==="
yes | sdkmanager --licenses > /dev/null 2>&1 || true

echo "=== Installing SDK Components ==="
sdkmanager --install \
    "platform-tools" \
    "build-tools;34.0.0" \
    "platforms;android-34" \
    "extras;android;m2repository" \
    "extras;google;m2repository"

echo "=== Done! ==="
echo "Android SDK installed at: $ANDROID_HOME"
echo ""
echo "To build the project:"
echo "  cd /path/to/eko-keyboard-android"
echo "  ./gradlew assembleDebug"
echo ""
echo "To install on device (with USB debugging enabled):"
echo "  ./gradlew installDebug"
