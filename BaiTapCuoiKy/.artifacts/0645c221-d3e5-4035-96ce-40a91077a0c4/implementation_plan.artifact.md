# Implementation Plan - Kitchen & Delivery Staff Interfaces, Role Login, and GitHub Push

Implement the Kitchen Staff ("Nhân viên bếp") and Delivery Staff ("Nhân viên giao hàng") interfaces with clean package structure (`ui.kitchen`, `ui.delivery`), update role-based login credentials, and push the project repository to GitHub branch `demo/admin`.

## User Review Required

> [!IMPORTANT]
> - **New Role Interfaces**:
    1. **Kitchen Staff (`ui.kitchen`)**: `KitchenActivity.kt` and `activity_kitchen.xml` for viewing pending kitchen orders and updating cooking status.
    2. **Delivery Staff (`ui.delivery`)**: `DeliveryActivity.kt` and `activity_delivery.xml` for viewing assigned deliveries and marking orders delivered.
- **Updated Login (`LoginActivity.kt`)**:
    - Admin: `ankhang123@gmail.com` / `ankhang123` -> `AdminDashboardActivity`
    - Kitchen: `Chef01` / `chef123` -> `KitchenActivity`
    - Delivery: `Shipper01` / `shipper123` -> `DeliveryActivity`
    - Customer: `minhnhat123@gmail.com` / `minhnhat123` -> `MainActivity` (Customer 4-tab Home)
- **GitHub Repository**: Configure git remote `https://github.com/AnKhang06-tech/ThuNha.git`, commit changes, create branch `demo/admin`, and push.

## Proposed Changes

### [New Role Activities & Layouts]
#### [NEW] Kitchen Staff (`ui.kitchen`)
- `activity_kitchen.xml`: Layout with kitchen orders list and "Bắt đầu nấu" / "Hoàn thành" actions.
- `KitchenActivity.kt`: Kitchen staff activity.

#### [NEW] Delivery Staff (`ui.delivery`)
- `activity_delivery.xml`: Layout with assigned deliveries list and "Đang giao" / "Đã giao" actions.
- `DeliveryActivity.kt`: Delivery staff activity.

### [Login & Manifest]
- Update `LoginActivity.kt` with Chef and Shipper role credentials.
- Register `KitchenActivity` and `DeliveryActivity` in `AndroidManifest.xml`.

### [Git Integration]
- Add remote `https://github.com/AnKhang06-tech/ThuNha.git`.
- Commit changes and push to branch `demo/admin`.

## Verification Plan

### Automated Tests
- Gradle build (`app:assembleDebug`) to ensure zero compilation errors.
