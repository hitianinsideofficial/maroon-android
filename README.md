# Maroon — HITian Inside Management App

**Maroon** is the official internal operations Android application for **HITian Inside** (`hitianinside.in`), built with **Kotlin**, **Jetpack Compose**, and **Firebase**.

> *"Somewhere between Better and the Best!"*

---

## Key Features

### Authentication & Onboarding
- **Email/Password & Google Sign-In:** Integrated with Firebase Authentication and Android Credential Manager (`google-services.json`).
- **Complete Club Profile:** New Google Sign-In members set their display name, hierarchy role (`Member`, `Domain Senior`, `Team & Domain Lead`), and domain or lead position, with automatic Gmail profile photo sync.
- **Draggable Auth Sheet:** Smooth, 1:1 finger-tracked bottom sheet with snap lock points and custom Maroon-themed dropdowns.

### Tasks & Workflows
- **Task Types:** Create **Event Coverage**, **Social Media Post**, or **Others** tasks with custom Maroon date & time pickers (past dates disabled).
- **Multi-Member Domain Assignment:** Assign multiple members from the same or different domains (`PH`, `VE`, `GD`, `PR`, `CW`, `Dev`) via slot-based avatars.
- **Member-Based Submissions & Stepper:** Assigned members mark their work as submitted; the vertical workflow stepper (`Task Created` → `In Progress / Submissions` → `Review & Posted`) advances automatically.
- **Edit Task Details:** Update title, organising body, venue, date, and time directly from the Task Detail top bar.

### Polls & Ideas
- **Polls:** Active & Past poll tabs, optional expiry presets (`No Expiry`, `24h`, `3d`, `7d`), creator `End Poll` termination, custom animated Maroon/Gold checkbox, uncheck/switch vote support, and tap-to-view voter breakdown.
- **Ideas & Discussions:** Create idea topics with a `+` FAB, mark topics as done (auto-removing from Dashboard), and upvote/downvote submitted ideas to rank them live.

### Leave Applications
- **Apply & Track:** Submit leave requests with custom status badges (`Approved`, `Rejected`, `Pending`) and reviewer attribution (`Approved by <Name>`).
- **Approvals & Records:** Leads, Domain Seniors, and Developers/Admins see **Pending Leave Approvals** and **Active Leaves** on the Dashboard, plus **All Leaves Applied** in the Leave Application page.

### Account, Team & Admin Console
- **Team Directory:** Role-based avatar outlines (Gold for Team & Domain Leads, Maroon for Domain Seniors) and Lead Position display.
- **Account & Profile:** Edit profile details (name, role, domain/position), upload & crop profile photos (ImageKit), set/change account password, and sign out from the top bar.
- **Admin Console:** Manage Members, Meetings, Tasks, Polls, Leave Applications, Ideas, and **Version Control** (`app_config/version`) with an in-app **Update Now** prompt for WhatsApp APK distribution.

---

## Tech Stack
- **UI:** Jetpack Compose, Material 3, Coil (`AsyncImage`)
- **Architecture:** Layered (`ui` → `domain` → `data`), `ClubViewModel` with `StateFlow`
- **Backend:** Firebase Authentication, Cloud Firestore (`firestore.rules`), ImageKit
- **Build & Test:** Gradle Kotlin DSL, JUnit (`.\gradlew.bat testDebugUnitTest`)

---

## Setup & Build
1. Place your `google-services.json` in `app/`.
2. Publish `firestore.rules` in **Firebase Console → Firestore Database → Rules**.
3. Run unit tests:
   ```powershell
   .\gradlew.bat testDebugUnitTest
   ```
4. Build APK:
   ```powershell
   .\gradlew.bat assembleDebug
   # or
   .\gradlew.bat assembleRelease
   ```
