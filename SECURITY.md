# Security Policy & Guidelines — Champions Hub

Champions Hub is committed to maintaining the highest level of security, data privacy, and operational integrity for our global hackathons, esports arenas, and competitive community.

---

## 1. Supported Versions

Security updates and patches are actively provided for the following releases:

| Version | Supported          | Security Status                                      |
|---------|--------------------|------------------------------------------------------|
| 3.0.x   | :white_check_mark: | Active (Current production release with Room v3 & SSF) |
| 2.1.x   | :white_check_mark: | Critical security patches only                       |
| < 2.0.0 | :x:                | Deprecated — upgrade required                        |

---

## 2. Reporting a Vulnerability

We treat all security vulnerability reports with the highest priority and follow coordinated vulnerability disclosure.

### Responsible Disclosure Process:
1. **Email Reports:** Please submit details to `security@championshub.internal` or via our secure portal.
2. **Include Key Information:**
   - Detailed description of the potential vulnerability or exploit vector.
   - Exact steps to reproduce (PoC, payload, or affected device environment).
   - Component affected (e.g., Room database access, user profile state, networking, or ProGuard obfuscation).
   - Device OS and build versions tested.
3. **Response SLAs:**
   - **Initial acknowledgement:** Within 24 hours.
   - **Triage & severity assessment:** Within 72 hours.
   - **Remediation & patch deployment:** Within 7 to 14 business days (depending on CVSS score).

> **Note:** Please refrain from publicly disclosing vulnerabilities before an official security patch has been published.

---

## 3. Data Protection & On-Device Security

### 3.1 Local Room Persistence Security
- **Strict Typing & Sanitization:** All database operations utilize Room DAOs with parameterized SQL queries to completely mitigate SQL injection vectors.
- **Offline Integrity:** User profile, challenge milestones, submissions, and live tournament players are protected by schema migration validation (`MIGRATION_2_3`) with hash checksum verification.
- **Internal Storage Sandboxing:** Database files (`champions_database.db`) reside strictly within internal application sandboxed storage (`/data/data/com.example/databases/`), inaccessible to other applications without root privilege.

### 3.2 Secret Management & API Protection
- **No Hardcoded Keys:** Sensitive credentials, tokens, and backend keys are strictly forbidden from being checked into Git source control.
- **AI Studio Secrets Panel:** Keys are injected dynamically at compile time via Android `BuildConfig` and environment variables.
- **Zero Sensitive Logging in Production:** Release builds automatically strip verbose debug logs (`Log.d`, `Log.v`) via ProGuard rules:
  ```proguard
  -assumenosideeffects class android.util.Log {
      public static boolean isLoggable(java.lang.String, int);
      public static int v(...);
      public static int d(...);
  }
  ```

---

## 4. Network & Transport Layer Security (TLS)

- **Strict HTTPS Enforcement:** All outgoing network requests require TLS 1.3 or TLS 1.2 minimum. Plaintext HTTP traffic (`cleartextTrafficPermitted`) is strictly disabled in release builds.
- **Certificate Pinning Readiness:** Public key pinning hashes can be configured via Android `network_security_config.xml` for zero-trust API communication.
- **Zero-Permission Media Selection:** Champions Hub uses zero-permission system contracts (`ActivityResultContracts.PickVisualMedia`) rather than requesting legacy broad storage permissions (`READ_EXTERNAL_STORAGE`).

---

## 5. Binary Protection & Anti-Tampering

- **R8 / ProGuard Code Minification & Obfuscation:** Release APKs and AABs are processed with aggressive class, method, and package obfuscation (`-repackageclasses ''`) to prevent reverse engineering and decompilation.
- **Stack Trace De-obfuscation (`SourceFile` Preservation):** Line number tables are kept for diagnostic retrace analysis without exposing internal source file path hierarchies.
- **Play App Signing:** Release artifacts are cryptographically signed using Google Play App Signing key infrastructure with SHA-256 certificate validation.
