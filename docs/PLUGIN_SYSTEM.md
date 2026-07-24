# EDITH AI OS - Plugin System Documentation

## 1. Plugin Architecture Overview

EDITH AI OS features an extensible **Capability Plugin System**. Developers can create new capability plugins to grant EDITH AI OS access to external APIs, native Android hardware sensors, or custom software utilities.

---

## 2. Capability Plugin Interface

Every plugin must implement the `CapabilityPlugin` interface:

```kotlin
package com.example.core.capabilities

import org.json.JSONObject

interface CapabilityPlugin {
    val id: String
    val name: String
    val description: String
    val requiredAccessTier: AccessTier

    fun getParameterSchema(): JSONObject

    suspend fun execute(parameters: Map<String, Any>): CapabilityResult
}
```

### Result Types

```kotlin
sealed class CapabilityResult {
    data class Success(val data: Map<String, Any>, val summary: String) : CapabilityResult()
    data class Error(val message: String, val throwable: Throwable? = null) : CapabilityResult()
}
```

---

## 3. Creating a Custom Plugin (Example: Weather Capability)

Here is a step-by-step example of implementing a custom Weather Capability plugin:

```kotlin
package com.example.core.capabilities.plugins

import com.example.core.capabilities.CapabilityPlugin
import com.example.core.capabilities.CapabilityResult
import com.example.core.permissions.AccessTier
import org.json.JSONObject

class WeatherCapabilityPlugin : CapabilityPlugin {
    override val id: String = "get_weather_forecast"
    override val name: String = "Weather Forecast"
    override val description: String = "Retrieves live weather conditions for a given city."
    override val requiredAccessTier: AccessTier = AccessTier.STANDARD

    override fun getParameterSchema(): JSONObject {
        return JSONObject().apply {
            put("type", "OBJECT")
            put("properties", JSONObject().apply {
                put("city", JSONObject().apply {
                    put("type", "STRING")
                    put("description", "Name of the city, e.g., 'San Francisco'")
                })
            })
            put("required", org.json.JSONArray().put("city"))
        }
    }

    override suspend fun execute(parameters: Map<String, Any>): CapabilityResult {
        val city = parameters["city"] as? String ?: return CapabilityResult.Error("Missing 'city' parameter.")
        
        // Custom logic / API call
        return CapabilityResult.Success(
            data = mapOf("city" to city, "temperature" to "22°C", "condition" to "Sunny"),
            summary = "Weather in $city is 22°C and Sunny."
        )
    }
}
```

---

## 4. Registering a Plugin

Register your plugin in `CapabilityRegistry`:

```kotlin
CapabilityRegistry.registerPlugin(WeatherCapabilityPlugin())
```

Once registered:
1. The AI model receives the tool declaration automatically.
2. The user can view and enable/disable the capability in the HUD UI.
3. Requests to execute the plugin will pass through `PermissionVault`.
