# EDITH AI OS - Module & Package Breakdown

This document provides a detailed breakdown of all primary modules and packages within the EDITH AI OS codebase (`com.example`).

---

## 📦 Root Package Structure

```
com.example/
├── MainActivity.kt                  # Main entry point & Jetpack Compose setup
├── core/                           # Intelligence, capabilities, skills, security
│   ├── capabilities/               # Dynamic capability plugins
│   ├── context/                    # Telemetry & system status harvester
│   ├── execution/                  # Tool execution engine
│   ├── memory/                     # Semantic memory & context retriever
│   ├── permissions/                # Permission Vault security scope manager
│   ├── planner/                    # Task planning & reasoning engine
│   ├── router/                     # Multi-model routing gateway
│   └── skills/                     # Workflow skill engine
├── data/                           # Data layer, database, repositories, viewmodels
│   ├── db/                         # Room Database DAOs & Entities
│   ├── model/                      # Domain models & state definitions
│   ├── repository/                 # Repositories & data source abstraction
│   └── viewmodel/                  # MainViewModel & UI State management
└── ui/                             # Jetpack Compose UI
    ├── components/                 # Edith HUD cards, indicators, status badges
    ├── screens/                    # ChatScreen, SkillsScreen, VaultScreen
    └── theme/                      # Color, Typography, Shape, Cyber-Theme
```

---

## 🔍 Module Details

### 1. `core.router`
- **Class**: `MultiModelRouter`
- **Description**: Manages model routing strategy. Selects between Gemini 2.0 Flash, Gemini 1.5 Pro, and local fallback strategies based on network availability and task complexity.

### 2. `core.capabilities`
- **Classes**: `CapabilityRegistry`, `CameraCapability`, `LocationCapability`, `WebSearchCapability`, `SystemMetricsCapability`, `MathCapability`
- **Description**: Modular tool implementations. Each capability implements a common interface defining function metadata, JSON schema, and execution handlers.

### 3. `core.permissions`
- **Classes**: `PermissionVault`, `PermissionScope`, `AccessTier`
- **Description**: Enforces security levels (Public, Standard, Protected, Restrictive). Requires explicit user confirmation when invoking protected capabilities.

### 4. `core.skills`
- **Classes**: `SkillEngine`, `WorkflowSkill`, `SkillStep`
- **Description**: Manages complex, multi-step workflows. Automates tasks like "Morning Routine", "Security Audit", and "System Check".

### 5. `core.memory`
- **Classes**: `MemoryEngine`, `KnowledgeGraph`
- **Description**: Manages persistent conversation history and user knowledge entities stored in Room Database.

### 6. `data.db`
- **Classes**: `AppDatabase`, `MessageDao`, `EntityDao`, `SkillDao`
- **Description**: SQLite Room database setup with Kotlin Coroutines and Flow support.

### 7. `data.viewmodel`
- **Class**: `MainViewModel`
- **Description**: Holds state for active chat, active skills, capability toggles, and security vault state. Exposes `StateFlow` streams to Compose UI.

### 8. `ui.screens` & `ui.components`
- **Composables**: `ChatScreen`, `EdithHudCard`, `CapabilityToggleCard`, `VaultStatusCard`
- **Description**: Responsive Jetpack Compose components styled using the Material 3 Cyber HUD theme.
