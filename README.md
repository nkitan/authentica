# authentica
This is a simple and transparently secure two-factor authentication app written in Java for Android. The app uses Time-based One-Time Password (TOTP) algorithm to generate one-time codes for use in two-factor authentication.

## Getting Started
To use this app, you can clone the repository and open it in Android Studio. The app is built with Gradle, so you can easily run it on an Android device or emulator.

> **SDK note:** `app/build.gradle` pins `compileSdkVersion 29`,
> `buildToolsVersion "30.0.3"`, Android Gradle Plugin 4.1.2 and Gradle 6.5,
> so the machine needs the Android 29 platform and build-tools 30.0.3
> installed (Android Studio's SDK Manager can add them); a machine with
> only a current SDK platform will not build this project as-is.

```bash
git clone https://github.com/nkitan/authentica.git
cd authentica

# set gradlew as executable if not done already
chmod +x gradlew

# build using gradlew
./gradlew build
```
                               
## Features
This two-factor authentication app provides the following features:

* Add new accounts: you can add new accounts to the app by scanning a QR code or manually entering an account name and secret key.  
* Generate one-time codes: the app generates one-time codes using the TOTP algorithm, which can be used for two-factor authentication with supported services.    
* Copy codes: you can easily copy the one-time codes to the clipboard for use in other apps or websites.  
* Delete accounts: you can delete accounts from the app when they are no longer needed.  

## Usage
To add a new account to the app, you can either scan a QR code or manually enter an account name and secret key. The secret key can be obtained from the service that you want to use two-factor authentication with.  
  
* To generate a one-time code, simply select the account that you want to generate the code for, and the app will display the current one-time code for that account. You can copy the code to the clipboard and use it for two-factor authentication with the service.
  
* To delete an account, simply swipe left on the account that you want to delete and tap the "Delete" button.
  
## Security  
This two-factor authentication app is designed to be a secure way to protect your online accounts using a second layer of authentication in the form of a locally generated OTP. 
The app uses the widely used TOTP algorithm to generate one-time codes.

The app uses military grade encryption to protect your accounts. The secret keys are stored in the app's encrypted database which is protected by a master password that you create when you first use the app.  
  
![build workflow status](https://github.com/nkitan/authentica/actions/workflows/gradle.yml/badge.svg)

## Project Structure

```
app/
├── build.gradle                 # Android app module (applicationId: an.kit.authentica)
└── src/
    ├── main/java/an/kit/authentica/
    │   ├── MainActivity.java    # Account list / main screen
    │   ├── TOTPHelper.java      # TOTP code generation
    │   ├── EncryptionHelper.java
    │   ├── SecretKeyWrapper.java
    │   └── Entry.java / EntriesAdapter.java
    └── main/res/                # Layouts, drawables, values (incl. themes)
build.gradle                     # Top-level Gradle build
gradlew                          # Gradle wrapper
settings.gradle
```

## Development

Build, test and lint with the Gradle wrapper (requires the Android SDK;
open the project in Android Studio for device/emulator runs):

```bash
chmod +x gradlew
./gradlew build                 # Assemble + check
./gradlew test                  # Unit tests
./gradlew connectedAndroidTest  # Instrumented tests (device/emulator required)
./gradlew lint                  # Android lint
```

## License

MIT — see [LICENSE](LICENSE).
