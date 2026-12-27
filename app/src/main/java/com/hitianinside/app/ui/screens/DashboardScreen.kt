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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.automirrored.rounded.EventNote
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ExitToApp
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PrivacyTip
import androidx.compose.material.icons.outlined.Settings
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
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Poll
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
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.hitianinside.app.R
import com.hitianinside.app.domain.model.ClubDomain
import com.hitianinside.app.domain.model.ClubEvent
import com.hitianinside.app.domain.model.ClubIdea
import com.hitianinside.app.domain.model.ClubPoll
import com.hitianinside.app.domain.model.ClubTask
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.HierarchyLevel
import com.hitianinside.app.domain.model.IdeaComment
import com.hitianinside.app.domain.model.LeadPosition
import com.hitianinside.app.domain.model.LeaveApplication
import com.hitianinside.app.domain.model.MeetingType
import com.hitianinside.app.domain.model.TaskCategory
import com.hitianinside.app.domain.model.TaskStatus
import com.hitianinside.app.domain.model.WorkflowStage

private enum class MoreDialogType {
    ACCOUNT, SETTINGS, PRIVACY_POLICY, ABOUT_APP, ADMIN_CONSOLE
}

private enum class MoreSubSection {
    NONE, MEETINGS, TEAM, LEAVE_APPLICATION, WORK_SHEET, POLLS, IDEAS
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    currentUser: ClubUser,
    users: List<ClubUser>,
    events: List<ClubEvent>,
    tasks: List<ClubTask>,
    leaves: List<LeaveApplication>,
    polls: List<ClubPoll>,
    ideas: List<ClubIdea>,
    onSignOut: () -> Unit,
    onCreateEvent: (String, String, MeetingType, String, String, String, String, List<String>) -> Unit,
    onCreateTask: (TaskCategory, String, String, String, String, String, String) -> Unit,
    onAssignMemberToTask: (ClubTask, ClubUser) -> Unit,
    onUnassignMemberFromTask: (ClubTask, String) -> Unit,
    onSubmitMyWork: (ClubTask) -> Unit,
    onMarkEventDone: (String) -> Unit,
    onDeleteUser: (String) -> Unit,
    onUpdateMemberDetails: (String, String, ClubDomain, HierarchyLevel, LeadPosition?) -> Unit,
    onDeleteEvent: (String) -> Unit,
    onDeleteTask: (String) -> Unit,
    onSubmitLeave: (String, String, String) -> Unit,
    onDeletePoll: (String) -> Unit = {},
    onDeleteLeave: (String) -> Unit = {},
    onDeleteIdea: (String) -> Unit = {},
    latestAppVersion: String = "1.0.0",
    onUpdateLatestAppVersion: (String) -> Unit = {},
    onUpdateLeaveStatus: (String, String) -> Unit = { _, _ -> },
    onCreatePoll: (String, List<String>, Long?) -> Unit,
    onMarkIdeaDone: (String) -> Unit = {},
    onVoteIdeaComment: (String, com.hitianinside.app.domain.model.IdeaComment, Int) -> Unit = { _, _, _ -> },
    onUpdateTaskDetails: (String, String, String, String, String, String) -> Unit = { _, _, _, _, _, _ -> },
    onTerminatePoll: (String) -> Unit = {},
    onVotePoll: (ClubPoll, Int) -> Unit,
    onCreateIdea: (String, String) -> Unit,
    observeIdeaComments: (String) -> kotlinx.coroutines.flow.Flow<List<IdeaComment>>,
    onAddIdeaComment: (String, String) -> Unit,
    onUploadProfilePhoto: (ByteArray, String, (Boolean) -> Unit) -> Unit,
    hasPasswordProvider: Boolean = true,
    onUpdatePassword: (String, (Result<Unit>) -> Unit) -> Unit = { _, cb -> cb(Result.success(Unit)) }
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var moreSubSection by remember { mutableStateOf(MoreSubSection.NONE) }
    var showCreateEventDialog by remember { mutableStateOf(false) }
    var showCreateTaskDialog by remember { mutableStateOf(false) }
    var selectedTaskForDetail by remember { mutableStateOf<ClubTask?>(null) }
    var selectedIdeaForDiscussion by remember { mutableStateOf<ClubIdea?>(null) }
    var moreMenuExpanded by remember { mutableStateOf(false) }
    var activeMoreDialog by remember { mutableStateOf<MoreDialogType?>(null) }

    val hierarchy = currentUser.hierarchyEnum()
    val isAdmin = hierarchy == HierarchyLevel.TEAM_DOMAIN_LEAD || currentUser.isSuperAdmin()

    BackHandler(enabled = selectedIdeaForDiscussion != null) {
        selectedIdeaForDiscussion = null
    }
    BackHandler(enabled = selectedIdeaForDiscussion == null && selectedTaskForDetail != null) {
        selectedTaskForDetail = null
    }
    BackHandler(enabled = selectedIdeaForDiscussion == null && selectedTaskForDetail == null && activeMoreDialog != null) {
        activeMoreDialog = null
    }
    BackHandler(enabled = selectedIdeaForDiscussion == null && selectedTaskForDetail == null && activeMoreDialog == null && selectedTab == 3 && moreSubSection != MoreSubSection.NONE) {
        moreSubSection = MoreSubSection.NONE
    }
    BackHandler(enabled = selectedIdeaForDiscussion == null && selectedTaskForDetail == null && activeMoreDialog == null && !(selectedTab == 3 && moreSubSection != MoreSubSection.NONE) && selectedTab != 0) {
        selectedTab = 0
    }

    selectedIdeaForDiscussion?.let { idea ->
        IdeaDiscussionPage(
            idea = idea,
            commentsFlow = observeIdeaComments(idea.id),
            currentUserUid = currentUser.uid,
            onVoteComment = { comment, voteVal -> onVoteIdeaComment(idea.id, comment, voteVal) },
            onAddComment = { text -> onAddIdeaComment(idea.id, text) },
            onBack = { selectedIdeaForDiscussion = null }
        )
        return
    }

    selectedTaskForDetail?.let { task ->
        val latestTask = tasks.find { it.id == task.id } ?: task
        TaskDetailPage(
            task = latestTask,
            currentUserUid = currentUser.uid,
            currentUser = currentUser,
            users = users,
            onBack = { selectedTaskForDetail = null },
            onAssignMember = { member -> onAssignMemberToTask(latestTask, member) },
            onUnassignMember = { uid -> onUnassignMemberFromTask(latestTask, uid) },
            onSubmitMyWork = { onSubmitMyWork(latestTask) },
            onUpdateTaskDetails = onUpdateTaskDetails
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
                hasPasswordProvider = hasPasswordProvider,
                onUpdatePassword = onUpdatePassword,
                onUpdateProfile = { name, domain, hierarchy, position ->
                    onUpdateMemberDetails(currentUser.uid, name, domain, hierarchy, position)
                },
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
                onUpdateMemberDetails = onUpdateMemberDetails,
                onDeleteEvent = onDeleteEvent,
                onDeleteTask = onDeleteTask,
                polls = polls,
                leaves = leaves,
                ideas = ideas,
                onDeletePoll = onDeletePoll,
                onDeleteLeave = onDeleteLeave,
                onDeleteIdea = onDeleteIdea,
                latestAppVersion = latestAppVersion,
                onUpdateLatestAppVersion = onUpdateLatestAppVersion,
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
            MoreSubSection.POLLS -> "Polls"
            MoreSubSection.IDEAS -> "Ideas"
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
                                onDismissRequest = { moreMenuExpanded = false },
                                offset = DpOffset(x = (-10).dp, y = 6.dp),
                                shape = RoundedCornerShape(16.dp),
                                containerColor = Color.White,
                                tonalElevation = 0.dp,
                                shadowElevation = 8.dp,
                                border = BorderStroke(1.dp, Color(0xFFEAE6E4)),
                                modifier = Modifier.width(214.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 6.dp, horizontal = 6.dp),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    OverflowMenuRow(
                                        icon = Icons.Outlined.Person,
                                        label = "Account",
                                        onClick = {
                                            moreMenuExpanded = false
                                            activeMoreDialog = MoreDialogType.ACCOUNT
                                        }
                                    )
                                    OverflowMenuRow(
                                        icon = Icons.Outlined.Settings,
                                        label = "Settings",
                                        onClick = {
                                            moreMenuExpanded = false
                                            activeMoreDialog = MoreDialogType.SETTINGS
                                        }
                                    )

                                    HorizontalDivider(
                                        color = Color(0xFFEAE6E4),
                                        thickness = 1.dp,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )

                                    OverflowMenuRow(
                                        icon = Icons.Outlined.PrivacyTip,
                                        label = "Privacy Policy",
                                        onClick = {
                                            moreMenuExpanded = false
                                            activeMoreDialog = MoreDialogType.PRIVACY_POLICY
                                        }
                                    )
                                    OverflowMenuRow(
                                        icon = Icons.Outlined.Info,
                                        label = "About App",
                                        onClick = {
                                            moreMenuExpanded = false
                                            activeMoreDialog = MoreDialogType.ABOUT_APP
                                        }
                                    )

                                    if (isAdmin) {
                                        HorizontalDivider(
                                            color = Color(0xFFEAE6E4),
                                            thickness = 1.dp,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                        OverflowMenuRow(
                                            icon = Icons.Outlined.AdminPanelSettings,
                                            label = "Admin Console",
                                            iconTint = Color(0xFF801313),
                                            textColor = Color(0xFF801313),
                                            containerColor = Color(0xFFFCEAEA).copy(alpha = 0.65f),
                                            isBold = true,
                                            onClick = {
                                                moreMenuExpanded = false
                                                activeMoreDialog = MoreDialogType.ADMIN_CONSOLE
                                            }
                                        )
                                    }

                                    HorizontalDivider(
                                        color = Color(0xFFEAE6E4),
                                        thickness = 1.dp,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                    OverflowMenuRow(
                                        icon = Icons.AutoMirrored.Outlined.ExitToApp,
                                        label = "Sign Out",
                                        iconTint = Color(0xFFB42318),
                                        textColor = Color(0xFFB42318),
                                        onClick = {
                                            moreMenuExpanded = false
                                            onSignOut()
                                        }
                                    )
                                }
                            }
                        }
                    }
                )
                HorizontalDivider(color = Color(0xFFEAE0DC), thickness = 1.dp)
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .background(Color.White)
                    .navigationBarsPadding()
            ) {
                HorizontalDivider(color = Color(0xFFEAE0DC), thickness = 1.dp)
                NavigationBar(
                    containerColor = Color.White,
                    tonalElevation = 0.dp,
                    windowInsets = WindowInsets(0, 0, 0, 0),
                    modifier = Modifier.height(62.dp)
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
                    polls = polls,
                    ideas = ideas,
                    onViewAllTasks = { selectedTab = 1 },
                    onTaskClick = { selectedTaskForDetail = it },
                    onViewAllMeetings = {
                        selectedTab = 3
                        moreSubSection = MoreSubSection.MEETINGS
                    },
                    onVotePoll = onVotePoll,
                    onViewAllPolls = {
                        selectedTab = 3
                        moreSubSection = MoreSubSection.POLLS
                    },
                    onOpenIdeaDiscussion = { selectedIdeaForDiscussion = it },
                    leaves = leaves,
                    onUpdateLeaveStatus = onUpdateLeaveStatus,
                    onOpenIdeasPage = {
                        selectedTab = 3
                        moreSubSection = MoreSubSection.IDEAS
                    },
                    latestAppVersion = latestAppVersion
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
                        pollsCount = polls.size,
                        ideasCount = ideas.size,
                        onOpenMeetings = { moreSubSection = MoreSubSection.MEETINGS },
                        onOpenTeam = { moreSubSection = MoreSubSection.TEAM },
                        onOpenLeaveApplication = { moreSubSection = MoreSubSection.LEAVE_APPLICATION },
                        onOpenWorkSheet = { moreSubSection = MoreSubSection.WORK_SHEET },
                        onOpenPolls = { moreSubSection = MoreSubSection.POLLS },
                        onOpenIdeas = { moreSubSection = MoreSubSection.IDEAS }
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
                        onSubmitLeave = onSubmitLeave,
                        onUpdateLeaveStatus = onUpdateLeaveStatus
                    )

                    MoreSubSection.WORK_SHEET -> WorkSheetPage(
                        users = users,
                        tasks = tasks,
                        onTaskClick = { selectedTaskForDetail = it }
                    )

                    MoreSubSection.POLLS -> PollsPage(
                        polls = polls,
                        currentUserUid = currentUser.uid,
                        onCreatePoll = onCreatePoll,
                        onTerminatePoll = onTerminatePoll,
                        users = users,
                        onVotePoll = onVotePoll
                    )

                    MoreSubSection.IDEAS -> IdeasPage(
                        ideas = ideas,
                        currentUserUid = currentUser.uid,
                        onCreateIdea = onCreateIdea,
                        onMarkIdeaDone = onMarkIdeaDone,
                        onOpenDiscussion = { selectedIdeaForDiscussion = it }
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
    polls: List<ClubPoll>,
    ideas: List<ClubIdea>,
    onViewAllTasks: () -> Unit,
    onTaskClick: (ClubTask) -> Unit,
    onViewAllMeetings: () -> Unit,
    onVotePoll: (ClubPoll, Int) -> Unit,
    onViewAllPolls: () -> Unit,
    onOpenIdeaDiscussion: (ClubIdea) -> Unit,
    leaves: List<LeaveApplication> = emptyList(),
    onUpdateLeaveStatus: (String, String) -> Unit = { _, _ -> },
    onOpenIdeasPage: () -> Unit,
    latestAppVersion: String = "1.0.0"
) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val currentAppVersion = remember {
        runCatching { ctx.packageManager.getPackageInfo(ctx.packageName, 0).versionName }.getOrNull() ?: "1.0.0"
    }
    val hasUpdate = latestAppVersion.isNotBlank() && latestAppVersion != currentAppVersion
    var showUpdateDialog by remember { mutableStateOf(false) }

    if (showUpdateDialog) {
        AlertDialog(
            onDismissRequest = { showUpdateDialog = false },
            containerColor = Color.White,
            title = { Text("Update Available (v$latestAppVersion)", fontWeight = FontWeight.Bold, color = Color(0xFF800000)) },
            text = {
                Text(
                    "A newer version (v$latestAppVersion) of Maroon is available. Please download and install the latest APK from the HITian Inside WhatsApp group.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF2B1A1A)
                )
            },
            confirmButton = {
                Button(onClick = { showUpdateDialog = false }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF800000))) {
                    Text("Got it", color = Color.White)
                }
            }
        )
    }

    val myTasks = remember(tasks, currentUser.uid) {
        tasks.filter {
            currentUser.uid in it.domainAssignees.keys &&
                    it.statusEnum() != TaskStatus.COMPLETED &&
                    it.workflowStageEnum() != WorkflowStage.POSTED
        }
    }
    val pendingCount = myTasks.size
    val upcomingEvents = remember(events) {
        val now = System.currentTimeMillis()
        events.filter {
            val millis = parseMeetingMillis(it.eventDate, it.eventTime)
            !it.isCompleted && (millis == null || millis >= now)
        }.sortedBy { parseMeetingMillis(it.eventDate, it.eventTime) ?: Long.MAX_VALUE }
    }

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
                val isCompleted =
                    task.statusEnum() == TaskStatus.COMPLETED || task.workflowStageEnum() == WorkflowStage.POSTED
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

        // Polls on Dashboard
        polls.firstOrNull()?.let { latestPoll ->
            item {
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Latest Poll",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1112)
                    )
                    TextButton(
                        onClick = onViewAllPolls,
                        modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                    ) {
                        Text("See All", fontWeight = FontWeight.SemiBold)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                PollCard(
                    poll = latestPoll,
                    currentUserUid = currentUser.uid,
                    onVote = { idx -> onVotePoll(latestPoll, idx) }
                )
            }
        }

        // Pending Leave Approvals (Leads, Domain Seniors & Admins/Developers)
        val isLeaveApprover = currentUser.hierarchyLevel.contains("Lead", ignoreCase = true) ||
                currentUser.hierarchyLevel.contains("Senior", ignoreCase = true) ||
                currentUser.hierarchyLevel.contains("Developer", ignoreCase = true) ||
                currentUser.domain.contains("Developer", ignoreCase = true) ||
                currentUser.email.equals("jcsyan7@gmail.com", ignoreCase = true)
        val pendingLeaves = leaves.filter { it.status.equals("Pending", ignoreCase = true) }
        if (isLeaveApprover && pendingLeaves.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Pending Leave Approvals (${pendingLeaves.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    pendingLeaves.forEach { leave ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "${leave.userName} \u2022 ${leave.fromDate} to ${leave.toDate}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF800000)
                                )
                                Text(
                                    text = leave.reason,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF5C4A4D)
                                )
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Button(
                                        onClick = { onUpdateLeaveStatus(leave.id, "Approved") },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E7E34)),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Approve", color = Color.White, fontWeight = FontWeight.SemiBold)
                                    }
                                    OutlinedButton(
                                        onClick = { onUpdateLeaveStatus(leave.id, "Rejected") },
                                        border = BorderStroke(1.dp, Color(0xFFB42318)),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Reject", color = Color(0xFFB42318), fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        val activeApprovedLeaves = leaves.filter { it.status.equals("Approved", ignoreCase = true) }
        if (isLeaveApprover && activeApprovedLeaves.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Active Leaves (${activeApprovedLeaves.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    activeApprovedLeaves.forEach { leave ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${leave.userName} \u2022 ${leave.fromDate} to ${leave.toDate}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1E7E34)
                                    )
                                    if (leave.reviewedByName.isNotBlank()) {
                                        Text(
                                            text = "Approved by ${leave.reviewedByName}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFF5C4A4D)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Submit Your Idea on Dashboard
        item {
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ideas & Suggestions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112)
                )
                TextButton(
                    onClick = onOpenIdeasPage,
                    modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                ) {
                    Text("See All", fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            val latestIdea = ideas.firstOrNull { !it.isDone }
            Card(
                onClick = {
                    if (latestIdea != null) onOpenIdeaDiscussion(latestIdea) else onOpenIdeasPage()
                },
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
                        color = Color(0xFFFCEAEA),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = Color(0xFF801313))
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = latestIdea?.title ?: "Submit Your Idea",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1112),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (latestIdea != null) "Tap to join the discussion" else "Share a suggestion with the club",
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
    var debouncedQuery by remember { mutableStateOf("") }
    val filterLabels = listOf("All", "Active", "Completed")

    LaunchedEffect(searchQuery) {
        kotlinx.coroutines.delay(300L)
        debouncedQuery = searchQuery
    }

    val usersById = remember(users) { users.associateBy { it.uid } }
    val filteredTasks = remember(tasks, selectedFilter, debouncedQuery) {
        tasks.filter { task ->
            val isDone = task.workflowStageEnum() == WorkflowStage.POSTED
            val matchesFilter = when (selectedFilter) {
                1 -> !isDone
                2 -> isDone
                else -> true
            }
            val matchesSearch = debouncedQuery.isBlank() ||
                    task.title.contains(debouncedQuery, ignoreCase = true) ||
                    task.organisingBody.contains(debouncedQuery, ignoreCase = true)
            matchesFilter && matchesSearch
        }
    }

    val activeCount = remember(tasks) {
        tasks.count { it.workflowStageEnum() != WorkflowStage.POSTED }
    }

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
                                        val memberUser = usersById[uid]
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

    val sortedEvents = remember(events) {
        events.sortedBy { parseMeetingMillis(it.eventDate, it.eventTime) ?: Long.MAX_VALUE }
    }
    val filteredEvents = remember(sortedEvents, selectedFilter) {
        val now = System.currentTimeMillis()
        when (selectedFilter) {
            0 -> sortedEvents.filter {
                val millis = parseMeetingMillis(it.eventDate, it.eventTime)
                !it.isCompleted && (millis == null || millis >= now)
            }

            1 -> sortedEvents.filter {
                val millis = parseMeetingMillis(it.eventDate, it.eventTime)
                it.isCompleted || (millis != null && millis < now)
            }

            else -> sortedEvents
        }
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
                                                    tint = if (event.isCompleted) Color(0xFF1E7E34) else Color(
                                                        0xFF7F0000
                                                    ),
                                                    modifier = Modifier.size(12.dp)
                                                )
                                                Text(
                                                    text = pillText,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = if (event.isCompleted) Color(0xFF1E7E34) else Color(
                                                        0xFF7F0000
                                                    )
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
                    val avatarBorder = when (user.hierarchyEnum()) {
                        HierarchyLevel.TEAM_DOMAIN_LEAD -> BorderStroke(2.5.dp, Color(0xFFE5A823))
                        HierarchyLevel.DOMAIN_SENIOR -> BorderStroke(2.dp, Color(0xFF800000))
                        else -> null
                    }
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFFCEAEA),
                        border = avatarBorder,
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
                            val isLead = user.hierarchyEnum() == HierarchyLevel.TEAM_DOMAIN_LEAD
                            Image(
                                painter = painterResource(id = if (isLead) R.drawable.ic_team_lead else domainIconRes),
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            val subLabel = if (isLead) {
                                user.positionEnum()?.displayName ?: "Team & Domain Lead"
                            } else {
                                user.domainEnum().displayName
                            }
                            Text(
                                text = subLabel,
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
                            Icon(
                                Icons.Rounded.Email,
                                contentDescription = null,
                                tint = Color(0xFF801313),
                                modifier = Modifier.size(18.dp)
                            )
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
    pollsCount: Int,
    ideasCount: Int,
    onOpenMeetings: () -> Unit,
    onOpenTeam: () -> Unit,
    onOpenLeaveApplication: () -> Unit,
    onOpenWorkSheet: () -> Unit,
    onOpenPolls: () -> Unit,
    onOpenIdeas: () -> Unit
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
                icon = Icons.Rounded.Poll,
                title = "Polls",
                subtitle = "$pollsCount active poll(s) • Vote & create polls",
                onClick = onOpenPolls
            )
        }
        item {
            MoreHubCard(
                icon = Icons.Rounded.Lightbulb,
                title = "Ideas",
                subtitle = "$ideasCount topic(s) • Share suggestions & discuss",
                onClick = onOpenIdeas
            )
        }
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
                icon = Icons.AutoMirrored.Rounded.EventNote,
                title = "Leave Application",
                subtitle = "$leavesCount application(s) • Request time off",
                onClick = onOpenLeaveApplication
            )
        }
        item {
            MoreHubCard(
                icon = Icons.AutoMirrored.Rounded.Assignment,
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
    onSubmitLeave: (String, String, String) -> Unit,
    onDeletePoll: (String) -> Unit = {},
    onDeleteLeave: (String) -> Unit = {},
    onDeleteIdea: (String) -> Unit = {},
    latestAppVersion: String = "1.0.0",
    onUpdateLatestAppVersion: (String) -> Unit = {},
    onUpdateLeaveStatus: (String, String) -> Unit = { _, _ -> }
) {
    var showApplyDialog by remember { mutableStateOf(false) }
    var fromDate by remember { mutableStateOf("") }
    var toDate by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var pickFrom by remember { mutableStateOf(false) }
    var pickTo by remember { mutableStateOf(false) }

    val myLeaves = remember(leaves, currentUser.name) {
        leaves.filter { it.userName == currentUser.name }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Button(
                onClick = { showApplyDialog = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF800000),
                    contentColor = Color(0xFFFFF8F1)
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Apply for Leave", fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleSmall)
            }
        }

        item {
            Text(
                text = "My Leaves",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2B1A1A),
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        if (myLeaves.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Text(
                        text = "No leave applications submitted yet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF5C4A4D),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            items(myLeaves, key = { it.id }) { leave ->
                val statusIconRes = when {
                    leave.status.equals(
                        "Approved",
                        ignoreCase = true
                    ) -> com.hitianinside.app.R.drawable.ic_leave_approved

                    leave.status.equals(
                        "Rejected",
                        ignoreCase = true
                    ) -> com.hitianinside.app.R.drawable.ic_leave_rejected

                    else -> com.hitianinside.app.R.drawable.ic_leave_pending
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "${leave.fromDate} to ${leave.toDate}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF800000)
                            )
                            Text(
                                text = leave.reason,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF5C4A4D)
                            )
                            Text(
                                text = if (leave.reviewedByName.isNotBlank()) "${leave.status} by ${leave.reviewedByName}" else leave.status,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF2B1A1A)
                            )
                        }
                        Image(
                            painter = painterResource(id = statusIconRes),
                            contentDescription = leave.status,
                            modifier = Modifier.size(56.dp)
                        )
                    }
                }
            }
        }
        val isLeaveApprover = currentUser.hierarchyLevel.contains("Lead", ignoreCase = true) ||
                currentUser.hierarchyLevel.contains("Senior", ignoreCase = true) ||
                currentUser.hierarchyLevel.contains("Developer", ignoreCase = true) ||
                currentUser.domain.contains("Developer", ignoreCase = true) ||
                currentUser.email.equals("jcsyan7@gmail.com", ignoreCase = true)

        if (isLeaveApprover && leaves.isNotEmpty()) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "All Leaves Applied (${leaves.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2B1A1A)
                )
            }
            items(leaves, key = { "all_${it.id}" }) { leave ->
                val statusIconRes = when {
                    leave.status.equals(
                        "Approved",
                        ignoreCase = true
                    ) -> com.hitianinside.app.R.drawable.ic_leave_approved

                    leave.status.equals(
                        "Rejected",
                        ignoreCase = true
                    ) -> com.hitianinside.app.R.drawable.ic_leave_rejected

                    else -> com.hitianinside.app.R.drawable.ic_leave_pending
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text(leave.userName, fontWeight = FontWeight.Bold, color = Color(0xFF1A1112))
                                Text(
                                    "${leave.fromDate} to ${leave.toDate}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF800000)
                                )
                                Text(
                                    leave.reason,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF5C4A4D)
                                )
                                Text(
                                    text = if (leave.reviewedByName.isNotBlank()) "${leave.status} by ${leave.reviewedByName}" else leave.status,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF2B1A1A)
                                )
                            }
                            Image(
                                painter = painterResource(id = statusIconRes),
                                contentDescription = leave.status,
                                modifier = Modifier.size(48.dp)
                            )
                        }
                        if (leave.status.equals("Pending", ignoreCase = true)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Button(
                                    onClick = { onUpdateLeaveStatus(leave.id, "Approved") },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E7E34)),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) { Text("Approve", color = Color.White) }
                                OutlinedButton(
                                    onClick = { onUpdateLeaveStatus(leave.id, "Rejected") },
                                    border = BorderStroke(1.dp, Color(0xFFB42318)),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) { Text("Reject", color = Color(0xFFB42318)) }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showApplyDialog) {
        AlertDialog(
            onDismissRequest = { showApplyDialog = false },
            containerColor = Color.White,
            title = {
                Text("Apply for Leave", fontWeight = FontWeight.Bold, color = Color(0xFF800000))
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = fromDate,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("From Date") },
                        placeholder = { Text("Select start date") },
                        trailingIcon = {
                            IconButton(onClick = { pickFrom = true }) {
                                Image(
                                    painter = painterResource(id = com.hitianinside.app.R.drawable.ic_date_picker),
                                    contentDescription = "Pick From Date",
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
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
                                Image(
                                    painter = painterResource(id = com.hitianinside.app.R.drawable.ic_date_picker),
                                    contentDescription = "Pick To Date",
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = reason,
                        onValueChange = { reason = it },
                        label = { Text("Reason") },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSubmitLeave(fromDate, toDate, reason)
                        fromDate = ""
                        toDate = ""
                        reason = ""
                        showApplyDialog = false
                    },
                    enabled = fromDate.isNotBlank() && toDate.isNotBlank() && reason.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF800000))
                ) {
                    Text("Submit")
                }
            },
            dismissButton = {
                TextButton(onClick = { showApplyDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (pickFrom || pickTo) {
        MaroonDatePickerDialog(
            initialDateString = if (pickFrom) fromDate else toDate,
            onDismiss = { pickFrom = false; pickTo = false },
            onDateSelected = { formatted, _ ->
                if (pickFrom) fromDate = formatted else toDate = formatted
                pickFrom = false
                pickTo = false
            }
        )
    }
}

@Composable
private fun WorkSheetPage(
    users: List<ClubUser>,
    tasks: List<ClubTask>,
    onTaskClick: (ClubTask) -> Unit
) {
    var monthOffset by remember { mutableIntStateOf(0) }
    var expandedUserUid by remember { mutableStateOf<String?>(null) }

    val targetCal = remember(monthOffset) {
        java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.DAY_OF_MONTH, 1)
            add(java.util.Calendar.MONTH, monthOffset)
        }
    }
    val targetYear = targetCal.get(java.util.Calendar.YEAR)
    val targetMonth = targetCal.get(java.util.Calendar.MONTH)
    val monthTitle = remember(monthOffset) {
        java.text.SimpleDateFormat("MMMM yyyy", java.util.Locale.getDefault()).format(targetCal.time)
    }

    val memberStats = remember(users, tasks, targetYear, targetMonth) {
        val cal = java.util.Calendar.getInstance()
        val dateFormat = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())

        fun matchesTargetMonth(millis: Long): Boolean {
            cal.timeInMillis = millis
            return cal.get(java.util.Calendar.YEAR) == targetYear &&
                    cal.get(java.util.Calendar.MONTH) == targetMonth
        }

        fun taskMonthMatches(task: ClubTask, uid: String): Boolean {
            val subMillis = task.submittedMembers[uid]
            if (subMillis != null && subMillis > 0L) return matchesTargetMonth(subMillis)
            val parsedEventMillis = runCatching {
                if (task.eventDate.isNotBlank()) dateFormat.parse(task.eventDate)?.time else null
            }.getOrNull()
            return matchesTargetMonth(parsedEventMillis ?: task.createdAtMillis)
        }

        users.map { user ->
            val submittedInMonth = tasks.filter { task ->
                user.uid in task.submittedMembers.keys && taskMonthMatches(task, user.uid)
            }
            val assignedInMonth = tasks.filter { task ->
                user.uid in task.domainAssignees.keys && taskMonthMatches(task, user.uid)
            }
            Triple(user, submittedInMonth, assignedInMonth)
        }.sortedWith(
            compareByDescending<Triple<ClubUser, List<ClubTask>, List<ClubTask>>> { it.second.size }
                .thenByDescending { it.third.size }
                .thenBy { it.first.name }
        )
    }

    val maxSubmissions = remember(memberStats) {
        maxOf(1, memberStats.maxOfOrNull { it.second.size } ?: 1)
    }
    val totalSubmissions = remember(memberStats) {
        memberStats.sumOf { it.second.size }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFEAE0DC))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { monthOffset-- }) {
                        Icon(Icons.Rounded.ChevronLeft, contentDescription = "Previous Month")
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = monthTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1112)
                        )
                        Text(
                            text = "$totalSubmissions work submission(s) this month",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF801313)
                        )
                    }
                    IconButton(onClick = { monthOffset++ }) {
                        Icon(Icons.Rounded.ChevronRight, contentDescription = "Next Month")
                    }
                }
            }
        }

        if (memberStats.isEmpty()) {
            item {
                EmptyState("No members found.")
            }
        } else {
            items(memberStats, key = { it.first.uid }) { (user, submittedTasks, assignedTasks) ->
                val isExpanded = expandedUserUid == user.uid
                val workCount = submittedTasks.size
                val initials = user.name
                    .split(" ")
                    .filter { it.isNotBlank() }
                    .take(2)
                    .joinToString("") { it.first().uppercase() }
                    .ifBlank { "M" }

                Card(
                    onClick = {
                        expandedUserUid = if (isExpanded) null else user.uid
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFEDE4E0))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color(0xFFFCEAEA),
                                modifier = Modifier.size(42.dp)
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
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF801313)
                                        )
                                    }
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = user.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1A1112),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${user.domainEnum().displayName} • ${assignedTasks.size} assigned",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF5C4A4D),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (workCount > 0) Color(0xFFFCEAEA) else Color(0xFFF5EFEA)
                            ) {
                                Text(
                                    text = if (workCount == 1) "1 done" else "$workCount done",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (workCount > 0) Color(0xFF801313) else Color(0xFF8C7A7C),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        LinearProgressIndicator(
                            progress = { workCount.toFloat() / maxSubmissions.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(RoundedCornerShape(50)),
                            color = if (workCount > 0) Color(0xFF801313) else Color(0xFFD8C5C2),
                            trackColor = Color(0xFFF0E8E4)
                        )

                        if (isExpanded) {
                            HorizontalDivider(color = Color(0xFFF0E8E4))
                            if (submittedTasks.isEmpty()) {
                                Text(
                                    text = "No submitted work in $monthTitle.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF8C7A7C)
                                )
                            } else {
                                submittedTasks.forEach { task ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { onTaskClick(task) }
                                            .padding(vertical = 4.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = task.title,
                                                style = MaterialTheme.typography.bodySmall,
                                                fontWeight = FontWeight.SemiBold,
                                                color = Color(0xFF1A1112)
                                            )
                                            Text(
                                                text = "${task.categoryEnum().displayName} • ${task.workflowStageEnum().displayName}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFF5C4A4D)
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.Rounded.ChevronRight,
                                            contentDescription = null,
                                            tint = Color(0xFF9E8A8C),
                                            modifier = Modifier.size(18.dp)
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
    currentUser: ClubUser? = null,
    users: List<ClubUser>,
    onBack: () -> Unit,
    onAssignMember: (ClubUser) -> Unit,
    onUnassignMember: (String) -> Unit,
    onSubmitMyWork: () -> Unit,
    onUpdateTaskDetails: (String, String, String, String, String, String) -> Unit = { _, _, _, _, _, _ -> }
) {
    val isDone = task.workflowStageEnum() == WorkflowStage.POSTED
    val semanticGreen = Color(0xFF1E7E34)
    val isCurrentUserAssigned = currentUserUid in task.domainAssignees.keys
    val hasCurrentUserSubmitted = currentUserUid in task.submittedMembers.keys
    var showEditTaskDialog by remember { mutableStateOf(false) }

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
                    },
                    actions = {
                        IconButton(onClick = { showEditTaskDialog = true }) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "Edit Details",
                                tint = Color(0xFF800000)
                            )
                        }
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

            if (showEditTaskDialog) {
                var editTitle by remember { mutableStateOf(task.title) }
                var editOrg by remember { mutableStateOf(task.organisingBody) }
                var editVenue by remember { mutableStateOf(task.venue) }
                var editDate by remember { mutableStateOf(task.eventDate) }
                var editTime by remember { mutableStateOf(task.eventTime) }

                AlertDialog(
                    onDismissRequest = { showEditTaskDialog = false },
                    containerColor = Color.White,
                    title = {
                        Text("Edit Task Details", fontWeight = FontWeight.Bold, color = Color(0xFF800000))
                    },
                    text = {
                        Column(
                            modifier = Modifier.verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = editTitle,
                                onValueChange = { editTitle = it },
                                label = { Text("Title") },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = editOrg,
                                onValueChange = { editOrg = it },
                                label = { Text("Organising Body") },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = editVenue,
                                onValueChange = { editVenue = it },
                                label = { Text("Venue") },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = editDate,
                                onValueChange = { editDate = it },
                                label = { Text("Date") },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = editTime,
                                onValueChange = { editTime = it },
                                label = { Text("Time") },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                onUpdateTaskDetails(
                                    task.id,
                                    editTitle.trim(),
                                    editOrg.trim(),
                                    editVenue.trim(),
                                    editDate.trim(),
                                    editTime.trim()
                                )
                                showEditTaskDialog = false
                            },
                            enabled = editTitle.isNotBlank(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF800000))
                        ) {
                            Text("Save")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showEditTaskDialog = false }) {
                            Text("Cancel")
                        }
                    }
                )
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
            WorkflowProgressStepperCard(task = task, allUsers = users)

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

            val activeUser = currentUser ?: users.find { it.uid == currentUserUid }
            val isDevUser = activeUser?.hierarchyLevel?.contains("Developer", ignoreCase = true) == true ||
                    activeUser?.hierarchyLevel?.contains("Lead", ignoreCase = true) == true ||
                    activeUser?.domain?.contains("Developer", ignoreCase = true) == true ||
                    activeUser?.email.equals("jcsyan7@gmail.com", ignoreCase = true)
            val isPrUser = activeUser?.domain?.contains("Public Relation", ignoreCase = true) == true
            val isPrOrDeveloper = true

            // 3. Slot-Based Domain Assignment (PR associated with task + Developer only)
            if (isPrOrDeveloper) {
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
                                    it.hierarchyEnum() != HierarchyLevel.TEAM_DOMAIN_LEAD &&
                                        it.domainEnum() == domain &&
                                        it.uid !in task.domainAssignees.keys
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
                                            }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun WorkflowProgressStepperCard(task: ClubTask, allUsers: List<ClubUser> = emptyList()) {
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

    var showWorkflowChecklistModal by remember { mutableStateOf(false) }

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "WORKFLOW PROGRESS",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5C4A4D)
                )
                TextButton(
                    onClick = { showWorkflowChecklistModal = true },
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                    modifier = Modifier.height(28.dp)
                ) {
                    Text(
                        text = "Open",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF801313)
                    )
                }
            }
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

    if (showWorkflowChecklistModal) {
        val usersByUid = remember(allUsers) { allUsers.associateBy { it.uid } }
        val assignedMembers = remember(task.domainAssignees, usersByUid) {
            task.domainAssignees.entries
                .filter { it.key.isNotBlank() }
                .map { (uid, domainValue) ->
                    val user = usersByUid[uid]
                    val displayName = user?.name?.takeIf { it.isNotBlank() } ?: "Club Member"
                    val domain = domainValue.takeIf { it.isNotBlank() } ?: user?.domain.orEmpty().ifBlank { "Member" }
                    val photoUrl = user?.photoUrl.orEmpty()
                    val initials = displayName
                        .split(" ")
                        .filter { it.isNotBlank() }
                        .take(2)
                        .joinToString("") { it.first().uppercaseChar().toString() }
                        .ifEmpty { "CM" }
                    listOf(uid, displayName, domain, photoUrl, initials)
                }
        }
        var memberStates by remember(task.id, task.domainAssignees, task.submittedMembers) {
            mutableStateOf(
                assignedMembers.associate { item ->
                    val uid = item[0]
                    val isSubmitted = task.submittedMembers.containsKey(uid)
                    uid to listOf(
                        true, // Assigned
                        isSubmitted, // Submitted
                        isSubmitted && task.workflowStageEnum() != WorkflowStage.COVERAGE, // Sent for Verification
                        task.statusEnum() == TaskStatus.COMPLETED // Verification Done
                    )
                }
            )
        }
        var postDone by remember(task.id, task.status) {
            mutableStateOf(task.statusEnum() == TaskStatus.COMPLETED)
        }
        val stageLabels = listOf("Assigned", "Submitted", "Sent for Verification", "Verification Done")
        val totalChecks = assignedMembers.size * 4 + 1
        val completedChecks = memberStates.values.sumOf { list -> list.count { it } } + if (postDone) 1 else 0
        val scrollState = rememberScrollState()
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

        ModalBottomSheet(
            onDismissRequest = { showWorkflowChecklistModal = false },
            sheetState = sheetState,
            containerColor = Color(0xFFFFF8F1),
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            dragHandle = {
                Box(
                    modifier = Modifier
                        .padding(top = 12.dp, bottom = 4.dp)
                        .width(40.dp)
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD8C4BF))
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                // Sticky Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Workflow Checklist",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF800000)
                        )
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = Color(0xFFE5A823).copy(alpha = 0.22f),
                            border = BorderStroke(1.dp, Color(0xFFE5A823))
                        ) {
                            Text(
                                text = "$completedChecks/$totalChecks done",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2B1A1A),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    IconButton(
                        onClick = { showWorkflowChecklistModal = false },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close",
                            tint = Color(0xFF2B1A1A),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                if (scrollState.value > 0) {
                    HorizontalDivider(color = Color(0xFFE5D4CF), thickness = 1.dp)
                }

                // Scrollable Content
                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .fillMaxWidth()
                        .verticalScroll(scrollState)
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (assignedMembers.isEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color(0xFFF6E1DC).copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, Color(0xFFE5C9C2)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "No members assigned to this task yet.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF5C4A4D),
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    } else {
                        assignedMembers.forEach { item ->
                            val uid = item[0]
                            val displayName = item[1]
                            val domain = item[2]
                            val photoUrl = item[3]
                            val initials = item[4]
                            val checks = memberStates[uid] ?: listOf(true, false, false, false)
                            val memberDone = checks.count { it }
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = Color(0xFFF6E1DC).copy(alpha = 0.5f),
                                border = BorderStroke(1.dp, Color(0xFFE5C9C2)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    // Member Header Row
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            if (photoUrl.isNotBlank()) {
                                                coil.compose.AsyncImage(
                                                    model = photoUrl,
                                                    contentDescription = displayName,
                                                    contentScale = ContentScale.Crop,
                                                    modifier = Modifier
                                                        .size(36.dp)
                                                        .clip(CircleShape)
                                                )
                                            } else {
                                                Surface(
                                                    shape = CircleShape,
                                                    color = Color(0xFF800000),
                                                    modifier = Modifier.size(36.dp)
                                                ) {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        Text(
                                                            text = initials,
                                                            style = MaterialTheme.typography.labelMedium,
                                                            fontWeight = FontWeight.Bold,
                                                            color = Color(0xFFFFF8F1)
                                                        )
                                                    }
                                                }
                                            }
                                            Column {
                                                Text(
                                                    text = displayName,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFF2B1A1A)
                                                )
                                                Text(
                                                    text = domain,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = Color(0xFF5C4A4D)
                                                )
                                            }
                                        }
                                        Surface(
                                            shape = RoundedCornerShape(999.dp),
                                            color = if (memberDone == 4) Color(0xFFE5A823).copy(alpha = 0.28f) else Color(0xFFFFF8F1),
                                            border = BorderStroke(
                                                1.dp,
                                                if (memberDone == 4) Color(0xFFE5A823) else Color(0xFFE0C5BF)
                                            )
                                        ) {
                                            Text(
                                                text = "$memberDone/4",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF2B1A1A),
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }

                                    // 4 Stage Checkboxes
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        stageLabels.forEachIndexed { idx, label ->
                                            val isChecked = checks[idx]
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = if (isChecked) Color(0xFF800000).copy(alpha = 0.08f) else Color(0xFFFFF8F1).copy(alpha = 0.7f),
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .clickable {
                                                        val updated = checks.toMutableList()
                                                        updated[idx] = !updated[idx]
                                                        memberStates = memberStates + (uid to updated)
                                                    }
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(horizontal = 8.dp, vertical = 4.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    AnimatedPollCheckbox(
                                                        checked = isChecked,
                                                        modifier = Modifier.size(24.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(12.dp))
                                                    Text(
                                                        text = label,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        fontWeight = if (isChecked) FontWeight.SemiBold else FontWeight.Normal,
                                                        color = Color(0xFF2B1A1A)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Overall Level Card
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0xFFF6E1DC),
                        border = BorderStroke(1.5.dp, Color(0xFFE5A823)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Overall Level",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF800000)
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (postDone) Color(0xFF800000).copy(alpha = 0.08f) else Color(0xFFFFF8F1).copy(alpha = 0.75f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { postDone = !postDone }
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    AnimatedPollCheckbox(
                                        checked = postDone,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = "Post Done",
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF2B1A1A)
                                        )
                                        Text(
                                            text = "Unlocks after member verification is complete.",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFF5C4A4D)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Pinned Bottom Action Bar
                HorizontalDivider(color = Color(0xFFE5D4CF), thickness = 1.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { showWorkflowChecklistModal = false }) {
                        Text(
                            text = "Cancel",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF5C4A4D)
                        )
                    }
                    Button(
                        onClick = { showWorkflowChecklistModal = false },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF800000),
                            contentColor = Color(0xFFFFF8F1)
                        )
                    ) {
                        Text(
                            text = "Done",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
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

@Composable
private fun OverflowMenuRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    iconTint: Color = Color(0xFF5C4A4D),
    textColor: Color = Color(0xFF1A1112),
    containerColor: Color = Color.Transparent,
    isBold: Boolean = false,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = containerColor,
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 44.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(19.dp)
            )
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = if (isBold) FontWeight.SemiBold else FontWeight.Medium,
                color = textColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
