package com.hitianinside.app.data.remote

import android.util.Base64
import com.hitianinside.app.domain.repository.MediaStorageGateway
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.DataOutputStream
import java.net.HttpURLConnection
import java.net.URL

class ImageKitStorageRepository : MediaStorageGateway {
    companion object {
        private const val UPLOAD_URL = "https://upload.imagekit.io/api/v1/files/upload"
        private const val PRIVATE_KEY = "" // Keep private key out of version control
    }

    override suspend fun uploadImage(imageBytes: ByteArray, fileName: String): Result<String> =
        withContext(Dispatchers.IO) {
            runCatching {
                val boundary = "----MaroonBoundary${System.currentTimeMillis()}"
                val conn = (URL(UPLOAD_URL).openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    doOutput = true
                    doInput = true
                    useCaches = false
                    val auth = Base64.encodeToString("$PRIVATE_KEY:".toByteArray(), Base64.NO_WRAP)
                    setRequestProperty("Authorization", "Basic $auth")
                    setRequestProperty("Accept-Encoding", "gzip, deflate")
                    setRequestProperty("Content-Type", "multipart/form-data; boundary=$boundary")
                }

                DataOutputStream(conn.outputStream).use { out ->
                    out.writeBytes("--$boundary\r\n")
                    out.writeBytes("Content-Disposition: form-data; name=\"fileName\"\r\n\r\n")
                    out.writeBytes("$fileName\r\n")

                    out.writeBytes("--$boundary\r\n")
                    out.writeBytes("Content-Disposition: form-data; name=\"folder\"\r\n\r\n")
                    out.writeBytes("/maroon_profiles\r\n")

                    out.writeBytes("--$boundary\r\n")
                    out.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"$fileName\"\r\n")
                    out.writeBytes("Content-Type: image/jpeg\r\n\r\n")
                    out.write(imageBytes)
                    out.writeBytes("\r\n--$boundary--\r\n")
                    out.flush()
                }

                val code = conn.responseCode
                val stream = if (code in 200..299) conn.inputStream else conn.errorStream
                val body = stream.bufferedReader().use { it.readText() }
                if (code !in 200..299) {
                    error("ImageKit upload failed ($code): $body")
                }
                JSONObject(body).getString("url")
            }
        }
}
