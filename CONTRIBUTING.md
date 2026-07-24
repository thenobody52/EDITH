# Contributing to EDITH AI OS

First off, thank you for considering contributing to **EDITH AI OS**! It is contributions like yours that make EDITH AI OS a cutting-edge open-source agentic platform.

Please take a moment to review this document before submitting your code.

---

## Code of Conduct

This project and everyone participating in it is governed by the [EDITH AI OS Code of Conduct](CODE_OF_CONDUCT.md). By participating, you are expected to uphold this code.

---

## Getting Started

### Prerequisites
- **Android Studio**: Ladybug (2024.2.1) or newer recommended.
- **JDK**: Java Development Kit 17 (Temurin / Zulu).
- **Android SDK**: API Level 36 (Android 16 / Baklava) SDK installed.
- **Gradle**: 8.11+ (handled automatically via `./gradlew`).

### Setting Up Your Environment
1. Fork the repository on GitHub.
2. Clone your fork locally:
   ```bash
   git clone https://github.com/YOUR_USERNAME/edith-ai-os.git
   cd edith-ai-os
   ```
3. Copy `.env.example` to `.env`:
   ```bash
   cp .env.example .env
   ```
4. Open the project in Android Studio and let Gradle sync.
5. Build and run the project:
   ```bash
   ./gradlew assembleDebug
   ```

---

## Branching Strategy

We follow a modified Git Flow strategy:

- `main`: Contains production-ready code for releases.
- `develop`: Nightly integration branch for upcoming features.
- `feature/<short-description>`: Feature branches created from `develop`.
- `fix/<issue-number>-<description>`: Bug fix branches created from `develop` or `main`.
- `release/vX.Y.Z`: Release preparation branches.

---

## Coding Standards & Conventions

### Kotlin & Compose Best Practices
1. **Architecture**: Follow MVVM + Clean Architecture principles. UI components must remain stateless and observe state via `StateFlow` from ViewModels.
2. **Material 3**: Use Jetpack Compose with Material Design 3 tokens. Avoid hardcoding colors; use `MaterialTheme.colorScheme`.
3. **Type Safety**: Avoid `Any` or dynamic type casting. Use Kotlin `sealed class` or `sealed interface` for UI states (e.g., `Loading`, `Success`, `Error`).
4. **Testability**: Every interactive Composable must specify a unique `Modifier.testTag("tag_name")`.
5. **Coroutines**: Always explicitly specify Coroutine Dispatchers (`Dispatchers.IO`, `Dispatchers.Default`) when performing background or database operations.

### Code Style
- Run `./gradlew lint` before submitting a Pull Request.
- Follow the formatting rules in `.editorconfig`.
- Keep composables modularized and source files under 500 lines.

---

## Commit Message Conventions

We adhere to the [Conventional Commits](https://www.conventionalcommits.org/) specification:

`<type>(<scope>): <short summary>`

### Types
- `feat`: A new feature for the user or system.
- `fix`: A bug fix.
- `docs`: Documentation changes only.
- `style`: Changes that do not affect code logic (formatting, missing semi-colons, etc.).
- `refactor`: Code change that neither fixes a bug nor adds a feature.
- `test`: Adding missing tests or correcting existing tests.
- `ci`: Changes to CI/CD workflows and configuration scripts.
- `chore`: Updating dependencies, build configurations, or tooling.

### Examples
```bash
feat(router): add support for local fallback execution model
fix(vault): resolve permission check race condition in capability invocation
docs(readme): update system architecture diagram and feature list
ci(github-actions): add automated release bundle artifact generation
```

---

## Submitting Pull Requests

1. **Check for existing issues/PRs** to avoid duplicate work.
2. **Write unit tests** for any new core logic, router strategies, or ViewModel states.
3. **Ensure all checks pass**:
   ```bash
   ./gradlew testDebugUnitTest
   ./gradlew assembleDebug
   ```
4. Open a Pull Request against the `develop` branch.
5. Fill out the PR template completely, providing context, testing evidence, and screenshots if applicable.
6. Respond to feedback from maintainers in a timely manner.

---

## Reporting Issues

### Bug Reports
When reporting a bug, please include:
- A clear, descriptive title.
- Steps to reproduce the bug.
- Expected vs. actual behavior.
- Android OS version, device model, and app version.
- Logcat stack traces (if available).

### Feature Requests
When suggesting an enhancement:
- Explain the use case and why it benefits the community.
- Outline proposed solutions or user experiences.
- Indicate willingness to contribute code for the feature.

Thank you for contributing to EDITH AI OS!
