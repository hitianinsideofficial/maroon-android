package com.hitianinside.app.notifications

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object PushNotificationClient {
    // TODO: Replace with your deployed Vercel URL (e.g. "https://maroon-notify.vercel.app")
    private const val BASE_URL = "https://YOUR_VERCEL_APP.vercel.app"
    private const val NOTIFY_SECRET = ""

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun notifyMeetingScheduled(title: String, dateText: String) {
        send(
            type = "meeting_scheduled",
            title = "New Meeting Scheduled",
            body = "$title • $dateText"
        )
    }

    fun notifyTaskAssigned(taskTitle: String, assigneeUids: List<String>) {
        if (assigneeUids.isEmpty()) return
        send(
            type = "task_assigned",
            title = "New Task Assigned",
            body = "You were assigned to: $taskTitle",
            targetUids = assigneeUids
        )
    }

    fun notifyLeaveApplied(applicantName: String) {
        send(
            type = "leave_applied",
            title = "New Leave Application",
            body = "$applicantName applied for leave",
            targetRoles = listOf("Team & Domain Lead", "Domain Senior", "Developer")
        )
    }

    private fun send(
        type: String,
        title: String,
        body: String,
        targetUids: List<String> = emptyList(),
        targetRoles: List<String> = emptyList()
    ) {
        if (BASE_URL.contains("YOUR_VERCEL_APP")) return

        scope.launch {
            try {
                val url = URL("$BASE_URL/api/notify")
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 5000
                    readTimeout = 5000
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json")
                    if (NOTIFY_SECRET.isNotBlank()) {
                        setRequestProperty("x-notify-secret", NOTIFY_SECRET)
                    }
                }

                val payload = JSONObject().apply {
                    put("type", type)
                    put("title", title)
                    put("body", body)
                    if (targetUids.isNotEmpty()) put("targetUids", JSONArray(targetUids))
                    if (targetRoles.isNotEmpty()) put("targetRoles", JSONArray(targetRoles))
                }

                OutputStreamWriter(conn.outputStream).use { it.write(payload.toString()) }
                val code = conn.responseCode
                conn.disconnect()
                Log.d("PushNotificationClient", "notify($type) -> HTTP $code")
            } catch (e: Exception) {
                Log.w("PushNotificationClient", "notify($type) failed: ${e.message}")
            }
        }
    }
}
