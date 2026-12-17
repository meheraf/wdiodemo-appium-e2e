# WDIO Native Demo App — Appium E2E Automation Framework

End-to-end Android test automation framework for the **WebdriverIO Native Demo App** (`com.wdiodemoapp`), built with **Java 21**, **Appium Java Client 10**, **TestNG**, and **Maven**.

The entire suite runs from a single command (`mvn clean test`) with automatic local Appium server startup and teardown.

---

## Tech Stack

- **Language:** Java 21
- **Build Tool:** Apache Maven (`maven-surefire-plugin`)
- **Mobile Automation:** Appium Java Client 10 + Appium 3 (`UiAutomator2`)
- **Test Runner:** TestNG (`testng.xml`)
- **Test Data & Config:** Jackson (`testdata.json`) & `config.properties`
- **Logging:** SLF4J + Logback

---

## Key Features

- **Single-Command Execution:** `DriverManager` manages the local Appium server lifecycle automatically via `AppiumDriverLocalService` (with `uiautomator2:chromedriver_autodownload` enabled for Appium 3).
- **Layered Architecture:** Clean separation between test classes (`tests`), business flows (`steps`), screen/component objects (`screens`), driver management (`driver`), configuration (`config`), and utilities (`utils`).
- **Externalized Configuration & Data:** Environment settings live in `config.properties` and test inputs in `testdata.json`.
- **Hybrid WebView Support:** Switches between `NATIVE_APP` and `WEBVIEW_com.wdiodemoapp` contexts cleanly.
- **System Popup Handling:** Handles Android / Google Password Manager autofill sheets via temporary `enableMultiWindows` toggling without failing on devices where no prompt appears.
- **Gestures, Deep Links & Lifecycle Verification:** Covers W3C vertical/horizontal swipes, drag-and-drop puzzle completion, `wdio://` deep links, app termination/relaunch checks, and screenshot capture.

---

## Project Structure

```text
wdiodemo-appium-e2e/
├── pom.xml
├── testng.xml
├── .gitignore
├── README.md
└── src/
    ├── main/
    │   ├── java/com/wdiodemo/
    │   │   ├── config/          # ConfigManager & TestDataReader
    │   │   ├── constants/       # AppConstants & ExpectedMessages
    │   │   ├── driver/          # DriverManager (Appium service + AndroidDriver lifecycle)
    │   │   ├── models/          # Immutable Java record models for testdata.json
    │   │   ├── screens/         # Screen objects, BaseScreen & reusable components
    │   │   ├── steps/           # High-level user flow step classes
    │   │   └── utils/           # ContextUtils, AppLifecycleUtils, GestureUtils, ScreenshotUtils
    │   └── resources/
    │       ├── config.properties
    │       ├── testdata.json
    │       └── logback.xml
    └── test/
        ├── java/com/wdiodemo/tests/
        │   ├── BaseTest.java
        │   └── WdioDemoE2eTest.java
        └── resources/
            └── apps/            # Place android.wdio.native.app.v2.2.0.apk here (ignored by Git)
```

---

## Prerequisites

Ensure the following tools are installed and available on your `PATH`:

1. **JDK 21+** (`java -version`)
2. **Apache Maven 3.9+** (`mvn -version`)
3. **Node.js & Appium 3** (`appium -v`) with the UiAutomator2 driver installed:
   ```bash
   npm install -g appium
   appium driver install uiautomator2
   ```
4. **Android SDK Platform-Tools (`adb`)** with `ANDROID_HOME` configured
5. **Android Device or Emulator** connected with USB Debugging enabled (verify with `adb devices`)

---

## Configuration

Open `src/main/resources/config.properties` and update the device and APK path for your environment:

- **`device.udid`**: Replace the default UDID with your connected device ID from `adb devices`.
- **`app.path`**: Download `android.wdio.native.app.v2.2.0.apk` from the official [WebdriverIO native-demo-app releases](https://github.com/webdriverio/native-demo-app/releases) and place it in `src/test/resources/apps/` (excluded from Git due to GitHub's 100 MB file limit), or leave `app.path` blank if the app is already installed on the device.
- **`appium.server.url`**: Defaults to `http://127.0.0.1:4723`.

> **Note:** Make sure your device screen is unlocked and no other Appium server is already occupying port `4723` before starting the run.

---

## Running the Tests

Run the full E2E suite from the project root:

```bash
mvn clean test
```

Maven will automatically:
1. Compile the project and load `testng.xml`.
2. Start a local Appium server on `127.0.0.1:4723`.
3. Execute all E2E tests in `WdioDemoE2eTest`.
4. Save screenshots and Surefire reports under `target/`.
5. Quit the `AndroidDriver` session and stop the local Appium server.

---

## Covered E2E Scenarios

- Home screen launch and content verification
- Login and Sign Up flows with native alert validation
- Forms interactions (text input mirroring, switch toggle, dropdown options & selection, Active/Inactive buttons, alert handling)
- Horizontal carousel swiping and vertical scrolling
- Drag-and-drop puzzle interactions
- Hybrid WebView context switching (`NATIVE_APP` <-> `WEBVIEW_com.wdiodemoapp`)
- Deep link navigation (`wdio://login`, `wdio://swipe`)
- App termination, relaunch state verification, and post-relaunch screenshot capture

---

## Reports & Artifacts

After execution, generated outputs are available in:

- **TestNG / Surefire Reports:** `target/surefire-reports/`
- **Captured Screenshots:** `target/screenshots/` (e.g., `home_screen_after_relaunch.png`)