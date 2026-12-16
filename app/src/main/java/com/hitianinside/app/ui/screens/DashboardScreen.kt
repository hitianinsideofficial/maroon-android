package com.hitianinside.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.EventNote
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.hitianinside.app.R
import com.hitianinside.app.data.model.ClubDomain
import com.hitianinside.app.data.model.ClubEvent
import com.hitianinside.app.data.model.ClubTask
import com.hitianinside.app.data.model.ClubUser
import com.hitianinside.app.data.model.HierarchyLevel
import com.hitianinside.app.data.model.LeaveApplication
import com.hitianinside.app.data.model.MeetingType
import com.hitianinside.app.data.model.TaskCategory
import com.hitianinside.app.data.model.TaskStatus
import com.hitianinside.app.data.model.WorkflowStage

private enum class MoreDialogType {
    ACCOUNT, SETTINGS, PRIVACY_POLICY, ABOUT_APP, ADMIN_CONSOLE
}

private enum class MoreSubSection {
    NONE, MEETINGS, TEAM, LEAVE_APPLICATION, WORK_SHEET
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    currentUser: ClubUser,
    users: List<ClubUser>,
    events: List<ClubEvent>,
    tasks: List<ClubTask>,
    leaves: List<LeaveApplication>,
    onSignOut: () -> Unit,
    onCreateEvent: (String, String, MeetingType, String, String, String, String, List<String>) -> Unit,
    onCreateTask: (TaskCategory, String, String, String, String, String, String) -> Unit,
    onAssignMemberToTask: (ClubTask, ClubUser) -> Unit,
    onUnassignMemberFromTask: (ClubTask, String) -> Unit,
    onSubmitMyWork: (ClubTask) -> Unit,
    onMarkEventDone: (String) -> Unit,
    onDeleteUser: (String) -> Unit,
    onDeleteEvent: (String) -> Unit,
    onDeleteTask: (String) -> Unit,
    onSubmitLeave: (String, String, String) -> Unit,
    onUploadProfilePhoto: (ByteArray, String, (Boolean) -> Unit) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var moreSubSection by remember { mutableStateOf(MoreSubSection.NONE) }
    var showCreateEventDialog by remember { mutableStateOf(false) }
    var showCreateTaskDialog by remember { mutableStateOf(false) }
    var selectedTaskForDetail by remember { mutableStateOf<ClubTask?>(null) }
    var moreMenuExpanded by remember { mutableStateOf(false) }
    var activeMoreDialog by remember { mutableStateOf<MoreDialogType?>(null) }

    val hierarchy = currentUser.hierarchyEnum()
    val isAdmin = hierarchy == HierarchyLevel.TEAM_DOMAIN_LEAD || currentUser.isSuperAdmin()

    BackHandler(enabled = selectedTaskForDetail != null) {
        selectedTaskForDetail = null
    }
    BackHandler(enabled = selectedTaskForDetail == null && activeMoreDialog != null) {
        activeMoreDialog = null
    }
    BackHandler(enabled = selectedTaskForDetail == null && activeMoreDialog == null && selectedTab == 3 && moreSubSection != MoreSubSection.NONE) {
        moreSubSection = MoreSubSection.NONE
    }
    BackHandler(enabled = selectedTaskForDetail == null && activeMoreDialog == null && !(selectedTab == 3 && moreSubSection != MoreSubSection.NONE) && selectedTab != 0) {
        selectedTab = 0
    }

    selectedTaskForDetail?.let { task ->
        val latestTask = tasks.find { it.id == task.id } ?: task
        TaskDetailPage(
            task = latestTask,
            currentUserUid = currentUser.uid,
            users = users,
            onBack = { selectedTaskForDetail = null },
            onAssignMember = { member -> onAssignMemberToTask(latestTask, member) },
            onUnassignMember = { uid -> onUnassignMemberFromTask(latestTask, uid) },
            onSubmitMyWork = { onSubmitMyWork(latestTask) }
        )
        return
    }

    activeMoreDialog?.let { page ->
        when (page) {
            MoreDialogType.ACCOUNT -> AccountPage(
                currentUser = currentUser,
                tasks = tasks,
                events = events,
                onBack = { activeMoreDialog = null },
                onNavigateToTasks = {
                    activeMoreDialog = null
                    selectedTab = 1
                },
                onNavigateToMeetings = {
                    activeMoreDialog = null
                    selectedTab = 3
                    moreSubSection = MoreSubSection.MEETINGS
                },
                onUploadProfilePhoto = onUploadProfilePhoto,
                onSignOut = {
                    activeMoreDialog = null
                    onSignOut()
                }
            )
            MoreDialogType.SETTINGS -> SettingsPage(onBack = { activeMoreDialog = null })
            MoreDialogType.PRIVACY_POLICY -> PrivacyPolicyPage(onBack = { activeMoreDialog = null })
            MoreDialogType.ADMIN_CONSOLE -> AdminConsolePage(
                currentUserUid = currentUser.uid,
                users = users,
                events = events,
                tasks = tasks,
                onDeleteUser = onDeleteUser,
                onDeleteEvent = onDeleteEvent,
                onDeleteTask = onDeleteTask,
                onBack = { activeMoreDialog = null }
            )
            MoreDialogType.ABOUT_APP -> AboutAppPage(onBack = { activeMoreDialog = null })
        }
        return
    }

    val pageTitle = when (selectedTab) {
        0 -> "Dashboard"
        1 -> "Tasks"
        2 -> "Calendar"
        else -> when (moreSubSection) {
            MoreSubSection.NONE -> "More"
            MoreSubSection.MEETINGS -> "Meetings"
            MoreSubSection.TEAM -> "Team"
            MoreSubSection.LEAVE_APPLICATION -> "Leave Application"
            MoreSubSection.WORK_SHEET -> "Work Sheet"
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            Column {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground
                    ),
                    navigationIcon = {
                        if (selectedTab == 3 && moreSubSection != MoreSubSection.NONE) {
                            IconButton(onClick = { moreSubSection = MoreSubSection.NONE }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Back"
                                )
                            }
                        }
                    },
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (!(selectedTab == 3 && moreSubSection != MoreSubSection.NONE)) {
                                Image(
                                    painter = painterResource(id = R.drawable.club_logo),
                                    contentDescription = "Maroon Logo",
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                            Text(
                                text = pageTitle,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    },
                    actions = {
                        val initials = currentUser.name
                            .split(" ")
                            .filter { it.isNotBlank() }
                            .take(2)
                            .joinToString("") { it.first().uppercase() }
                            .ifBlank { "M" }
                        Surface(
                            onClick = { activeMoreDialog = MoreDialogType.ACCOUNT },
                            shape = CircleShape,
                            color = Color(0xFF7F0000),
                            modifier = Modifier.size(34.dp)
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
                                        color = Color(0xFFF7EAE4),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                        Box {
                            IconButton(onClick = { moreMenuExpanded = true }) {
                                Icon(Icons.Rounded.MoreVert, contentDescription = "More options")
                            }
                            DropdownMenu(
                                expanded = moreMenuExpanded,
                                onDismissRequest = { moreMenuExpanded = false }
                            ) {
                            DropdownMenuItem(
                                text = { Text("Account") },
                                leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
                                onClick = {
                                    moreMenuExpanded = false
                                    activeMoreDialog = MoreDialogType.ACCOUNT
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Settings") },
                                leadingIcon = { Icon(Icons.Rounded.Settings, contentDescription = null) },
                                onClick = {
                                    moreMenuExpanded = false
                                    activeMoreDialog = MoreDialogType.SETTINGS
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Privacy Policy") },
                                leadingIcon = { Icon(Icons.Rounded.PrivacyTip, contentDescription = null) },
                                onClick = {
                                    moreMenuExpanded = false
                                    activeMoreDialog = MoreDialogType.PRIVACY_POLICY
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("About App") },
                                leadingIcon = { Icon(Icons.Rounded.Info, contentDescription = null) },
                                onClick = {
                                    moreMenuExpanded = false
                                    activeMoreDialog = MoreDialogType.ABOUT_APP
                                }
                            )
                            if (isAdmin) {
                                HorizontalDivider()
                                DropdownMenuItem(
                                    text = { Text("Admin Console") },
                                    leadingIcon = {
                                        Icon(
                                            Icons.Rounded.AdminPanelSettings,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    },
                                    onClick = {
                                        moreMenuExpanded = false
                                        activeMoreDialog = MoreDialogType.ADMIN_CONSOLE
                                    }
                                )
                            }
                            HorizontalDivider()
                            DropdownMenuItem(
                                text = { Text("Sign Out") },
                                leadingIcon = {
                                    Icon(Icons.AutoMirrored.Rounded.ExitToApp, contentDescription = null)
                                },
                                onClick = {
                                    moreMenuExpanded = false
                                    onSignOut()
                                }
                            )
                            }
                        }
                    }
                )
                HorizontalDivider(color = Color(0xFFEAE0DC), thickness = 1.dp)
            }
        },
        bottomBar = {
            Column {
                HorizontalDivider(color = Color(0xFFEAE0DC), thickness = 1.dp)
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 0.dp
                ) {
                    val navColors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF7F0000),
                        selectedTextColor = Color(0xFF7F0000),
                        indicatorColor = Color(0xFFF3DCD8),
                        unselectedIconColor = Color(0xFF5C4A4D),
                        unselectedTextColor = Color(0xFF5C4A4D)
                    )
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        colors = navColors,
                        icon = { Icon(Icons.Rounded.Dashboard, contentDescription = "Dashboard") },
                        label = { Text("Dashboard") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        colors = navColors,
                        icon = { Icon(Icons.Rounded.TaskAlt, contentDescription = "Tasks") },
                        label = { Text("Tasks") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        colors = navColors,
                        icon = { Icon(Icons.Rounded.CalendarMonth, contentDescription = "Calendar") },
                        label = { Text("Calendar") }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = {
                            selectedTab = 3
                            moreSubSection = MoreSubSection.NONE
                        },
                        colors = navColors,
                        icon = { Icon(Icons.Rounded.Apps, contentDescription = "More") },
                        label = { Text("More") }
                    )
                }
            }
        },
        floatingActionButton = {
            when {
                selectedTab == 1 || selectedTab == 2 -> FloatingActionButton(
                    onClick = { showCreateTaskDialog = true },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = "Create Task")
                }
                selectedTab == 3 && moreSubSection == MoreSubSection.MEETINGS -> FloatingActionButton(
                    onClick = { showCreateEventDialog = true },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = "Create Meeting")
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> DashboardHomeTab(
                    currentUser = currentUser,
                    events = events,
                    tasks = tasks,
                    onViewAllTasks = { selectedTab = 1 },
                    onTaskClick = { selectedTaskForDetail = it },
                    onViewAllMeetings = {
                        selectedTab = 3
                        moreSubSection = MoreSubSection.MEETINGS
                    }
                )
                1 -> TasksTab(
                    tasks = tasks,
                    users = users,
                    onTaskClick = { selectedTaskForDetail = it }
                )
                2 -> CalendarPostsTab(
                    tasks = tasks,
                    onPostClick = { selectedTaskForDetail = it }
                )
                3 -> when (moreSubSection) {
                    MoreSubSection.NONE -> MoreHubTab(
                        eventsCount = events.count { !it.isCompleted },
                        usersCount = users.size,
                        leavesCount = leaves.size,
                        onOpenMeetings = { moreSubSection = MoreSubSection.MEETINGS },
                        onOpenTeam = { moreSubSection = MoreSubSection.TEAM },
                        onOpenLeaveApplication = { moreSubSection = MoreSubSection.LEAVE_APPLICATION },
                        onOpenWorkSheet = { moreSubSection = MoreSubSection.WORK_SHEET }
                    )
                    MoreSubSection.MEETINGS -> MeetingsTab(
                        currentUser = currentUser,
                        events = events,
                        users = users,
                        onAssignTaskClick = { selectedTab = 1 },
                        onMarkEventDone = onMarkEventDone
                    )
                    MoreSubSection.TEAM -> TeamTab(users = users, tasks = tasks)
                    MoreSubSection.LEAVE_APPLICATION -> LeaveApplicationPage(
                        currentUser = currentUser,
                        leaves = leaves,
                        onSubmitLeave = onSubmitLeave
                    )
                    MoreSubSection.WORK_SHEET -> WorkSheetPage(
                        tasks = tasks,
                        onTaskClick = { selectedTaskForDetail = it }
                    )
                }
            }
        }
    }

    if (showCreateEventDialog) {
        val seniors = users.filter { it.hierarchyEnum() == HierarchyLevel.DOMAIN_SENIOR }
        CreateEventSheet(
            seniors = seniors,
            onDismiss = { showCreateEventDialog = false },
            onConfirm = { title, desc, type, locationOrLink, date, time, domain, seniorUids ->
                onCreateEvent(title, desc, type, locationOrLink, date, time, domain, seniorUids)
                showCreateEventDialog = false
            }
        )
    }

    if (showCreateTaskDialog) {
        CreateTaskSheet(
            onDismiss = { showCreateTaskDialog = false },
            onConfirm = { category, title, date, time, org, venue, deadline ->
                onCreateTask(category, title, date, time, org, venue, deadline)
                showCreateTaskDialog = false
            }
        )
    }
}

@Composable
private fun DashboardHomeTab(
    currentUser: ClubUser,
    events: List<ClubEvent>,
    tasks: List<ClubTask>,
    onViewAllTasks: () -> Unit,
    onTaskClick: (ClubTask) -> Unit,
    onViewAllMeetings: () -> Unit
) {
    val myTasks = tasks.filter { currentUser.uid in it.domainAssignees.keys }
    val pendingCount = myTasks.count { it.statusEnum() != TaskStatus.COMPLETED }
    val upcomingEvents = events
        .filter { !it.isCompleted }
        .sortedBy { parseMeetingMillis(it.eventDate, it.eventTime) ?: Long.MAX_VALUE }

    val firstName = currentUser.name.trim().substringBefore(" ").ifBlank { currentUser.name }
    val taskWord = if (pendingCount == 1) "active task" else "active tasks"
    val meetingWord = if (upcomingEvents.size == 1) "upcoming meeting" else "upcoming meetings"

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 24.dp)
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
                        .padding(18.dp)
                ) {
                    Column {
                        Text(
                            text = "Welcome back, $firstName",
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
                                text = "${currentUser.hierarchyEnum().displayName} • ${currentUser.domainEnum().displayName}",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFF7EAE4),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "You have $pendingCount $taskWord and ${upcomingEvents.size} $meetingWord.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF7EAE4).copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                onClick = onViewAllTasks,
                                shape = RoundedCornerShape(8.dp),
                                color = Color.White.copy(alpha = 0.14f),
                                modifier = Modifier
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 56.dp)
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                                    Text(
                                        text = "$pendingCount",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "Active Tasks",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFF7EAE4)
                                    )
                                }
                            }
                            Surface(
                                onClick = onViewAllMeetings,
                                shape = RoundedCornerShape(8.dp),
                                color = Color.White.copy(alpha = 0.14f),
                                modifier = Modifier
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 56.dp)
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                                    Text(
                                        text = "${upcomingEvents.size}",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        text = "Upcoming Meetings",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFF7EAE4)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(22.dp))
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "My Tasks",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112)
                )
                TextButton(
                    onClick = onViewAllTasks,
                    modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                ) {
                    Text("See All", fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (myTasks.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Text(
                        text = "No tasks assigned to you yet.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(myTasks.take(3), key = { it.id }) { task ->
                val isCompleted = task.statusEnum() == TaskStatus.COMPLETED || task.workflowStageEnum() == WorkflowStage.POSTED
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                        .clickable { onTaskClick(task) },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .width(4.dp)
                                .height(40.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(if (isCompleted) Color(0xFF2E7D32) else Color(0xFF7F0000))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = task.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A1112),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${task.categoryEnum().displayName} • ${task.workflowStageEnum().displayName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF5C4A4D),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (isCompleted) Color(0xFFE8F5E9) else Color(0xFFFDF0ED)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (isCompleted) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = Color(0xFF2E7D32),
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = if (isCompleted) "Completed" else task.statusEnum().displayName,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isCompleted) Color(0xFF2E7D32) else Color(0xFF7F0000)
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Upcoming Meetings",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112)
                )
                TextButton(
                    onClick = onViewAllMeetings,
                    modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                ) {
                    Text("See All", fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (upcomingEvents.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Text(
                        text = "No upcoming meetings scheduled.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(upcomingEvents.take(3), key = { it.id }) { event ->
                val (relativeBadge, _) = computeMeetingCountdown(event.eventDate, event.eventTime)
                val shortDate = event.eventDate.split(" ").take(2).joinToString(" ").ifBlank { "TBD" }
                val timeLabel = event.eventTime.ifBlank { "TBD" }
                val isOnline = event.meetingTypeEnum() == MeetingType.ONLINE

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                        .clickable { onViewAllMeetings() },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFFAF6F4),
                            border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                        ) {
                            Column(
                                modifier = Modifier
                                    .width(72.dp)
                                    .padding(vertical = 8.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = timeLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF7F0000),
                                    maxLines = 1
                                )
                                Text(
                                    text = shortDate,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF5C4A4D),
                                    maxLines = 1
                                )
                            }
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = event.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A1112),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (isOnline) Icons.Rounded.Videocam else Icons.Rounded.LocationOn,
                                    contentDescription = null,
                                    tint = Color(0xFF5C4A4D),
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = event.meetingTypeEnum().displayName,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF5C4A4D)
                                )
                                if (relativeBadge != null) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (relativeBadge == "LIVE") Color(0xFFFDECEA) else Color(0xFFF3DCD8)
                                    ) {
                                        Text(
                                            text = relativeBadge,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFF7F0000),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = "Open Meetings",
                            tint = Color(0xFF9E8A8C)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TasksTab(
    tasks: List<ClubTask>,
    users: List<ClubUser>,
    onTaskClick: (ClubTask) -> Unit
) {
    var selectedFilter by remember { mutableIntStateOf(0) } // 0 = All, 1 = Active, 2 = Completed
    var filterMenuExpanded by remember { mutableStateOf(false) }
    var showSearch by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    val filterLabels = listOf("All", "Active", "Completed")

    val filteredTasks = tasks.filter { task ->
        val isDone = task.workflowStageEnum() == WorkflowStage.POSTED
        val matchesFilter = when (selectedFilter) {
            1 -> !isDone
            2 -> isDone
            else -> true
        }
        val matchesSearch = searchQuery.isBlank() ||
            task.title.contains(searchQuery, ignoreCase = true) ||
            task.organisingBody.contains(searchQuery, ignoreCase = true)
        matchesFilter && matchesSearch
    }

    val activeCount = tasks.count { it.workflowStageEnum() != WorkflowStage.POSTED }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFF3DCD8)
            ) {
                Text(
                    text = "${filteredTasks.size} • ${filterLabels[selectedFilter]}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7F0000),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = {
                        showSearch = !showSearch
                        if (!showSearch) searchQuery = ""
                    },
                    modifier = Modifier.defaultMinSize(minWidth = 44.dp, minHeight = 44.dp)
                ) {
                    Icon(
                        imageVector = if (showSearch) Icons.Rounded.Close else Icons.Rounded.Search,
                        contentDescription = "Search tasks",
                        tint = Color(0xFF5C4A4D)
                    )
                }
                Box {
                    IconButton(
                        onClick = { filterMenuExpanded = true },
                        modifier = Modifier.defaultMinSize(minWidth = 44.dp, minHeight = 44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.FilterList,
                            contentDescription = "Filter tasks",
                            tint = Color(0xFF7F0000)
                        )
                    }
                    DropdownMenu(
                        expanded = filterMenuExpanded,
                        onDismissRequest = { filterMenuExpanded = false }
                    ) {
                        filterLabels.forEachIndexed { index, label ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = label,
                                        fontWeight = if (selectedFilter == index) FontWeight.Bold else FontWeight.Normal,
                                        color = if (selectedFilter == index) Color(0xFF7F0000) else Color(0xFF1A1112)
                                    )
                                },
                                onClick = {
                                    selectedFilter = index
                                    filterMenuExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        if (showSearch) {
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search tasks...") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (filteredTasks.isEmpty()) {
            EmptyState(
                if (tasks.isEmpty()) "No tasks created yet. Tap + to create an Event or Post task."
                else "No matching tasks."
            )
            return
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredTasks, key = { it.id }) { task ->
                val progress = computeTaskProgress(task)
                val isDone = task.workflowStageEnum() == WorkflowStage.POSTED
                val semanticGreen = Color(0xFF1E7E34)
                val categoryIconRes = when (task.categoryEnum()) {
                    TaskCategory.EVENT -> R.drawable.ic_task_event
                    TaskCategory.POST -> R.drawable.ic_task_post
                    TaskCategory.INSIDE_EVENT -> R.drawable.ic_task_other
                }
                val inlineMeta = if (task.categoryEnum() == TaskCategory.EVENT) {
                    listOf(task.organisingBody, task.venue)
                        .filter { it.isNotBlank() }
                        .joinToString(" • ")
                        .ifBlank { "Event Coverage" }
                } else {
                    "Social Media Post"
                }
                val footerDate = if (task.categoryEnum() == TaskCategory.POST) {
                    "Due ${task.deadline.ifBlank { task.eventDate.ifBlank { "TBD" } }}"
                } else {
                    listOf(task.eventDate, task.eventTime)
                        .filter { it.isNotBlank() }
                        .joinToString(" • ")
                        .ifBlank { "Date TBD" }
                }

                Card(
                    onClick = { onTaskClick(task) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isDone) Color(0xFFFCFBFB) else Color.White
                    ),
                    border = BorderStroke(1.dp, Color(0xFFEDE4E0)),
                    elevation = CardDefaults.cardElevation(defaultElevation = if (isDone) 0.dp else 1.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Row 1 — Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color(0xFFFCEAEA),
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Image(
                                        painter = painterResource(id = categoryIconRes),
                                        contentDescription = task.categoryEnum().displayName,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = task.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDone) Color(0xFF5C4A4D) else Color(0xFF1A1112),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = inlineMeta,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF5C4A4D),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (isDone) Color(0xFFE6F4EA) else Color(0xFFFCEAEA)
                            ) {
                                Text(
                                    text = if (isDone) "Done ✓" else task.workflowStageEnum().displayName,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isDone) semanticGreen else Color(0xFF801313),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        // Row 2 — Subtle Progress Indicator (hidden when Done)
                        if (!isDone) {
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = Color(0xFF801313),
                                trackColor = Color(0xFFF0E8E4)
                            )
                        }

                        // Row 3 — Clean Footer
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = if (task.categoryEnum() == TaskCategory.POST) Icons.Rounded.Schedule else Icons.Rounded.CalendarToday,
                                    contentDescription = null,
                                    tint = Color(0xFF8C7A7C),
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = footerDate,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF5C4A4D)
                                )
                            }

                            if (task.domainAssignees.isEmpty()) {
                                Text(
                                    text = "Unassigned",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF8C7A7C)
                                )
                            } else {
                                val entriesList = task.domainAssignees.entries.toList()
                                val stackedEntries = entriesList.take(3)
                                val extraCount = entriesList.size - stackedEntries.size
                                val totalCircles = stackedEntries.size + if (extraCount > 0) 1 else 0
                                val avatarSize = 26.dp
                                val overlap = 8.dp
                                val stackWidth = avatarSize + (avatarSize - overlap) * (totalCircles - 1)

                                Box(modifier = Modifier.width(stackWidth).height(avatarSize)) {
                                    stackedEntries.forEachIndexed { idx, (uid, label) ->
                                        val memberUser = users.find { it.uid == uid }
                                        val memberName = label.substringBefore(" (")
                                        val initials = memberName
                                            .split(" ")
                                            .filter { it.isNotBlank() }
                                            .take(2)
                                            .joinToString("") { it.first().uppercase() }
                                            .ifBlank { "M" }

                                        Surface(
                                            shape = CircleShape,
                                            color = Color(0xFFF3DCD8),
                                            border = BorderStroke(1.5.dp, Color.White),
                                            modifier = Modifier
                                                .offset(x = (avatarSize - overlap) * idx)
                                                .size(avatarSize)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                if (!memberUser?.photoUrl.isNullOrBlank()) {
                                                    AsyncImage(
                                                        model = memberUser?.photoUrl,
                                                        contentDescription = memberName,
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier
                                                            .fillMaxSize()
                                                            .clip(CircleShape)
                                                    )
                                                } else {
                                                    Text(
                                                        text = initials,
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color(0xFF801313)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    if (extraCount > 0) {
                                        Surface(
                                            shape = CircleShape,
                                            color = Color(0xFFF5ECE8),
                                            border = BorderStroke(1.5.dp, Color.White),
                                            modifier = Modifier
                                                .offset(x = (avatarSize - overlap) * stackedEntries.size)
                                                .size(avatarSize)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text(
                                                    text = "+$extraCount",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFF801313)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (activeCount == 0 && filteredTasks.isNotEmpty()) {
                item {
                    Text(
                        text = "All caught up — tap + to create a new task",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF8C7A7C),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun TaskMetaChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFFFAF6F4),
        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF5C4A4D),
                modifier = Modifier.size(13.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF5C4A4D)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MeetingsTab(
    currentUser: ClubUser,
    events: List<ClubEvent>,
    users: List<ClubUser>,
    onAssignTaskClick: (ClubEvent) -> Unit,
    onMarkEventDone: (String) -> Unit
) {
    var selectedFilter by remember { mutableIntStateOf(0) } // 0 = Upcoming, 1 = Past, 2 = All
    var filterMenuExpanded by remember { mutableStateOf(false) }
    val filterLabels = listOf("Upcoming", "Past", "All")

    val sortedEvents = events.sortedBy { parseMeetingMillis(it.eventDate, it.eventTime) ?: Long.MAX_VALUE }
    val filteredEvents = when (selectedFilter) {
        0 -> sortedEvents.filter { !it.isCompleted }
        1 -> sortedEvents.filter { it.isCompleted }
        else -> sortedEvents
    }
    val canAssignTasks = currentUser.hierarchyEnum() != HierarchyLevel.MEMBER

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFF3DCD8)
            ) {
                Text(
                    text = "${filteredEvents.size} • ${filterLabels[selectedFilter]}",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7F0000),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }
            Box {
                IconButton(
                    onClick = { filterMenuExpanded = true },
                    modifier = Modifier.defaultMinSize(minWidth = 44.dp, minHeight = 44.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.FilterList,
                        contentDescription = "Filter meetings",
                        tint = Color(0xFF7F0000)
                    )
                }
                DropdownMenu(
                    expanded = filterMenuExpanded,
                    onDismissRequest = { filterMenuExpanded = false }
                ) {
                    filterLabels.forEachIndexed { index, label ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = label,
                                    fontWeight = if (selectedFilter == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedFilter == index) Color(0xFF7F0000) else Color(0xFF1A1112)
                                )
                            },
                            onClick = {
                                selectedFilter = index
                                filterMenuExpanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (filteredEvents.isEmpty()) {
            EmptyState(
                if (events.isEmpty()) "No meetings scheduled yet. Tap + to create a meeting."
                else "No meetings in this filter."
            )
            return
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredEvents, key = { it.id }) { event ->
                val (countdownBadge, hasStarted) = computeMeetingCountdown(event.eventDate, event.eventTime)
                val shortDate = event.eventDate.split(" ").take(2).joinToString(" ").ifBlank { "TBD" }
                val timeLabel = event.eventTime.ifBlank { "TBD" }
                val isOnline = event.meetingTypeEnum() == MeetingType.ONLINE
                val seniorNames = users
                    .filter { it.uid in event.assignedSeniorUids }
                    .joinToString(", ") { it.name }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFFF5ECE8),
                                border = BorderStroke(1.dp, Color(0xFFE4D5CF))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .width(74.dp)
                                        .padding(vertical = 8.dp, horizontal = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = timeLabel,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF7F0000),
                                        maxLines = 1
                                    )
                                    Text(
                                        text = shortDate,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF5C4A4D),
                                        maxLines = 1
                                    )
                                }
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = event.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1A1112),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    val pillText = if (event.isCompleted) "DONE" else countdownBadge
                                    if (pillText != null) {
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = when {
                                                event.isCompleted -> Color(0xFFE8F5E9)
                                                pillText == "LIVE" -> Color(0xFFFDECEA)
                                                else -> Color(0xFFF5ECE8)
                                            }
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Schedule,
                                                    contentDescription = null,
                                                    tint = if (event.isCompleted) Color(0xFF1E7E34) else Color(0xFF7F0000),
                                                    modifier = Modifier.size(12.dp)
                                                )
                                                Text(
                                                    text = pillText,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = if (event.isCompleted) Color(0xFF1E7E34) else Color(0xFF7F0000)
                                                )
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    TaskMetaChip(
                                        icon = if (isOnline) Icons.Rounded.Videocam else Icons.Rounded.LocationOn,
                                        label = event.meetingTypeEnum().displayName
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color(0xFFF5ECE8)
                                    ) {
                                        Text(
                                            text = event.domainDisplayName(),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFF7F0000),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    if (event.locationOrLink.isNotBlank()) {
                                        TaskMetaChip(
                                            icon = if (isOnline) Icons.Rounded.Link else Icons.Rounded.LocationOn,
                                            label = event.locationOrLink
                                        )
                                    }
                                    if (event.description.equals("Urgent", ignoreCase = true)) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = Color(0xFFFDECEC)
                                        ) {
                                            Text(
                                                text = "Urgent",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.SemiBold,
                                                color = Color(0xFFB42318),
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = Color(0xFFF0E8E4), thickness = 1.dp)
                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Groups,
                                    contentDescription = null,
                                    tint = Color(0xFF5C4A4D),
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (seniorNames.isBlank()) "Assigned Seniors: None assigned" else "Seniors: $seniorNames",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (seniorNames.isBlank()) Color(0xFF8C7A7C) else Color(0xFF1A1112),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                imageVector = Icons.Rounded.ChevronRight,
                                contentDescription = null,
                                tint = Color(0xFF9E8A8C),
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        if (event.description.isNotBlank() && !event.description.equals("Urgent", ignoreCase = true)) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(3.dp)
                                        .height(18.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color(0xFFD8C5C2))
                                )
                                Text(
                                    text = event.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF5C4A4D)
                                )
                            }
                        }

                        if (hasStarted && !event.isCompleted) {
                            Spacer(modifier = Modifier.height(10.dp))
                            TextButton(
                                onClick = { onMarkEventDone(event.id) },
                                modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                            ) {
                                Text("Mark Done", fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TeamTab(
    users: List<ClubUser>,
    tasks: List<ClubTask>
) {
    var selectedMember by remember { mutableStateOf<ClubUser?>(null) }

    if (users.isEmpty()) {
        EmptyState("No team members found")
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 14.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(users, key = { it.uid }) { user ->
            val initials = user.name
                .split(" ")
                .filter { it.isNotBlank() }
                .take(2)
                .joinToString("") { it.first().uppercase() }
                .ifBlank { "M" }
            val isLeadOrDev = user.isSuperAdmin() || user.hierarchyEnum() == HierarchyLevel.TEAM_DOMAIN_LEAD
            val roleLabel = if (user.isSuperAdmin()) "Developer" else user.hierarchyEnum().displayName
            val domainIconRes = when (user.domainEnum()) {
                ClubDomain.PHOTOGRAPHY -> R.drawable.ic_domain_photographer
                ClubDomain.VIDEO_EDITING -> R.drawable.ic_domain_video_editor
                ClubDomain.GRAPHIC_DESIGN -> R.drawable.ic_domain_graphic_designer
                ClubDomain.PUBLIC_RELATIONS -> R.drawable.ic_domain_pr_manager
                ClubDomain.CONTENT_WRITING -> R.drawable.ic_domain_content_writer
                ClubDomain.WEB_APP_DEV -> R.drawable.ic_domain_developer
            }

            Card(
                onClick = { selectedMember = user },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFEDE4E0)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFFCEAEA),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (user.photoUrl.isNotBlank()) {
                                AsyncImage(
                                    model = user.photoUrl,
                                    contentDescription = user.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape)
                                )
                            } else {
                                Text(
                                    text = initials,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF801313)
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = user.name,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1112),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isLeadOrDev) Color(0xFFFCEAEA) else Color(0xFFF4EEEC),
                            border = if (isLeadOrDev) BorderStroke(1.dp, Color(0xFFF5D0D0)) else null
                        ) {
                            Text(
                                text = roleLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = if (isLeadOrDev) Color(0xFF801313) else Color(0xFF1A1112),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Image(
                                painter = painterResource(id = domainIconRes),
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = user.domainEnum().displayName,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF5C4A4D),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }

    selectedMember?.let { member ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val memberTasks = tasks.filter { member.uid in it.domainAssignees.keys }
        val completedCount = memberTasks.count { it.workflowStageEnum() == WorkflowStage.POSTED }
        val isLeadOrDev = member.isSuperAdmin() || member.hierarchyEnum() == HierarchyLevel.TEAM_DOMAIN_LEAD
        val roleLabel = if (member.isSuperAdmin()) "Developer" else member.hierarchyEnum().displayName
        val initials = member.name
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
            .ifBlank { "M" }

        ModalBottomSheet(
            onDismissRequest = { selectedMember = null },
            sheetState = sheetState,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            containerColor = Color.White,
            dragHandle = { BottomSheetDefaults.DragHandle(color = Color(0xFFD8C5C2)) }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFCEAEA),
                    border = BorderStroke(2.dp, Color(0xFF801313)),
                    modifier = Modifier.size(68.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        if (member.photoUrl.isNotBlank()) {
                            AsyncImage(
                                model = member.photoUrl,
                                contentDescription = member.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        } else {
                            Text(
                                text = initials,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF801313)
                            )
                        }
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = member.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1112)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = member.domainEnum().displayName,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF5C4A4D)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (isLeadOrDev) Color(0xFFFCEAEA) else Color(0xFFF4EEEC),
                        border = if (isLeadOrDev) BorderStroke(1.dp, Color(0xFFF5D0D0)) else null
                    ) {
                        Text(
                            text = roleLabel,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isLeadOrDev) Color(0xFF801313) else Color(0xFF1A1112),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFAF8F6),
                    border = BorderStroke(1.dp, Color(0xFFEDE4E0)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Rounded.Email, contentDescription = null, tint = Color(0xFF801313), modifier = Modifier.size(18.dp))
                            Text(
                                text = member.email.ifBlank { "No email" },
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1A1112)
                            )
                        }
                        HorizontalDivider(color = Color(0xFFEAE0DC))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Assigned Tasks: ${memberTasks.size}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF5C4A4D)
                            )
                            Text(
                                text = "Completed: $completedCount",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF1E7E34)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarPostsTab(
    tasks: List<ClubTask>,
    onPostClick: (ClubTask) -> Unit
) {
    val allPostTasks = tasks
        .filter { it.categoryEnum() == TaskCategory.POST }
        .sortedBy { parseMeetingMillis(it.eventDate, "") ?: Long.MAX_VALUE }

    var monthOffset by remember { mutableIntStateOf(0) }
    var selectedDateLabel by remember { mutableStateOf<String?>(null) }

    val cal = remember(monthOffset) {
        java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.DAY_OF_MONTH, 1)
            add(java.util.Calendar.MONTH, monthOffset)
        }
    }
    val monthTitle = remember(monthOffset) {
        java.text.SimpleDateFormat("MMMM yyyy", java.util.Locale.getDefault()).format(cal.time)
    }
    val daysInMonth = cal.getActualMaximum(java.util.Calendar.DAY_OF_MONTH)
    val startDayOfWeek = cal.get(java.util.Calendar.DAY_OF_WEEK) - 1 // 0 = Sun
    val dayFormat = remember { java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()) }

    val postDatesSet = remember(allPostTasks) {
        allPostTasks.map { it.eventDate.trim() }.toSet()
    }

    val displayedPosts = if (selectedDateLabel != null) {
        allPostTasks.filter { it.eventDate.trim() == selectedDateLabel }
    } else {
        allPostTasks
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { monthOffset--; selectedDateLabel = null }) {
                            Icon(Icons.Rounded.ChevronLeft, contentDescription = "Previous Month")
                        }
                        Text(
                            text = monthTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1112)
                        )
                        IconButton(onClick = { monthOffset++; selectedDateLabel = null }) {
                            Icon(Icons.Rounded.ChevronRight, contentDescription = "Next Month")
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach { dayName ->
                            Text(
                                text = dayName,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF8C7A7C),
                                modifier = Modifier.weight(1f),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))

                    val totalCells = startDayOfWeek + daysInMonth
                    val rows = (totalCells + 6) / 7
                    for (row in 0 until rows) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            for (col in 0 until 7) {
                                val cellIndex = row * 7 + col
                                val dayNum = cellIndex - startDayOfWeek + 1
                                if (dayNum in 1..daysInMonth) {
                                    val cellCal = (cal.clone() as java.util.Calendar).apply {
                                        set(java.util.Calendar.DAY_OF_MONTH, dayNum)
                                    }
                                    val cellDateStr = dayFormat.format(cellCal.time)
                                    val hasPost = cellDateStr in postDatesSet
                                    val isSelected = selectedDateLabel == cellDateStr

                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (isSelected) Color(0xFF7F0000) else Color.Transparent)
                                            .clickable {
                                                selectedDateLabel = if (isSelected) null else cellDateStr
                                            }
                                            .padding(vertical = 6.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = "$dayNum",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = if (hasPost || isSelected) FontWeight.Bold else FontWeight.Normal,
                                            color = if (isSelected) Color.White else Color(0xFF1A1112)
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Box(
                                            modifier = Modifier
                                                .size(5.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    when {
                                                        hasPost && isSelected -> Color.White
                                                        hasPost -> Color(0xFF7F0000)
                                                        else -> Color.Transparent
                                                    }
                                                )
                                        )
                                    }
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedDateLabel != null) "Posts on $selectedDateLabel" else "All Scheduled Posts",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112)
                )
                if (selectedDateLabel != null) {
                    TextButton(onClick = { selectedDateLabel = null }) {
                        Text("Show All")
                    }
                }
            }
        }

        if (displayedPosts.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Text(
                        text = if (selectedDateLabel != null) "No posts scheduled on this date." else "No scheduled posts yet. Tap + to create a Post task.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF5C4A4D)
                    )
                }
            }
        } else {
            items(displayedPosts, key = { it.id }) { post ->
                val isDone = post.workflowStageEnum() == WorkflowStage.POSTED
                val shortDate = post.eventDate.split(" ").take(2).joinToString(" ").ifBlank { "TBD" }
                Card(
                    onClick = { onPostClick(post) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF5ECE8),
                            border = BorderStroke(1.dp, Color(0xFFE4D5CF))
                        ) {
                            Column(
                                modifier = Modifier
                                    .width(68.dp)
                                    .padding(vertical = 8.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = shortDate,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF7F0000),
                                    maxLines = 1
                                )
                                Text(
                                    text = "Post Date",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF5C4A4D)
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = post.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A1112),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Deadline: ${post.deadline.ifBlank { "TBD" }} • ${post.workflowStageEnum().displayName}",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isDone) Color(0xFF1E7E34) else Color(0xFF5C4A4D),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        if (isDone) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Posted",
                                tint = Color(0xFF1E7E34),
                                modifier = Modifier.size(20.dp)
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Rounded.ChevronRight,
                                contentDescription = null,
                                tint = Color(0xFF9E8A8C)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MoreHubTab(
    eventsCount: Int,
    usersCount: Int,
    leavesCount: Int,
    onOpenMeetings: () -> Unit,
    onOpenTeam: () -> Unit,
    onOpenLeaveApplication: () -> Unit,
    onOpenWorkSheet: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            MoreHubCard(
                icon = Icons.Rounded.Event,
                title = "Meetings",
                subtitle = "$eventsCount upcoming meeting(s) • Schedule & manage",
                onClick = onOpenMeetings
            )
        }
        item {
            MoreHubCard(
                icon = Icons.Rounded.Groups,
                title = "Team",
                subtitle = "$usersCount club member(s) across all domains",
                onClick = onOpenTeam
            )
        }
        item {
            MoreHubCard(
                icon = Icons.Rounded.EventNote,
                title = "Leave Application",
                subtitle = "$leavesCount application(s) • Request time off",
                onClick = onOpenLeaveApplication
            )
        }
        item {
            MoreHubCard(
                icon = Icons.Rounded.Assignment,
                title = "Work Sheet",
                subtitle = "Track tasks and progress by club domain",
                onClick = onOpenWorkSheet
            )
        }
    }
}

@Composable
private fun MoreHubCard(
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
        border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFF5ECE8),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = Color(0xFF7F0000))
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112)
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF5C4A4D)
                )
            }
            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = Color(0xFF9E8A8C)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LeaveApplicationPage(
    currentUser: ClubUser,
    leaves: List<LeaveApplication>,
    onSubmitLeave: (String, String, String) -> Unit
) {
    var fromDate by remember { mutableStateOf("") }
    var toDate by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var pickFrom by remember { mutableStateOf(false) }
    var pickTo by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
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
                    Text(
                        text = "Apply for Leave",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    OutlinedTextField(
                        value = fromDate,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("From Date") },
                        placeholder = { Text("Select start date") },
                        trailingIcon = {
                            IconButton(onClick = { pickFrom = true }) {
                                Icon(Icons.Rounded.CalendarToday, contentDescription = "Pick From Date")
                            }
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = toDate,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("To Date") },
                        placeholder = { Text("Select end date") },
                        trailingIcon = {
                            IconButton(onClick = { pickTo = true }) {
                                Icon(Icons.Rounded.CalendarToday, contentDescription = "Pick To Date")
                            }
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = reason,
                        onValueChange = { reason = it },
                        label = { Text("Reason") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            onSubmitLeave(fromDate, toDate, reason)
                            fromDate = ""
                            toDate = ""
                            reason = ""
                        },
                        enabled = fromDate.isNotBlank() && toDate.isNotBlank() && reason.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Submit Application")
                    }
                }
            }
        }

        item {
            Text(
                text = "Recent Applications",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        if (leaves.isEmpty()) {
            item {
                Text(
                    text = "No leave applications submitted yet.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF5C4A4D)
                )
            }
        } else {
            items(leaves, key = { it.id }) { leave ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(leave.userName, fontWeight = FontWeight.Bold)
                            Surface(shape = RoundedCornerShape(6.dp), color = Color(0xFFF5ECE8)) {
                                Text(
                                    text = leave.status,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF7F0000),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(
                            text = "${leave.fromDate} → ${leave.toDate}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF7F0000)
                        )
                        Text(leave.reason, style = MaterialTheme.typography.bodySmall, color = Color(0xFF5C4A4D))
                    }
                }
            }
        }
    }

    if (pickFrom || pickTo) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { pickFrom = false; pickTo = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val sdf = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())
                        val formatted = sdf.format(java.util.Date(millis))
                        if (pickFrom) fromDate = formatted else toDate = formatted
                    }
                    pickFrom = false
                    pickTo = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { pickFrom = false; pickTo = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
private fun WorkSheetPage(
    tasks: List<ClubTask>,
    onTaskClick: (ClubTask) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(ClubDomain.entries, key = { it.name }) { domain ->
            val domainTasks = tasks.filter { task ->
                task.domainAssignees.values.any { it.contains(domain.displayName) }
            }
            val doneCount = domainTasks.count { it.workflowStageEnum() == WorkflowStage.POSTED }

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
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = domain.displayName,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF7F0000)
                        )
                        Surface(shape = RoundedCornerShape(6.dp), color = Color(0xFFF5ECE8)) {
                            Text(
                                text = "$doneCount / ${domainTasks.size} Done",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF7F0000),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    if (domainTasks.isEmpty()) {
                        Text(
                            text = "No tasks assigned to this domain yet.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF8C7A7C)
                        )
                    } else {
                        domainTasks.forEach { task ->
                            HorizontalDivider(color = Color(0xFFF0E8E4))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onTaskClick(task) }
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(task.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        text = task.workflowStageEnum().displayName,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF5C4A4D)
                                    )
                                }
                                Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = Color(0xFF9E8A8C))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyState(message: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun MoreOptionDialog(
    type: MoreDialogType,
    currentUser: ClubUser,
    usersCount: Int,
    eventsCount: Int,
    tasksCount: Int,
    onDismiss: () -> Unit
) {
    val title = when (type) {
        MoreDialogType.ACCOUNT -> "Account"
        MoreDialogType.SETTINGS -> "Settings"
        MoreDialogType.PRIVACY_POLICY -> "Privacy Policy"
        MoreDialogType.ABOUT_APP -> "About Maroon"
        MoreDialogType.ADMIN_CONSOLE -> "Admin Console"
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                when (type) {
                    MoreDialogType.ACCOUNT -> {
                        Text("Name: ${currentUser.name}")
                        Text("Email: ${currentUser.email}")
                        Text("Domain: ${currentUser.domainEnum().displayName}")
                        Text("Role: ${currentUser.hierarchyEnum().displayName}")
                    }
                    MoreDialogType.SETTINGS -> {
                        Text("Notifications: Enabled for assigned tasks & meetings.")
                        Text("Theme: Maroon System Default.")
                    }
                    MoreDialogType.PRIVACY_POLICY -> {
                        Text("Maroon is an internal club management app for Hitian Inside.")
                        Text("Member emails, roles, and task records are stored securely in Firebase and visible only to authenticated club members.")
                    }
                    MoreDialogType.ABOUT_APP -> {
                        Text("Maroon v1.0.0", fontWeight = FontWeight.SemiBold)
                        Text("Somewhere between Better and the Best!")
                        Text("Internal Media Club Management for Photographers, Video Editors, Graphic Designers, PR Managers, Content Writers, and Web/App Developers.")
                    }
                    MoreDialogType.ADMIN_CONSOLE -> {
                        Text("Total Club Members: $usersCount")
                        Text("Total Meetings/Events: $eventsCount")
                        Text("Total Tasks: $tasksCount")
                        Text("As a Team & Domain Lead, you can create meetings on the Meetings tab and assign Domain Seniors.")
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TaskDetailPage(
    task: ClubTask,
    currentUserUid: String,
    users: List<ClubUser>,
    onBack: () -> Unit,
    onAssignMember: (ClubUser) -> Unit,
    onUnassignMember: (String) -> Unit,
    onSubmitMyWork: () -> Unit
) {
    val isDone = task.workflowStageEnum() == WorkflowStage.POSTED
    val semanticGreen = Color(0xFF1E7E34)
    val isCurrentUserAssigned = currentUserUid in task.domainAssignees.keys
    val hasCurrentUserSubmitted = currentUserUid in task.submittedMembers.keys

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
                            text = task.title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
                HorizontalDivider(color = Color(0xFFEAE0DC), thickness = 1.dp)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val categoryIconRes = when (task.categoryEnum()) {
                    TaskCategory.EVENT -> R.drawable.ic_task_event
                    TaskCategory.POST -> R.drawable.ic_task_post
                    TaskCategory.INSIDE_EVENT -> R.drawable.ic_task_other
                }
                Image(
                    painter = painterResource(id = categoryIconRes),
                    contentDescription = task.categoryEnum().displayName,
                    modifier = Modifier.size(30.dp)
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (isDone) Color(0xFFE8F5E9) else Color(0xFFFDECEC)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(if (isDone) semanticGreen else Color(0xFF800000))
                        )
                        Text(
                            text = task.workflowStageEnum().displayName,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isDone) semanticGreen else Color(0xFF800000)
                        )
                    }
                }
            }

                // 2. Scannable Metadata 2-Column Grid
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (task.categoryEnum() == TaskCategory.EVENT) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DetailMetaTile(
                                icon = Icons.Rounded.Business,
                                label = "ORGANISING BODY",
                                value = task.organisingBody,
                                modifier = Modifier.weight(1f)
                            )
                            DetailMetaTile(
                                icon = Icons.Rounded.LocationOn,
                                label = "VENUE",
                                value = task.venue,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DetailMetaTile(
                                icon = Icons.Rounded.CalendarToday,
                                label = "EVENT DATE",
                                value = task.eventDate,
                                modifier = Modifier.weight(1f)
                            )
                            DetailMetaTile(
                                icon = Icons.Rounded.Schedule,
                                label = "EVENT TIME",
                                value = task.eventTime,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DetailMetaTile(
                                icon = Icons.Rounded.CalendarToday,
                                label = "POST DATE",
                                value = task.eventDate,
                                modifier = Modifier.weight(1f)
                            )
                            DetailMetaTile(
                                icon = Icons.Rounded.Schedule,
                                label = "DEADLINE",
                                value = task.deadline,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                // Workflow Progress above Submit button
                WorkflowProgressStepperCard(task = task)

                if (isCurrentUserAssigned) {
                    if (hasCurrentUserSubmitted) {
                        OutlinedButton(
                            onClick = {},
                            enabled = false,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                disabledContainerColor = Color(0xFFE6F4EA),
                                disabledContentColor = semanticGreen
                            ),
                            border = BorderStroke(1.dp, Color(0xFFC8E6C9)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Work Submitted", fontWeight = FontWeight.SemiBold)
                        }
                    } else {
                        Button(
                            onClick = onSubmitMyWork,
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF801313)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                        ) {
                            Text("Submit My Work", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }

                // 3. Slot-Based Domain Assignment
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFFAF8F6),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "ASSIGN DOMAIN MEMBER",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5C4A4D)
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ClubDomain.entries.forEach { domain ->
                                var slotExpanded by remember { mutableStateOf(false) }
                                val assignedEntry = task.domainAssignees.entries.firstOrNull {
                                    it.value.endsWith("(${domain.displayName})")
                                }
                                val assignedInitials = assignedEntry?.value
                                    ?.substringBefore(" (")
                                    ?.split(" ")
                                    ?.filter { it.isNotBlank() }
                                    ?.take(2)
                                    ?.joinToString("") { it.first().uppercase() }
                                    ?.ifBlank { "M" }

                                val domainMembers = users.filter {
                                    it.domainEnum() == domain && it.uid !in task.domainAssignees.keys
                                }

                                Box {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(50.dp)
                                                .clickable { slotExpanded = true }
                                        ) {
                                            if (assignedInitials != null) {
                                                val assignedUser = users.find { it.uid == assignedEntry?.key }
                                                Surface(
                                                    shape = CircleShape,
                                                    color = Color(0xFFF3DCD8),
                                                    border = BorderStroke(1.5.dp, Color(0xFF800000)),
                                                    modifier = Modifier
                                                        .size(46.dp)
                                                        .align(Alignment.Center)
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        if (!assignedUser?.photoUrl.isNullOrBlank()) {
                                                            AsyncImage(
                                                                model = assignedUser?.photoUrl,
                                                                contentDescription = assignedUser?.name,
                                                                contentScale = ContentScale.Crop,
                                                                modifier = Modifier
                                                                    .fillMaxSize()
                                                                    .clip(CircleShape)
                                                            )
                                                        } else {
                                                            Text(
                                                                text = assignedInitials,
                                                                style = MaterialTheme.typography.labelMedium,
                                                                fontWeight = FontWeight.Bold,
                                                                color = Color(0xFF800000)
                                                            )
                                                        }
                                                    }
                                                }
                                            } else {
                                                val iconRes = when (domain) {
                                                    ClubDomain.PHOTOGRAPHY -> R.drawable.ic_domain_photographer
                                                    ClubDomain.VIDEO_EDITING -> R.drawable.ic_domain_video_editor
                                                    ClubDomain.GRAPHIC_DESIGN -> R.drawable.ic_domain_graphic_designer
                                                    ClubDomain.PUBLIC_RELATIONS -> R.drawable.ic_domain_pr_manager
                                                    ClubDomain.CONTENT_WRITING -> R.drawable.ic_domain_content_writer
                                                    ClubDomain.WEB_APP_DEV -> R.drawable.ic_domain_developer
                                                }
                                                Image(
                                                    painter = painterResource(id = iconRes),
                                                    contentDescription = "Assign ${domain.displayName}",
                                                    modifier = Modifier
                                                        .size(46.dp)
                                                        .align(Alignment.Center)
                                                )
                                                Surface(
                                                    shape = CircleShape,
                                                    color = Color(0xFF800000),
                                                    border = BorderStroke(1.5.dp, Color.White),
                                                    modifier = Modifier
                                                        .size(18.dp)
                                                        .align(Alignment.BottomEnd)
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Icon(
                                                            imageVector = Icons.Rounded.Add,
                                                            contentDescription = null,
                                                            tint = Color.White,
                                                            modifier = Modifier.size(12.dp)
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                        Text(
                                            text = domain.shortCode,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = if (assignedEntry != null) FontWeight.Bold else FontWeight.Medium,
                                            color = if (assignedEntry != null) Color(0xFF800000) else Color(0xFF5C4A4D)
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = slotExpanded,
                                        onDismissRequest = { slotExpanded = false }
                                    ) {
                                        if (domainMembers.isEmpty()) {
                                            DropdownMenuItem(
                                                text = {
                                                    Text(
                                                        text = "No members available",
                                                        color = Color(0xFF8C7A7C)
                                                    )
                                                },
                                                enabled = false,
                                                onClick = {}
                                            )
                                        } else {
                                            domainMembers.forEach { member ->
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = member.name,
                                                            fontWeight = FontWeight.SemiBold
                                                        )
                                                    },
                                                    onClick = {
                                                        onAssignMember(member)
                                                        slotExpanded = false
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // 4. Assigned Team List
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "ASSIGNED TEAM (${task.domainAssignees.size})",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF5C4A4D)
                    )
                    if (task.domainAssignees.isEmpty()) {
                        Text(
                            text = "No members assigned yet.",
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = Color(0xFF8C7A7C)
                        )
                    } else {
                        task.domainAssignees.forEach { (uid, label) ->
                            val memberName = label.substringBefore(" (")
                            val memberRole = label.substringAfter("(", "").substringBefore(")")
                            val initials = memberName
                                .split(" ")
                                .filter { it.isNotBlank() }
                                .take(2)
                                .joinToString("") { it.first().uppercase() }
                                .ifBlank { "M" }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFFFAF8F6),
                                border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    val memberUser = users.find { it.uid == uid }
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0xFFF3DCD8),
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            if (!memberUser?.photoUrl.isNullOrBlank()) {
                                                AsyncImage(
                                                    model = memberUser?.photoUrl,
                                                    contentDescription = memberName,
                                                    contentScale = ContentScale.Crop,
                                                    modifier = Modifier
                                                        .fillMaxSize()
                                                        .clip(CircleShape)
                                                )
                                            } else {
                                                Text(
                                                    text = initials,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFF800000)
                                                )
                                            }
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = memberName,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF1A1112)
                                        )
                                        if (memberRole.isNotBlank()) {
                                            Text(
                                                text = memberRole,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFF5C4A4D)
                                            )
                                        }
                                    }
                                    val isMemberSubmitted = uid in task.submittedMembers.keys
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = if (isMemberSubmitted) Color(0xFFE6F4EA) else Color(0xFFF5EFEA)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            if (isMemberSubmitted) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Check,
                                                    contentDescription = null,
                                                    tint = semanticGreen,
                                                    modifier = Modifier.size(12.dp)
                                                )
                                            }
                                            Text(
                                                text = if (isMemberSubmitted) "Submitted" else "Pending",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.SemiBold,
                                                color = if (isMemberSubmitted) semanticGreen else Color(0xFF5C4A4D)
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = { onUnassignMember(uid) },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = "Unassign $memberName",
                                            tint = Color(0xFF8C7A7C),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
        }
    }
}

private enum class StepState { COMPLETED, ACTIVE, UPCOMING }

@Composable
private fun WorkflowProgressStepperCard(task: ClubTask) {
    val totalAssigned = task.domainAssignees.size
    val submittedCount = task.submittedMembers.keys.count { it in task.domainAssignees.keys }
    val allSubmitted = totalAssigned > 0 && submittedCount >= totalAssigned

    val steps = listOf(
        Triple(
            "Task Created",
            if (totalAssigned == 0) "Waiting to assign domain members"
            else "Assigned to $totalAssigned member(s)",
            StepState.COMPLETED
        ),
        Triple(
            "In Progress / Submissions",
            if (totalAssigned == 0) "Assign members to start submissions"
            else "$submittedCount of $totalAssigned member(s) submitted",
            when {
                allSubmitted -> StepState.COMPLETED
                totalAssigned > 0 -> StepState.ACTIVE
                else -> StepState.UPCOMING
            }
        ),
        Triple(
            "Review & Posted",
            if (allSubmitted) "All work submitted • Ready & Posted"
            else "Waiting for all member submissions",
            if (allSubmitted) StepState.COMPLETED else StepState.UPCOMING
        )
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "WORKFLOW PROGRESS",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5C4A4D)
            )
            Column {
                steps.forEachIndexed { index, (title, subtitle, state) ->
                    val isLast = index == steps.lastIndex
                    val nextCompleted = !isLast && steps[index + 1].third == StepState.COMPLETED
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.width(24.dp)
                        ) {
                            when (state) {
                                StepState.COMPLETED -> {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0xFF801313),
                                        modifier = Modifier.size(22.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(13.dp)
                                            )
                                        }
                                    }
                                }
                                StepState.ACTIVE -> {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color.White,
                                        border = BorderStroke(2.dp, Color(0xFF801313)),
                                        modifier = Modifier.size(22.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Box(
                                                modifier = Modifier
                                                    .size(8.dp)
                                                    .clip(CircleShape)
                                                    .background(Color(0xFF801313))
                                            )
                                        }
                                    }
                                }
                                StepState.UPCOMING -> {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color.White,
                                        border = BorderStroke(1.5.dp, Color(0xFFD8C5C2)),
                                        modifier = Modifier.size(22.dp)
                                    ) {}
                                }
                            }

                            if (!isLast) {
                                Canvas(
                                    modifier = Modifier
                                        .width(2.dp)
                                        .height(34.dp)
                                ) {
                                    val lineColor = if (state == StepState.COMPLETED && nextCompleted) {
                                        Color(0xFF801313)
                                    } else {
                                        Color(0xFFD8C5C2)
                                    }
                                    val effect = if (state == StepState.COMPLETED && nextCompleted) {
                                        null
                                    } else {
                                        PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
                                    }
                                    drawLine(
                                        color = lineColor,
                                        start = Offset(size.width / 2f, 0f),
                                        end = Offset(size.width / 2f, size.height),
                                        strokeWidth = 2.dp.toPx(),
                                        pathEffect = effect
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(bottom = if (isLast) 0.dp else 14.dp)
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (state == StepState.UPCOMING) Color(0xFF8C7A7C) else Color(0xFF1A1112)
                            )
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF5C4A4D)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailMetaTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    val isMissing = value.isBlank() || value.equals("TBD", ignoreCase = true)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFFFAF8F6),
        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color(0xFF8C7A7C),
                    modifier = Modifier.size(13.dp)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF8C7A7C)
                )
            }
            Text(
                text = if (value.isBlank()) "TBD" else value,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (isMissing) FontWeight.Normal else FontWeight.SemiBold,
                fontStyle = if (isMissing) FontStyle.Italic else FontStyle.Normal,
                color = if (isMissing) Color(0xFF9E8A8C) else Color(0xFF1A1112),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

private fun computeTaskProgress(task: ClubTask): Float {
    val stages = if (task.categoryEnum() == TaskCategory.POST) {
        listOf(WorkflowStage.DESIGN_CONTENT, WorkflowStage.SENIOR_VERIFICATION, WorkflowStage.POSTED)
    } else {
        WorkflowStage.entries
    }
    val idx = stages.indexOf(task.workflowStageEnum())
    return if (idx < 0) 0.2f else (idx + 1).toFloat() / stages.size.toFloat()
}

private fun parseMeetingMillis(eventDate: String, eventTime: String): Long? {
    if (eventDate.isBlank()) return null
    return runCatching {
        val dateTimeStr = if (eventTime.isNotBlank()) "$eventDate $eventTime" else "$eventDate 12:00 AM"
        val sdf = java.text.SimpleDateFormat("dd MMM yyyy h:mm a", java.util.Locale.getDefault())
        sdf.parse(dateTimeStr)?.time
    }.getOrNull()
}

private fun computeMeetingCountdown(eventDate: String, eventTime: String): Pair<String?, Boolean> {
    val meetingMillis = parseMeetingMillis(eventDate, eventTime) ?: return null to false
    val diffMillis = meetingMillis - System.currentTimeMillis()
    return when {
        diffMillis <= 0L -> "LIVE" to true
        diffMillis <= 24L * 60L * 60L * 1000L -> {
            val totalMinutes = diffMillis / 60_000L
            val hours = totalMinutes / 60L
            val minutes = totalMinutes % 60L
            val text = if (hours > 0) "In ${hours}h ${minutes}m" else "In ${minutes}m"
            text to false
        }
        else -> null to false
    }
}
