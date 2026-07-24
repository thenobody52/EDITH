# Changelog

All notable changes to **EDITH AI OS** will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

---

## [Unreleased]

### Planned
- On-device lightweight LLM quantization execution via MediaPipe LLM Inference SDK.
- Multi-device agent sync and cloud backup via encrypted Firebase Firestore.
- Expanded hardware telemetry sensors (Bluetooth LE, NFC trigger events).

---

## [1.0.0] - 2026-07-24

### Added
- **Multi-Model Router (`core.router`)**: Intelligent fallback and model selection engine supporting Gemini 2.0 Flash, Gemini 1.5 Pro, and Local On-Device Fallback.
- **Capability Plugin System (`core.capabilities`)**: Extensible tools engine with camera capture, location tracking, web search, system state queries, and math/compute actions.
- **Workflow Skill Engine (`core.skills`)**: Multi-step automated workflow coordinator for complex user requests and autonomous agent task chains.
- **Cybernetic Permission Vault (`core.permissions`)**: Granular permission manager enforcing dynamic user consent, privilege scopes, and real-time execution bounds.
- **Memory & Knowledge Graph (`core.memory`)**: Room Database-backed persistent memory engine storing entity graph relations, user preferences, and temporal context.
- **Cyber HUD Compose UI (`ui`)**: Modern Material 3 interface featuring Edith HUD components, live system telemetry cards, visual skill manager, capability toggles, and chat interaction.
- **GitHub Actions CI/CD Pipeline (`.github/workflows`)**: Automated workflow for building debug/release APKs, running Robolectric/Unit tests, running Android Lint, and publishing build artifacts.
- **Comprehensive Open Source Documentation (`docs/`)**: Architecture specs, module breakdowns, provider guides, capability plugin docs, and developer onboarding instructions.
