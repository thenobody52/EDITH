# EDITH AI OS - Providers & APIs Documentation

## 1. Multi-Model AI Routing Engine

EDITH AI OS interacts with external AI providers and local fallback engines via a unified provider strategy.

---

## 2. Supported AI Providers

### 2.1 Gemini REST API (Google DeepMind)
- **Primary Model**: `gemini-2.0-flash`
- **Secondary Model**: `gemini-1.5-pro`
- **Authentication**: API Key managed securely via `BuildConfig.GEMINI_API_KEY` (configured in `.env`).
- **Capabilities**: Function calling / Tool use, structured JSON response outputs, system instructions.

### 2.2 Firebase AI / Vertex AI for Firebase
- **SDK**: `com.google.firebase:firebase-ai`
- **Authentication**: Firebase AppCheck + Google Services configuration (`google-services.json`).
- **Use Case**: Secure server-side routing without requiring direct API key exposure on client devices.

### 2.3 On-Device Local Fallback Engine
- **Strategy**: Rule-based execution & lightweight response generator.
- **Trigger**: Activated automatically when network connectivity is lost or when offline mode is toggled in the HUD.

---

## 3. Configuring API Credentials

Credentials are managed through the **Secrets Gradle Plugin** and `.env` files:

1. Create a `.env` file at the repository root:
   ```env
   GEMINI_API_KEY=AIzaSyYourActualApiKeyHere
   ```
2. The Secrets Gradle Plugin generates a `BuildConfig.GEMINI_API_KEY` field during compilation.
3. Access in Kotlin:
   ```kotlin
   val apiKey = BuildConfig.GEMINI_API_KEY
   if (apiKey.isBlank()) {
       Log.w("Router", "Gemini API key is missing. Routing to local fallback.")
   }
   ```

---

## 4. Function Calling & Tool Integration Protocol

When making requests to Gemini models, EDITH automatically packages registered capability schemas into the request payload:

```json
{
  "contents": [
    {
      "role": "user",
      "parts": [{ "text": "What is the current system memory usage?" }]
    }
  ],
  "tools": [
    {
      "functionDeclarations": [
        {
          "name": "get_system_metrics",
          "description": "Returns current CPU, RAM, and battery telemetry.",
          "parameters": {
            "type": "OBJECT",
            "properties": {}
          }
        }
      ]
    }
  ]
}
```

When the model returns a `functionCall`, EDITH passes the call to `CapabilityRegistry` and the `PermissionVault` before returning the `functionResponse` back to the model.
