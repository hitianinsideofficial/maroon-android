package com.hitianinside.app.ui.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import java.io.ByteArrayOutputStream
import com.hitianinside.app.R
import com.hitianinside.app.data.model.ClubDomain
import com.hitianinside.app.data.model.ClubEvent
import com.hitianinside.app.data.model.ClubTask
import com.hitianinside.app.data.model.ClubUser
import com.hitianinside.app.data.model.WorkflowStage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SubPageScaffold(
    title: String,
    onBack: () -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        containerColor = Color(0xFFFAF6F4),
        topBar = {
            Column {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFFFAF6F4),
                        titleContentColor = Color(0xFF1A1112)
                    ),
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                    title = {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                )
                HorizontalDivider(color = Color(0xFFEAE0DC), thickness = 1.dp)
            }
        },
        content = content
    )
}

@Composable
fun AccountPage(
    currentUser: ClubUser,
    tasks: List<ClubTask>,
    events: List<ClubEvent>,
    onBack: () -> Unit,
    onNavigateToTasks: () -> Unit,
    onNavigateToMeetings: () -> Unit,
    onUploadProfilePhoto: (ByteArray, String, (Boolean) -> Unit) -> Unit,
    onSignOut: () -> Unit
) {
    val context = LocalContext.current
    var isUploading by remember { mutableStateOf(false) }
    var uploadStatus by remember { mutableStateOf<String?>(null) }
    var pendingCropBitmap by remember { mutableStateOf<Bitmap?>(null) }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openInputStream(uri)?.use { stream ->
                    BitmapFactory.decodeStream(stream)
                }
            }.getOrNull()?.let { bmp ->
                pendingCropBitmap = bmp
            }
        }
    }
    val initials = currentUser.name
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercase() }
        .ifBlank { "M" }

    val roleLabel = if (currentUser.isSuperAdmin()) "Developer" else currentUser.hierarchyEnum().displayName
    val myTaskCount = tasks.count { currentUser.uid in it.domainAssignees.keys }
    val upcomingMeetings = events.count { !it.isCompleted }

    SubPageScaffold(title = "Account", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(Color(0xFF8B0000), Color(0xFF5C0000))
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(92.dp)
                                    .clickable(enabled = !isUploading) { imagePicker.launch("image/*") }
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.2f),
                                    border = BorderStroke(2.5.dp, Color(0xFFFFF8F6)),
                                    shadowElevation = 4.dp,
                                    modifier = Modifier
                                        .size(86.dp)
                                        .align(Alignment.Center)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        if (currentUser.photoUrl.isNotBlank()) {
                                            AsyncImage(
                                                model = currentUser.photoUrl,
                                                contentDescription = currentUser.name,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .clip(CircleShape)
                                            )
                                        } else {
                                            Text(
                                                text = initials,
                                                style = MaterialTheme.typography.headlineMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                        }
                                        if (isUploading) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .background(Color.Black.copy(alpha = 0.45f)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                CircularProgressIndicator(
                                                    color = Color.White,
                                                    strokeWidth = 2.5.dp,
                                                    modifier = Modifier.size(26.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                                Surface(
                                    onClick = { if (!isUploading) imagePicker.launch("image/*") },
                                    shape = CircleShape,
                                    color = Color.White,
                                    border = BorderStroke(1.5.dp, Color(0xFF801313)),
                                    shadowElevation = 3.dp,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .align(Alignment.BottomEnd)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Edit,
                                            contentDescription = "Edit Profile Photo",
                                            tint = Color(0xFF801313),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                            if (uploadStatus != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = uploadStatus.orEmpty(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFF7EAE4)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = currentUser.name,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color.White.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = "$roleLabel • ${currentUser.domainEnum().displayName}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFFF7EAE4),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "Profile Details",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1112)
                        )
                        ProfileInfoRow(Icons.Rounded.Email, "Email", currentUser.email)
                        HorizontalDivider(color = Color(0xFFF0E8E4))
                        ProfileInfoRow(Icons.Rounded.Groups, "Domain", currentUser.domainEnum().displayName)
                        HorizontalDivider(color = Color(0xFFF0E8E4))
                        ProfileInfoRow(Icons.Rounded.Badge, "Access Role", roleLabel)
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatMiniCard(
                        label = "My Tasks",
                        value = "$myTaskCount",
                        icon = Icons.Rounded.TaskAlt,
                        onClick = onNavigateToTasks,
                        modifier = Modifier.weight(1f)
                    )
                    StatMiniCard(
                        label = "Upcoming Meetings",
                        value = "$upcomingMeetings",
                        icon = Icons.Rounded.Event,
                        onClick = onNavigateToMeetings,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                OutlinedButton(
                    onClick = onSignOut,
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color(0xFFFCEAEA),
                        contentColor = Color(0xFF801313)
                    ),
                    border = BorderStroke(1.dp, Color(0xFFE8C5C5)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ExitToApp, contentDescription = null)
                    Spacer(modifier = Modifier.size(8.dp))
                    Text("Sign Out", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }

    pendingCropBitmap?.let { bitmap ->
        CropPhotoDialog(
            bitmap = bitmap,
            onDismiss = { pendingCropBitmap = null },
            onSave = { croppedBytes ->
                pendingCropBitmap = null
                isUploading = true
                uploadStatus = null
                onUploadProfilePhoto(croppedBytes, "profile_${currentUser.uid}.jpg") { ok ->
                    isUploading = false
                    uploadStatus = if (ok) "Profile photo updated!" else "Upload failed. Try again."
                }
            }
        )
    }
}

@Composable
fun SettingsPage(onBack: () -> Unit) {
    var taskNotifs by remember { mutableStateOf(true) }
    var meetingNotifs by remember { mutableStateOf(true) }
    var workflowNotifs by remember { mutableStateOf(true) }

    SubPageScaffold(title = "Settings", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Notifications, contentDescription = null, tint = Color(0xFF7F0000))
                            Text(
                                text = "Notifications",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        SettingSwitchRow("Task Assignments", "Notify when you are assigned to a task", taskNotifs) {
                            taskNotifs = it
                        }
                        HorizontalDivider(color = Color(0xFFF0E8E4))
                        SettingSwitchRow("Meeting Reminders", "24-hour and 1-hour meeting alerts", meetingNotifs) {
                            meetingNotifs = it
                        }
                        HorizontalDivider(color = Color(0xFFF0E8E4))
                        SettingSwitchRow("Workflow Updates", "Notify when stage moves to Verification/Done", workflowNotifs) {
                            workflowNotifs = it
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("Appearance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            text = "Maroon & Warm Ivory (Default Club Theme)",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF5C4A4D)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PrivacyPolicyPage(onBack: () -> Unit) {
    val sections = listOf(
        "1. Internal Club Scope" to
            "Maroon is a private, internal operations application built exclusively for members of Hitian Inside. It is not intended for public distribution, commercial use, advertising, or third-party tracking. Access is restricted to verified club members across our media domains.",
        "2. Information We Collect" to
            "• Account & Profile Data: Full name, club/Google email address, assigned domain (Photographer, Video Editor, Graphic Designer, PR Manager, Content Writer, Web/App Developer), and hierarchy role.\n" +
            "• Profile Photos: Optional cropped 1:1 profile pictures uploaded by you.\n" +
            "• Operational & Workflow Data: Created tasks, event/post schedules, domain assignments, work submission timestamps, meeting agendas/links/venues, and leave applications.\n" +
            "• Device Preferences: Local session preferences (such as 'Remember this device') stored on your device via Android SharedPreferences.",
        "3. How We Use Your Data" to
            "Your information is used strictly to:\n" +
            "• Authenticate your identity and enforce role-based access control (RBAC).\n" +
            "• Coordinate event coverage, social media post deadlines, and domain-wise worksheets.\n" +
            "• Display team rosters, stacked task avatars, and meeting countdowns to fellow signed-in club members.\n" +
            "• Record task submission progress and leave requests.",
        "4. Third-Party Infrastructure" to
            "Maroon relies on trusted infrastructure providers to operate:\n" +
            "• Google Firebase Authentication: Manages email/password credentials and Google Sign-In tokens.\n" +
            "• Google Cloud Firestore: Stores user profiles, tasks, meetings, and leave applications in real time.\n" +
            "• ImageKit.io: Hosts cropped profile photos uploaded from your device and serves them securely over HTTPS.\n" +
            "• Google Credential Manager: Facilitates native one-tap Google Sign-In on Android.",
        "5. Security & Access Controls" to
            "• All network communication with Firebase and ImageKit is encrypted in transit using HTTPS/TLS.\n" +
            "• Passwords are never stored in plain text or accessible to club admins; they are managed directly by Firebase Auth.\n" +
            "• Cloud Firestore Security Rules block all unauthenticated reads and writes. Only signed-in Hitian Inside members can view club data, and profile writes are restricted to the account owner.\n" +
            "• Administrative deletion of members, meetings, or tasks is restricted to Team & Domain Leads and Developers.",
        "6. Data Retention & Deletion" to
            "Your profile and activity records remain stored while you are an active member of Hitian Inside. When a member leaves the club or requests removal, a Team & Domain Lead or Developer can delete their roster entry from the Admin Console and revoke their Firebase Auth account.",
        "7. Your Rights & Contact" to
            "You may update your profile photo at any time from the Account screen or sign out and disable 'Remember this device' on shared devices. For data corrections, domain changes, or full account deletion requests, please contact your Team & Domain Lead or the app developer at jcsyan7@gmail.com."
    )

    SubPageScaffold(title = "Privacy Policy", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFCEAEA)),
                    border = BorderStroke(1.dp, Color(0xFFF5D0D0))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Maroon — Hitian Inside",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF801313)
                        )
                        Text(
                            text = "Effective Date: December 17, 2026 • Internal Club Policy",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF5C4A4D)
                        )
                    }
                }
            }

            items(sections) { (heading, body) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Security,
                                contentDescription = null,
                                tint = Color(0xFF801313),
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = heading,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A1112)
                            )
                        }
                        Text(
                            text = body,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF5C4A4D),
                            lineHeight = androidx.compose.ui.unit.TextUnit(20f, androidx.compose.ui.unit.TextUnitType.Sp)
                        )
                    }
                }
            }
        }
    }
}

private enum class AdminSubPage {
    HOME, MEMBERS, MEETINGS, TASKS
}

@Composable
fun AdminConsolePage(
    currentUserUid: String,
    users: List<ClubUser>,
    events: List<ClubEvent>,
    tasks: List<ClubTask>,
    onDeleteUser: (String) -> Unit,
    onDeleteEvent: (String) -> Unit,
    onDeleteTask: (String) -> Unit,
    onBack: () -> Unit
) {
    var subPage by remember { mutableStateOf(AdminSubPage.HOME) }

    BackHandler(enabled = subPage != AdminSubPage.HOME) {
        subPage = AdminSubPage.HOME
    }

    when (subPage) {
        AdminSubPage.MEMBERS -> {
            AdminMembersPage(
                currentUserUid = currentUserUid,
                users = users,
                onDeleteUser = onDeleteUser,
                onBack = { subPage = AdminSubPage.HOME }
            )
            return
        }
        AdminSubPage.MEETINGS -> {
            AdminMeetingsPage(
                events = events,
                onDeleteEvent = onDeleteEvent,
                onBack = { subPage = AdminSubPage.HOME }
            )
            return
        }
        AdminSubPage.TASKS -> {
            AdminTasksPage(
                tasks = tasks,
                onDeleteTask = onDeleteTask,
                onBack = { subPage = AdminSubPage.HOME }
            )
            return
        }
        AdminSubPage.HOME -> Unit
    }

    val activeTasks = tasks.count { it.workflowStageEnum() != WorkflowStage.POSTED }
    val completedTasks = tasks.count { it.workflowStageEnum() == WorkflowStage.POSTED }
    val upcomingMeetings = events.count { !it.isCompleted }

    SubPageScaffold(title = "Admin Console", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatMiniCard("Total Members", "${users.size}", Modifier.weight(1f))
                    StatMiniCard("Upcoming Meets", "$upcomingMeetings", Modifier.weight(1f))
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatMiniCard("Active Tasks", "$activeTasks", Modifier.weight(1f))
                    StatMiniCard("Completed Tasks", "$completedTasks", Modifier.weight(1f))
                }
            }

            item {
                Text(
                    text = "Management",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            item {
                AdminActionCard(
                    icon = Icons.Rounded.Groups,
                    title = "Manage Members",
                    subtitle = "${users.size} registered club member(s) • View & delete",
                    onClick = { subPage = AdminSubPage.MEMBERS }
                )
            }
            item {
                AdminActionCard(
                    icon = Icons.Rounded.Event,
                    title = "Manage Meetings",
                    subtitle = "${events.size} total meeting(s) • View & delete",
                    onClick = { subPage = AdminSubPage.MEETINGS }
                )
            }
            item {
                AdminActionCard(
                    icon = Icons.Rounded.TaskAlt,
                    title = "Manage Tasks",
                    subtitle = "${tasks.size} total task(s) • View & delete",
                    onClick = { subPage = AdminSubPage.TASKS }
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null, tint = Color(0xFF7F0000))
                            Text(
                                text = "Domain Breakdown",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        ClubDomain.entries.forEach { domain ->
                            val count = users.count { it.domainEnum() == domain }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(domain.displayName, style = MaterialTheme.typography.bodySmall, color = Color(0xFF1A1112))
                                Text("$count", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = Color(0xFF7F0000))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminActionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFF5ECE8),
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = Color(0xFF7F0000))
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = Color(0xFF1A1112))
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color(0xFF5C4A4D))
            }
            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = Color(0xFF9E8A8C))
        }
    }
}

@Composable
private fun AdminMembersPage(
    currentUserUid: String,
    users: List<ClubUser>,
    onDeleteUser: (String) -> Unit,
    onBack: () -> Unit
) {
    var userToDelete by remember { mutableStateOf<ClubUser?>(null) }

    SubPageScaffold(title = "Manage Members", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(users, key = { it.uid }) { user ->
                val roleLabel = if (user.isSuperAdmin()) "Developer" else user.hierarchyEnum().displayName
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(user.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                text = "${user.domainEnum().displayName} • $roleLabel",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF7F0000)
                            )
                            Text(user.email, style = MaterialTheme.typography.labelSmall, color = Color(0xFF5C4A4D))
                        }
                        if (user.uid != currentUserUid) {
                            IconButton(onClick = { userToDelete = user }) {
                                Icon(Icons.Rounded.Delete, contentDescription = "Delete Member", tint = Color(0xFFB42318))
                            }
                        }
                    }
                }
            }
        }
    }

    userToDelete?.let { user ->
        AlertDialog(
            onDismissRequest = { userToDelete = null },
            title = { Text("Delete Member") },
            text = { Text("Remove ${user.name} from the club roster?") },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteUser(user.uid)
                        userToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB42318))
                ) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { userToDelete = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun AdminMeetingsPage(
    events: List<ClubEvent>,
    onDeleteEvent: (String) -> Unit,
    onBack: () -> Unit
) {
    var eventToDelete by remember { mutableStateOf<ClubEvent?>(null) }

    SubPageScaffold(title = "Manage Meetings", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(events, key = { it.id }) { event ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(event.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                text = "${event.meetingTypeEnum().displayName} • ${event.eventDate} ${event.eventTime}".trim(),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF7F0000)
                            )
                            Text(
                                text = if (event.isCompleted) "Status: Done" else "Status: Upcoming",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF5C4A4D)
                            )
                        }
                        IconButton(onClick = { eventToDelete = event }) {
                            Icon(Icons.Rounded.Delete, contentDescription = "Delete Meeting", tint = Color(0xFFB42318))
                        }
                    }
                }
            }
        }
    }

    eventToDelete?.let { event ->
        AlertDialog(
            onDismissRequest = { eventToDelete = null },
            title = { Text("Delete Meeting") },
            text = { Text("Delete \"${event.title}\" permanently?") },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteEvent(event.id)
                        eventToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB42318))
                ) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { eventToDelete = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun AdminTasksPage(
    tasks: List<ClubTask>,
    onDeleteTask: (String) -> Unit,
    onBack: () -> Unit
) {
    var taskToDelete by remember { mutableStateOf<ClubTask?>(null) }

    SubPageScaffold(title = "Manage Tasks", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(tasks, key = { it.id }) { task ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(task.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(
                                text = "${task.categoryEnum().displayName} • ${task.workflowStageEnum().displayName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF7F0000)
                            )
                            Text(
                                text = "Date: ${task.eventDate.ifBlank { "TBD" }}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF5C4A4D)
                            )
                        }
                        IconButton(onClick = { taskToDelete = task }) {
                            Icon(Icons.Rounded.Delete, contentDescription = "Delete Task", tint = Color(0xFFB42318))
                        }
                    }
                }
            }
        }
    }

    taskToDelete?.let { task ->
        AlertDialog(
            onDismissRequest = { taskToDelete = null },
            title = { Text("Delete Task") },
            text = { Text("Delete \"${task.title}\" permanently?") },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteTask(task.id)
                        taskToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB42318))
                ) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { taskToDelete = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
fun AboutAppPage(onBack: () -> Unit) {
    SubPageScaffold(title = "About Maroon", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = R.drawable.club_logo),
                        contentDescription = "Maroon Logo",
                        modifier = Modifier.size(88.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Maroon",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF7F0000)
                    )
                    Text(
                        text = "Version 1.0.0",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF5C4A4D)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "\"Somewhere between Better and the Best!\"",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF1A1112)
                    )
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.VerifiedUser, contentDescription = null, tint = Color(0xFF7F0000))
                            Text(
                                text = "Hitian Inside Media Club",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Internal workflow and event coordination app built for Hitian Inside's media teams: Photographers, Video Editors, Graphic Designers, PR Managers, Content Writers, and Web/App Developers.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF5C4A4D)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileInfoRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xFFFCEAEA),
            modifier = Modifier.size(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = Color(0xFF801313), modifier = Modifier.size(18.dp))
            }
        }
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color(0xFF8C7A7C))
            Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, color = Color(0xFF1A1112))
        }
    }
}

@Composable
private fun StatMiniCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = if (onClick != null) modifier.clickable { onClick() } else modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF801313)
                )
                if (icon != null) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFFCEAEA),
                        modifier = Modifier.size(30.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(icon, contentDescription = null, tint = Color(0xFF801313), modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF5C4A4D)
            )
        }
    }
}

@Composable
private fun CropPhotoDialog(
    bitmap: Bitmap,
    onDismiss: () -> Unit,
    onSave: (ByteArray) -> Unit
) {
    var scale by remember { mutableStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    var boxSize by remember { mutableStateOf(IntSize.Zero) }
    val imageBitmap = remember(bitmap) { bitmap.asImageBitmap() }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF140B0D))
                .navigationBarsPadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Crop Profile Photo",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 12.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clipToBounds()
                    .background(Color.Black)
                    .onSizeChanged { boxSize = it }
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            val newScale = (scale * zoom).coerceIn(1f, 5f)
                            scale = newScale
                            val maxOffset = (boxSize.width * (newScale - 1f)) / 2f
                            offset = Offset(
                                x = (offset.x + pan.x).coerceIn(-maxOffset, maxOffset),
                                y = (offset.y + pan.y).coerceIn(-maxOffset, maxOffset)
                            )
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    bitmap = imageBitmap,
                    contentDescription = "Crop preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer(
                            scaleX = scale,
                            scaleY = scale,
                            translationX = offset.x,
                            translationY = offset.y
                        )
                )
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val path = Path().apply {
                        fillType = PathFillType.EvenOdd
                        addRect(Rect(0f, 0f, size.width, size.height))
                        addOval(Rect(0f, 0f, size.width, size.height))
                    }
                    drawPath(path, color = Color.Black.copy(alpha = 0.55f))
                    drawCircle(
                        color = Color.White.copy(alpha = 0.85f),
                        radius = size.minDimension / 2f,
                        style = Stroke(width = 2.dp.toPx())
                    )
                    drawRect(
                        color = Color.White.copy(alpha = 0.45f),
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Cancel", color = Color.White, fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = {
                        val bytes = cropSquareBitmapToJpeg(bitmap, scale, offset, boxSize)
                        onSave(bytes)
                    },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF801313)),
                    modifier = Modifier
                        .weight(1.4f)
                        .height(48.dp)
                ) {
                    Text("Save Photo", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

private fun cropSquareBitmapToJpeg(
    source: Bitmap,
    scale: Float,
    offset: Offset,
    boxSize: IntSize
): ByteArray {
    val minSide = minOf(source.width, source.height)
    val cropSide = (minSide / scale).toInt().coerceIn(1, minSide)
    val viewSide = maxOf(boxSize.width, 1).toFloat()
    val shiftX = (-offset.x / viewSide) * (minSide / scale)
    val shiftY = (-offset.y / viewSide) * (minSide / scale)

    val centerX = source.width / 2f + shiftX
    val centerY = source.height / 2f + shiftY
    val left = (centerX - cropSide / 2f).toInt().coerceIn(0, source.width - cropSide)
    val top = (centerY - cropSide / 2f).toInt().coerceIn(0, source.height - cropSide)

    val cropped = Bitmap.createBitmap(source, left, top, cropSide, cropSide)
    val scaled = Bitmap.createScaledBitmap(cropped, 512, 512, true)
    val out = ByteArrayOutputStream()
    scaled.compress(Bitmap.CompressFormat.JPEG, 90, out)
    return out.toByteArray()
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color(0xFF5C4A4D))
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedTrackColor = Color(0xFF7F0000))
        )
    }
}
