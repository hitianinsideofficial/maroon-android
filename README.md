# Maroon — HITian Inside Internal Management App

Hey there, future developer! 👋  
Welcome to **Maroon**, the internal Android management app for **HITian Inside** (`hitianinside.in`).  
This is a **private, internal organisation app** (not an open-source project) built to help our club members, domain seniors, and leads manage tasks, meetings, leaves, polls, and ideas in one place.

---

## What This App Does
- **Auth & Onboarding:** Google Sign-In & Email/Password login, plus profile completion (name, domain, role, profile photo).
- **Tasks & Workflow:** Create tasks, assign multiple members across domains, track submissions, and review progress via the Workflow Checklist.
- **Meetings & Calendar:** Schedule club/domain meetings and view upcoming events.
- **Leaves:** Members apply for leave; Leads & Domain Seniors approve/reject them. Members on active leave are blocked from new task assignments.
- **Polls & Ideas:** Vote on active polls (with expiry/termination) and submit/upvote/downvote ideas in topic discussions.
- **Admin Console:** Manage users, roles, polls, leaves, ideas, and app version updates.

---

## Tech Stack
- **Language & UI:** Kotlin + Jetpack Compose (Material 3)
- **DI:** Koin (`app/src/main/java/com/hitianinside/app/di/AppModule.kt`)
- **Backend / Database:** Firebase Auth + Cloud Firestore + Cloud Messaging (FCM)
- **Media Storage:** ImageKit (for profile photos)
- **Push Notification Server:** Node.js (`notifications-server/`) hosted on **Vercel** + **cron-job.org** for deadline checks

---

## Local Setup (Important!)
Before building the app in Android Studio, make sure you have:

1. **`app/google-services.json`**  
   Download from Firebase Console (`hitian-inside-management-app`) and place it in `app/`.
2. **`local.properties`** (never commit this file)  
   Add your notification secret so `BuildConfig.NOTIFY_SECRET` compiles:
   ```properties
   NOTIFY_SECRET=your_vercel_notify_secret
   ```
3. **Release Keystore (`.jks`)**  
   Keep the release `.jks` keystore and its passwords safe offline. Never commit `.jks` files or service account JSON keys to GitHub.

To verify everything compiles from the terminal:
```powershell
.\gradlew.bat testDebugUnitTest
```

---

## Where Key Things Live
- `app/src/main/java/com/hitianinside/app/MaroonApp.kt` — App entry point, Koin & Coil setup.
- `app/src/main/java/com/hitianinside/app/data/remote/FirestoreClubRepository.kt` — All Firestore reads/writes and notification triggers.
- `app/src/main/java/com/hitianinside/app/ui/screens/DashboardScreen.kt` — Main dashboard, tasks, workflow checklist, leaves, and profile.
- `app/src/main/java/com/hitianinside/app/ui/screens/PollsAndIdeasPages.kt` — Polls, ideas, and animated poll checkboxes.
- `app/src/main/java/com/hitianinside/app/notifications/PushNotificationClient.kt` — Sends push requests to the Vercel server.
- `notifications-server/` — Vercel serverless functions (`/api/notify` and `/api/check-deadlines`).

---

## Push Notifications Setup
- **Vercel (`notifications-server/`):**
  - Root Directory: `notifications-server`
  - Env Vars: `FIREBASE_SERVICE_ACCOUNT` (Firebase Admin SDK JSON) and `NOTIFY_SECRET` (must match `local.properties`).
- **Deadline Cron (`cron-job.org`):**
  - Pings `GET https://maroon-android-notifications-server.vercel.app/api/check-deadlines` every 15 minutes to notify members with unsubmitted tasks whose deadline has passed.

---

## Releasing Updates
Since we distribute signed APKs directly to club members (e.g., via WhatsApp):
1. Build a signed release APK in Android Studio (`Build -> Generate Signed Bundle / APK`).
2. Update the latest version in Firestore (`app_config/version`) from the Admin Console so older APKs prompt members to update.

---

Take care of the codebase, keep secrets out of Git, and reach out to the previous dev/lead if you ever need Firebase or Vercel access. Good luck! 🚀
