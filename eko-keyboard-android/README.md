# EKO Keyboard Android

Custom Android keyboard for the **Emoji-Kommunikations-Ontologie (EKO)** v0.3.0.

## Features

- **Custom Keyboard**: Specialized emoji keyboard for EKO sequences
- **Share Target**: Decode EKO sequences from shared text
- **Live Preview**: See decoded meaning as you type

## Build

```bash
# Setup distrobox container (optional)
distrobox create -n eko-android -i ubuntu:22.04 -H ~/distrobox/eko-android
distrobox enter eko-android
./setup-distrobox.sh

# Build
./gradlew assembleDebug

# Install on device
./gradlew installDebug
```

## Usage

1. Open EKO Keyboard app
2. Enable in system settings
3. Select as input method
4. Use in any app!

## License

CC BY-SA 4.0
