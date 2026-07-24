# Security Policy

## Supported Versions

We actively maintain EDITH AI OS and provide security patches for the following versions:

| Version | Supported          |
| ------- | ------------------ |
| 1.0.x   | :white_check_mark: |
| < 1.0   | :x:                |

## Security Architecture Highlights

EDITH AI OS is built with privacy and security at its core:
- **Permission Vault Isolation**: Capabilities and system tools are strictly governed by explicit user approval scopes.
- **Secrets Gradle Plugin**: Sensitive API credentials and keys are never hardcoded into source code or compiled assets.
- **Local Storage Encryption**: Knowledge graph data and chat histories stored in SQLite Room are scoped strictly to private app storage.

## Reporting a Vulnerability

We take the security of EDITH AI OS seriously. If you discover a security vulnerability, please follow our responsible disclosure process:

1. **Do NOT open a public GitHub issue** for security vulnerabilities.
2. Email your findings directly to **security@edith-ai-os.org** or use GitHub's private vulnerability reporting feature under the **Security** tab.
3. Include the following information in your report:
   - Type of issue (e.g., capability escalation, key leakage, unauthorized permission bypass)
   - Detailed step-by-step instructions to reproduce the issue
   - Proof-of-concept code or screenshots (if applicable)
   - Impact assessment

## Response Process

- **Acknowledgement**: We will acknowledge receipt of your report within 48 hours.
- **Assessment**: Our core engineering team will verify the issue and assign a severity score.
- **Fix & Patch**: We aim to release a patch for critical security bugs within 7 business days.
- **Public Disclosure**: Once fixed, a security advisory will be published and credit will be awarded in our RELEASE notes (unless reporter requests anonymity).

Thank you for keeping EDITH AI OS and our users safe!
