# AGENTS.md

Operational and engineering standards for authentica.

- **Toolchain**: Gradle 8.9 / Android Gradle Plugin 8.7.3 / Java 17 / `compileSdk 35` / `targetSdk 35`.
- **Commands**: `./gradlew test`, `./gradlew lint`, `./gradlew assembleDebug`, `./scripts/verify.sh`.
- **Security**: Keep `allowBackup="false"`, `usesCleartextTraffic="false"`, explicit `android:exported`, and `Locale.US` for OTP formatting. Never commit keystores, APKs, or `.idea/`.
- **Docs**: Keep guides in `docs/` with required YAML frontmatter.
- **Git**: Conventional Commits (`<= 50` chars, imperative, no AI `Co-authored-by`).
