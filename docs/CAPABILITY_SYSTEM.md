# EDITH AI OS - Capability & Permission System

## 1. Safety & Security Philosophy

In EDITH AI OS, capabilities allow AI models to perform real-world actions on an Android device (e.g., capturing photos, reading location, searching the web, executing code).

To prevent unauthorized, malicious, or accidental actions, all capability calls are routed through the **Cybernetic Permission Vault**.

---

## 2. Access Tiers

Capabilities are categorized into four security Access Tiers:

| Access Tier | Description | Examples | Default Action |
| ----------- | ----------- | -------- | -------------- |
| **PUBLIC** | Non-sensitive, stateless compute tasks | Calculator, Math, Unit conversion | Always Allowed |
| **STANDARD** | Read-only external queries or status checks | Weather, Web Search, Time check | Allowed with logging |
| **PROTECTED** | Device sensor & location access | GPS location, System telemetry, Storage read | Prompt user or check Vault consent |
| **RESTRICTIVE** | Direct hardware mutation or camera/mic access | Camera photo capture, File deletion, Settings change | Always explicit prompt |

---

## 3. Vault Consent Policies

Users can set global or per-capability policies in the Vault UI screen (`VaultScreen.kt`):

1. **ALWAYS_ALLOW**: The capability executes instantly without prompting.
2. **PROMPT_ON_EVERY_CALL**: A pop-up dialog appears asking the user to approve or deny the action.
3. **ALWAYS_DENY**: The capability is blocked immediately, returning a permission error to the AI model.

---

## 4. Execution Sequence in Code

```
[ AI Model Output ]
       │
       ▼
( Tool Request: "capture_camera_photo" )
       │
       ▼
PermissionVault.evaluateAccess("capture_camera_photo")
       ├── Check Capability Access Tier (RESTRICTIVE)
       ├── Check User Vault Preference
       │
       ├── [ Preference == PROMPT ] ──> Display User Consent UI
       │                                     ├── Approved ──> Execute Plugin
       │                                     └── Denied   ──> Return Error to Model
       │
       └── [ Preference == ALLOW ] ──> Execute Plugin
```

---

## 5. Security Audit Log

Every capability execution attempt is recorded in the Room Database audit log (`AuditLogEntity`). Each entry includes:
- Timestamp
- Capability ID
- Request Parameters
- Access Tier
- User Approval State (Approved / Denied / Auto-Allowed)
- Execution Result
