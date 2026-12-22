# authentica

Secure, offline-first two-factor authentication (TOTP) app for Android written in Java.

## Highlights

- **RFC 6238 TOTP** (`HmacSHA1`, `HmacSHA256`, `HmacSHA512`) with locale-safe `Locale.US` formatting and explicit error propagation
- **QR code scanning & manual entry** via ZXing
- **Local encrypted storage** with backup disabled (`allowBackup="false"`, `fullBackupContent="false"`)
- **Modern Android toolchain**: Gradle 8.9, AGP 8.7.3, Java 17, `compileSdk 35`, `targetSdk 35`, `minSdk 24`, Material 1.12, AndroidX Navigation 2.8
- **Strict manifest security**: `usesCleartextTraffic="false"` and explicit `android:exported` declarations for Android 12+

## Build & Test

Requires JDK 17 and Android SDK Platform 35.

```bash
chmod +x gradlew
./gradlew test              # JVM unit tests (incl. RFC 6238 vectors)
./gradlew lint              # Android lint
./gradlew assembleDebug     # Build debug APK
./scripts/verify.sh         # Offline layout, docs, scripts, and XML checks
```

## Docs

- [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md)
- [docs/SECURITY.md](docs/SECURITY.md)
- [docs/CONTRIBUTING.md](docs/CONTRIBUTING.md)

## License

MIT — see [LICENSE](LICENSE).
