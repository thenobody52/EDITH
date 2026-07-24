# EDITH AI OS - Architecture Documentation

## 1. Executive Architecture Overview

**EDITH AI OS** is designed as a modular, agentic Android application following Clean Architecture and Model-View-ViewModel (MVVM) design patterns.

The architecture decouples the UI representation layer from intelligence processing, capability execution, and data persistence. This separation enables:
- **Scalability**: New LLM providers or capability plugins can be added without modifying the core UI or ViewModel logic.
- **Security**: All hardware and system interactions must pass through the Permission Vault before execution.
- **Reliability**: On-device fallbacks ensure partial functionality even without network connectivity.

---

## 2. Layered Architecture Diagram

```
+-------------------------------------------------------------------+
|                        PRESENTATION LAYER                         |
|   +-------------------+  +-------------------+  +---------------+ |
|   |   ChatScreenUI    |  |  EdithHudCards    |  | SkillManager  | |
|   +-------------------+  +-------------------+  +---------------+ |
|                                   ^                               |
|                                   | StateFlow / Jetpack Compose   |
|                                   v                               |
|                           MainViewModel                           |
+-----------------------------------┼-------------------------------+
                                    |
+-----------------------------------v-------------------------------+
|                            CORE ENGINE                            |
|  +-------------------+  +--------------------+  +---------------+ |
|  | MultiModelRouter  |  | SkillEnginePlanner |  | ExecutionEngine| |
|  +-------------------+  +--------------------+  +---------------+ |
|                                   |                               |
|                                   v                               |
|                     Cybernetic Permission Vault                   |
|                        (Security Scope Gate)                      |
|                                   |                               |
|          +------------------------+------------------------+      |
|          |                                                 |      |
|          v                                                 v      |
|  +-------------------+                             +------------+ |
|  | CapabilityPlugins |                             |MemoryEngine| |
|  +-------------------+                             +------------+ |
+-----------------------------------┼-------------------------------+
                                    |
+-----------------------------------v-------------------------------+
|                            DATA LAYER                             |
|  +-------------------+  +--------------------+  +---------------+ |
|  | Room Local DB     |  | Retrofit / Gemini  |  | Datastore Prefs| |
|  +-------------------+  +--------------------+  +---------------+ |
+-------------------------------------------------------------------+
```

---

## 3. Core Subsystem Responsibilities

### 3.1 Presentation Layer (`com.example.ui`)
- Built exclusively with **Jetpack Compose** and **Material Design 3**.
- Consists of screen composables (`ChatScreen.kt`, `SkillsScreen.kt`, `VaultScreen.kt`), HUD components (`EdithHudCard.kt`), and themes (`Theme.kt`, `Color.kt`).
- Utilizes `collectAsStateWithLifecycle()` to observe immutable UI state emitted by ViewModels.

### 3.2 Main ViewModel (`com.example.data.viewmodel.MainViewModel`)
- Serves as the central state coordinator.
- Accepts user intents (e.g., sending messages, triggering skills, toggling capabilities, updating vault settings).
- Manages state flows for chat messages, active skills, capability statuses, and permission states.

### 3.3 Multi-Model Router (`com.example.core.router`)
- Evaluates incoming queries based on latency, model capabilities, availability, and user configuration.
- Routes requests to Gemini 2.0 Flash, Gemini 1.5 Pro, or on-device offline engines.
- Handles provider failover seamlessly.

### 3.4 Capability Plugins (`com.example.core.capabilities`)
- Implements dynamic tools that the AI model can invoke.
- Includes Camera capability, Location provider, Web search capability, System metrics harvester, and Math evaluator.
- Exposes JSON Schema definitions for function calling.

### 3.5 Cybernetic Permission Vault (`com.example.core.permissions`)
- Enforces strict security bounds before any capability execution occurs.
- Maintains user consent preferences (Always Allow, Prompt, Deny).
- Logs audit trails of executed actions.

### 3.6 Memory Knowledge Engine (`com.example.core.memory` & `com.example.data.db`)
- Powered by Room SQLite Database.
- Stores message logs, learned user preferences, knowledge entity links, and skill execution histories.

---

## 4. Data Flow Sequence

1. **User Prompt**: User enters a prompt via `ChatScreen`.
2. **ViewModel Event**: `MainViewModel.sendMessage()` is invoked.
3. **Router Dispatch**: Prompt is sent to `MultiModelRouter`.
4. **Tool Schema Injection**: Available capabilities registered in `CapabilityRegistry` are injected into the model request.
5. **Model Response**: The LLM responds with either a final text answer or a tool invocation request.
6. **Permission Gate**: If a tool invocation is requested, `PermissionVault` verifies access rights.
7. **Execution & Memory**: Upon permission clearance, `ExecutionEngine` executes the plugin, logs the result in `MemoryEngine`, and feeds the tool result back to the LLM.
8. **UI Emission**: The final result is emitted via `StateFlow` to the UI.
