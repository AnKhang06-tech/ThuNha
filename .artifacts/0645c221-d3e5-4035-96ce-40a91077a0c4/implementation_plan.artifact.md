# Implementation Plan - Organize Customer App Code into `ui.customer` Package

Reorganize the customer-facing Kotlin files from the root package `com.example.baitapcuoiky` into a clean, structured package `com.example.baitapcuoiky.ui.customer` (mirroring the clean organization of `ui.admin`).

## User Review Required

> [!IMPORTANT]
> - **Package Reorganization**: We will move customer activities and fragments (`WelcomeActivity`, `LoginActivity`, `RegisterActivity`, `HomeActivity`, `ProfileSetupActivity`, `HomeFragment`, `FoodItem`, `OptionCards`, `PlaceholderFragment`) into `com.example.baitapcuoiky.ui.customer`.
> - **Manifest Update**: Update `AndroidManifest.xml` with fully qualified class names for customer activities (`.ui.customer.WelcomeActivity`, etc.).

## Proposed Changes

### [Package & Source Structure]
- Create directory `app/src/main/java/com/example/baitapcuoiky/ui/customer/`.
- Move customer `.kt` files to `ui.customer/` and update package declaration to `package com.example.baitapcuoiky.ui.customer`.
- Update imports across project files.

### [Manifest]
- Update activity paths in `AndroidManifest.xml`.

## Verification Plan

### Automated Tests
- Gradle build (`app:assembleDebug`) to ensure zero compilation errors.
