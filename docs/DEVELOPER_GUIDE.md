# EDITH AI OS - Developer Onboarding & Contribution Guide

Welcome to the EDITH AI OS developer guide! This document covers setting up your local environment, building the project, running unit and UI tests, debugging, and submitting pull requests.

---

## 1. Local Development Setup

### System Requirements
- **OS**: macOS, Linux (Ubuntu 22.04+), or Windows 11 with WSL2.
- **Java**: JDK 17 (Eclipse Temurin or Azul Zulu recommended).
- **Android SDK**: Build Tools 36.0.0, Compile SDK 36.
- **Gradle**: 8.11+ (invoked via `./gradlew`).

### Environment Configuration
1. Clone the project:
   ```bash
   git clone https://github.com/edith-ai-os/edith-ai-os.git
   cd edith-ai-os
   ```
2. Copy environment template:
   ```bash
   cp .env.example .env
   ```
3. Set your Gemini API key in `.env`:
   ```env
   GEMINI_API_KEY=your_actual_gemini_api_key_here
   ```

---

## 2. Common Gradle Commands

```bash
# Clean build artifacts
./gradlew clean

# Build Debug APK
./gradlew assembleDebug

# Build Release APK
./gradlew assembleRelease

# Run unit tests & Robolectric JVM tests
./gradlew testDebugUnitTest

# Run Android Lint static analysis
./gradlew lint

# Run all checks (lint + test)
./gradlew check
```

---

## 3. Testing Guidelines

EDITH AI OS emphasizes fast, reliable testing:

- **Robolectric Tests**: Located under `app/src/test/java/`. These run locally on JVM without requiring an attached Android emulator.
- **Roborazzi Screenshot Tests**: Visual regression tests verifying Jetpack Compose UI components. Run `./gradlew recordRoborazziDebug` to record reference screenshots and `./gradlew verifyRoborazziDebug` to verify.

Example test pattern:
```kotlin
@RunWith(RobolectricTestRunner::class)
class RouterUnitTest {

    @Test
    fun testRouterFallbackWhenOffline() {
        val router = MultiModelRouter()
        val result = router.selectModel(isOnline = false)
        assertEquals(ModelType.ON_DEVICE_FALLBACK, result)
    }
}
```

---

## 4. UI Development with Jetpack Compose

- All screens are built with Jetpack Compose Material 3.
- Colors are defined in `ui/theme/Color.kt` using cyber-HUD palette variables (`CyberBackground`, `CyberCard`, `CyberNeonBlue`, `CyberNeonPurple`).
- Always assign a `testTag` modifier to key composables:
  ```kotlin
  Button(
      onClick = { viewModel.sendPrompt() },
      modifier = Modifier.testTag("send_prompt_button")
  ) {
      Text("Send")
  }
  ```

---

## 5. Submitting Your Changes

1. Create a feature branch off `develop`:
   ```bash
   git checkout -b feature/add-audio-capability
   ```
2. Make your edits and ensure all tests pass:
   ```bash
   ./gradlew testDebugUnitTest
   ./gradlew lint
   ```
3. Commit with a Conventional Commit message:
   ```bash
   git commit -m "feat(capabilities): implement native audio player capability"
   ```
4. Push to your fork and create a Pull Request on GitHub.
