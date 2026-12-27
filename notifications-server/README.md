# Maroon Notifications Server (Vercel)

## Deploy to Vercel
1. Go to [vercel.com](https://vercel.com) -> **Add New Project** -> Import this repo (or deploy the `notifications-server` folder with `npx vercel`).
2. Set **Root Directory** to `notifications-server`.
3. Add Environment Variables in Vercel Project Settings:
   - `FIREBASE_SERVICE_ACCOUNT`: Paste the full JSON content of your Firebase Service Account key (Firebase Console -> Project Settings -> Service Accounts -> Generate new private key).
   - `NOTIFY_SECRET`: Any random secret string (e.g. `maroon_secret_123`).
4. Copy your deployed Vercel URL (e.g. `https://maroon-notify.vercel.app`) and update `PushNotificationClient.BASE_URL` and `NOTIFY_SECRET` in the Android app.
5. (Optional) Vercel Hobby plan runs the cron in `vercel.json` once a day. For 15-minute deadline checks, add a free cron at [cron-job.org](https://cron-job.org) pointing to `https://your-vercel-url.vercel.app/api/check-deadlines`.
