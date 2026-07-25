<div align="center">

# ⚡ EDITH AI OS ⚡

**Autonomous Agentic AI Operating System for Android**

*Developed by **FRAZIYM TECH & AI** • Software & Personal IP of Founder & CTO **Akik Faraji***

*Multi-Model AI Routing • Modular Capability Plugins • Workflow Skill Engine • Memory Knowledge Graph • Cybernetic Permission Vault*

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Android SDK](https://img.shields.io/badge/Android-API%2024%2B-brightgreen.svg)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-purple.svg)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-M3-4285F4.svg)](https://developer.android.com/jetpack/compose)
[![CI/CD Pipeline](https://github.com/edith-ai-os/edith-ai-os/actions/workflows/ci.yml/badge.svg)](.github/workflows/ci.yml)

---

</div>

## 📌 Overview

**EDITH AI OS** is an open-source, production-ready, agentic AI platform designed natively for Android. Built with **Kotlin** and **Jetpack Compose (Material 3)**, EDITH transforms standard mobile smartphones into proactive cybernetic assistants capable of multi-step reasoning, dynamic tool execution, contextual memory, and granular device capability control.

By combining cloud LLMs (Gemini 2.0 Flash / 1.5 Pro) with on-device intelligence and a strict Permission Vault, EDITH operates as a personal mobile AI hub—executing complex tasks safely and transparently.

---

## ✨ Key Features

### 🔀 Multi-Model AI Router (`core.router`)
- **Smart Model Gateway**: Automatically routes queries between cloud models (Gemini 2.0 Flash, Gemini 1.5 Pro) and on-device offline fallback logic.
- **Latency & Cost Optimization**: Dynamically selects the optimal model based on query complexity, network quality, and token cost limits.
- **Provider Abstraction**: Unified REST and Firebase AI client interfaces.

### 🧩 Modular Capability Plugins (`core.capabilities`)
- **Device API Integrations**: Live hardware telemetry, camera snapshot captures, GPS location querying, and system stat analysis.
- **Tool Registry**: Dynamic schema generation letting AI models inspect, invoke, and chain native Android capability tools.
- **Web & Compute Capabilities**: Embedded web search, mathematical calculators, and structured data parsers.

### ⚙️ Workflow Skill Engine (`core.skills`)
- **Agentic Workflows**: Multi-step automated skills for repetitive tasks (e.g., daily briefing, security scan, location check).
- **Interactive Execution**: Step-by-step progress tracking with pause, resume, and step verification callbacks.

### 🧠 Memory & Knowledge Graph (`core.memory`)
- **Context Persistence**: Local SQLite Room Database tracking long-term user entity relationships, conversational history, and temporal context.
- **Semantic Querying**: Rapid retrieval of past preferences, user directives, and active task states.

### 🛡️ Cybernetic Permission Vault (`core.permissions`)
- **Granular Security Scopes**: Every capability invocation is governed by user-configurable security tiers (Public, Standard, Protected, Restrictive).
- **Interactive Approvals**: Prompts user consent before executing hardware access, system modifications, or sensitive external requests.

### 🖥️ Cyber HUD Compose Interface (`ui`)
- **Material Design 3 HUD**: Futuristic dark-mode aesthetic with real-time system metrics, glowing status cards, and fluid animations.
- **Interactive Control Panels**: Live chat feed, skill manager dashboard, capability toggles, and security vault controls.

---

## 📐 Architecture

EDITH AI OS is structured following **Clean Architecture** and **MVVM** principles, ensuring modularity, testability, and seamless scalability.

```
                  ┌─────────────────────────────────────┐
                  │          Jetpack Compose UI         │
                  │  (Chat, HUD Cards, Vault Controls)  │
                  └──────────────────┬──────────────────┘
                                     │
                                     ▼
                  ┌─────────────────────────────────────┐
                  │          MainViewModel              │
                  │   (UI StateFlow & Intent Handlers)   │
                  └──────────────────┬──────────────────┘
                                     │
            ┌────────────────────────┼────────────────────────┐
            ▼                        ▼                        ▼
  ┌──────────────────┐     ┌──────────────────┐     ┌──────────────────┐
  │   Multi-Model    │     │   Capability     │     │ Workflow Skill   │
  │     Router       │     │ Plugin Registry  │     │     Engine       │
  └─────────┬────────┘     └─────────┬────────┘     └─────────┬────────┘
            │                        │                        │
            ▼                        ▼                        ▼
  ┌────────────────────────────────────────────────────────────────────┐
  │                   Permission Vault Security Gate                    │
  └──────────────────────────────────┬─────────────────────────────────┘
                                     │
            ┌────────────────────────┴────────────────────────┐
            ▼                                                 ▼
  ┌──────────────────┐                               ┌──────────────────┐
  │  Memory Engine   │                               │ Android System   │
  │  (Room SQLite)   │                               │ APIs & Telemetry │
  └──────────────────┘                               └──────────────────┘
```

For comprehensive architectural details, see [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).

---

## 🖼️ Screenshots

<div align="center">

| Cyber HUD Dashboard | Live Agent Chat | Capability & Vault Controls |
| :---: | :---: | :---: |
| *System status & telemetry* | *Multi-model interactive chat* | *Granular permission scopes* |

> *(Screenshots showcase the Material 3 Cyber HUD theme operating on Android API 36)*

</div>

---

## 🚀 Installation & Setup

### Prerequisites
- **Android Studio**: Ladybug (2024.2.1) or newer.
- **JDK**: Java 17 (Temurin or Zulu).
- **Android Device / Emulator**: Running Android 7.0 (API level 24) or higher.

### Step-by-Step Setup

1. **Clone the repository**:
   ```bash
   git clone https://github.com/edith-ai-os/edith-ai-os.git
   cd edith-ai-os
   ```

2. **Configure API Secrets**:
   Copy the `.env.example` file to `.env`:
   ```bash
   cp .env.example .env
   ```
   Open `.env` and enter your API keys (e.g. Gemini API Key):
   ```env
   GEMINI_API_KEY=your_gemini_api_key_here
   ```

3. **Build the Debug APK**:
   ```bash
   ./gradlew assembleDebug
   ```

4. **Install on connected Android Device**:
   ```bash
   ./gradlew installDebug
   ```

---

## 🛠️ Development Workflow

EDITH AI OS relies on standard Gradle tasks for building, testing, and verifying code quality:

```bash
# Run unit & Robolectric tests
./gradlew testDebugUnitTest

# Run Android Lint checks
./gradlew lint

# Format and check code compliance
./gradlew check

# Build production Release APK
./gradlew assembleRelease
```

---

## 🗺️ Roadmap

- [x] **v1.0**: Core Architecture, Multi-Model Router, Capability Plugins, Cyber HUD UI, GitHub Actions CI/CD.
- [ ] **v1.1**: On-device LLM quantization execution via MediaPipe LLM Inference SDK.
- [ ] **v1.2**: Encrypted multi-device synchronization using Firebase Cloud Firestore.
- [ ] **v1.3**: Voice wake-word detection and hands-free conversational audio streaming.
- [ ] **v2.0**: Autonomous multi-agent swarm collaboration and third-party plugin marketplace.

---

## 🤝 Contributing

We welcome contributions from developers, designers, and security researchers! Please see [CONTRIBUTING.md](CONTRIBUTING.md) for details on our code style, commit message conventions, and pull request process.

Please also read our [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md) before joining discussions or contributing.

---

## 🔒 Security

Security vulnerabilities or concerns should be reported confidentially following our [SECURITY.md](SECURITY.md) policy. Do not open public GitHub issues for security reports.

---

## 📚 Documentation Deep Dive

Explore detailed developer guides in the `docs/` folder:
- 🏗️ [Architecture Overview](docs/ARCHITECTURE.md)
- 📦 [Module Breakdown](docs/MODULES.md)
- 🔌 [Plugin System Guide](docs/PLUGIN_SYSTEM.md)
- 🌐 [Providers & APIs Documentation](docs/PROVIDERS_AND_APIS.md)
- 🛡️ [Capability System & Security](docs/CAPABILITY_SYSTEM.md)
- 💻 [Developer Onboarding Guide](docs/DEVELOPER_GUIDE.md)

---

## 📜 License & Copyright

EDITH AI OS is developed by **FRAZIYM TECH & AI**.
Software Copyright & Personal IP © 2026 **Akik Faraji** (Founder & CTO, FRAZIYM TECH & AI).
Licensed under the [MIT License](LICENSE).

---

## 🙏 Acknowledgements

- **Google DeepMind & AI Studio**: For Gemini AI Models and SDKs.
- **Android Jetpack Team**: For Jetpack Compose, Room, and Material 3 design libraries.
- **Square**: For OkHttp, Retrofit, and Moshi Kotlin.
- **The Open Source Community**: For ongoing inspiration in autonomous agent design.

---

<div align="center">
Built with ❤️ for the open-source Android & AI community.
</div>
