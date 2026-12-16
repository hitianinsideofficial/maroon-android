# Maroon — Hitian Inside Management App

> *"Somewhere between Better and the Best!"*

**Maroon** is an internal Android management application built for **Hitian Inside**, a student media club. It coordinates event coverage, social media post production, meetings, leave applications, and domain-wise workflows across the club's hierarchy and creative teams.

---

## Features

### Authentication & Onboarding
- **Splash / Loading Screen**: Verifies saved device preferences, Firebase Auth session, and Firestore profile before routing.
- **Email & Password + Google Sign-In**: Powered by Firebase Authentication and Android Credential Manager.
- **Remember This Device**: Optional session persistence on sign-in.
- **Internal Profile Setup**: New Google sign-ins complete their **Full Name**, **Domain / Team**, and **Member Hierarchy** before entering the app.
- **Profile Photo Upload & Cropping**: Built-in **1:1 square with enclosed circular mask** cropper (pinch-to-zoom & drag-to-pan) backed by **ImageKit** and **Coil**.

### Role-Based Access Control (RBAC)
- **Hierarchy Levels**: `Member`, `Domain Senior`, `Team & Domain Lead` (plus `Developer` access).
- **6 Media Club Domains**:
  - `Photographer` (`PH`)
  - `Video Editor` (`VE`)
  - `Graphic Designer` (`GD`)
  - `Public Relation Manager` (`PR`)
  - `Content Writer` (`CW`)
  - `Web/App Developer` (`DEV`)

### Core Navigation
1. **Dashboard**: Maroon gradient hero card with role pill, tappable stat chips (**Active Tasks**, **Upcoming Meetings**), **My Tasks** preview, and chronologically sorted **Upcoming Meetings** with relative countdowns (`In 6h 14m` / `LIVE`).
2. **Tasks**:
   - Create **Event** tasks (Name, Date, Time, Venue, Organising Body) or **Social Media Post** tasks (Name, Post Date, auto-calculated **Deadline 1 day prior**).
   - Search and filter (`All`, `Active`, `Completed`).
   - Stacked overlapping member avatars (prioritizing PR Manager) and workflow progress bars.
   - **Task Detail Page**: Slot-based domain assignment using custom SVG domain icons, per-member `Submitted` / `Pending` badges, contextual **Submit My Work** button, and a **Workflow Progress** vertical timeline stepper.
3. **Calendar**: Interactive monthly calendar with Maroon dot indicators for scheduled **Post** tasks and date filtering.
4. **More Hub**:
   - **Meetings**: Online/Offline meeting scheduler with Link/Venue, 24-hour countdowns, **Mark Done** support, and `Upcoming` / `Past` / `All` filters.
   - **Team**: Clean member directory with avatars, role badges, domain icons, and tappable member info bottom sheets.
   - **Leave Application**: Submit leave requests with From/To date pickers and reason, synced to Firestore.
   - **Work Sheet**: Domain-wise task tracking and completion counts.
5. **Overflow Menu & Admin Console**:
   - **Account**, **Settings**, **Privacy Policy**, **About App**, and **Admin Console** (for Leads/Developers) with dedicated sub-pages to view and delete Members, Meetings, and Tasks.

---

## Tech Stack

- **Language**: Kotlin 2.0
- **UI**: Jetpack Compose + Material 3
- **Backend**: Firebase Authentication, Cloud Firestore
- **Image Hosting & Loading**: ImageKit + Coil Compose
- **Google Sign-In**: Android Credential Manager (`androidx.credentials`, `googleid`)

---

## Project Structure

```text
app/src/main/java/com/hitianinside/app/
├── MainActivity.kt                  # Entry point, splash screen & auth routing
├── data/
│   ├── model/ClubModels.kt          # Domains, Hierarchy, Tasks, Events, Leaves
│   └── repository/
│       ├── AuthRepository.kt        # Email/Password & Google Sign-In
│       ├── ClubRepository.kt        # Real-time Firestore listeners & CRUD
│       └── ImageKitUploader.kt      # Profile photo upload helper
└── ui/
    ├── ClubViewModel.kt             # StateFlows & business logic
    ├── theme/Theme.kt               # Maroon & Warm Ivory Material 3 theme
    └── screens/
        ├── AuthScreens.kt           # Login, Register & Google profile setup
        ├── DashboardScreen.kt       # Main scaffold, tabs, TaskDetailPage & Team
        ├── CreateSheets.kt          # ModalBottomSheets for Tasks & Meetings
        └── MorePages.kt             # Account (+ cropper), Settings, Admin, About
```

---

## Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/hitianinsideofficial/maroon-android.git
   ```
2. Open the project in **Android Studio**.
3. Ensure `app/google-services.json` is configured for package `com.hitianinside.management` with **Email/Password** and **Google** enabled in Firebase Authentication, plus **Cloud Firestore** rules published.
4. Sync Gradle and click **Run**.
