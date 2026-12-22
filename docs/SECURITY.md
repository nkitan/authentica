---
title: authentica Security Model
description: Android manifest hardening, backup prevention, and OTP invariants.
status: accepted
owner: nkitan
updated: 2026-12-22
tags: [security, android, totp]
source_of_truth_for: security-model
---

# Security Model

- `android:allowBackup="false"` and `android:fullBackupContent="false"` prevent cloud/ADB backup extraction of secrets.
- `android:usesCleartextTraffic="false"` blocks plaintext HTTP traffic.
- Explicit `android:exported` values on every activity prevent unintended external launches.
- `TOTPHelper` uses `Locale.US` so OTP codes always format ASCII digits regardless of device locale, and fails loudly on invalid keys or crypto errors.
