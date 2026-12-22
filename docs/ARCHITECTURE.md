---
title: authentica Architecture
description: Android module structure, TOTP engine design, and build toolchain.
status: accepted
owner: nkitan
updated: 2026-12-22
tags: [architecture, android, totp]
source_of_truth_for: app-architecture
---

# Architecture

- `TOTPHelper.java`: Pure-Java RFC 6238 generator supporting `HmacSHA1`, `HmacSHA256`, and `HmacSHA512`, testable directly on the JVM via `TOTPHelperTest.java`.
- `EncryptionHelper.java` & `SecretKeyWrapper.java`: Local secret wrapping and encrypted storage helpers.
- `MainActivity.java` & `EntriesAdapter.java`: Account list, live code refresh, copy, edit, and delete UI.
- `CaptureActivityAnyOrientation.java`: Non-exported QR scanner activity.
