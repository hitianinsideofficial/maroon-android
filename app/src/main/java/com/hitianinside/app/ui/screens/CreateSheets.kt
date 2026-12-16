package com.hitianinside.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.EventNote
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Title
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.hitianinside.app.R
import com.hitianinside.app.data.model.ClubDomain
import com.hitianinside.app.data.model.ClubUser
import com.hitianinside.app.data.model.MeetingType
import com.hitianinside.app.data.model.TaskCategory

private val MaroonAccent = Color(0xFF801313)
private val BlushBg = Color(0xFFFCEAEA)
private val InputBorder = Color(0xFFE8DFDC)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MaroonBottomSheetShell(
    title: String,
    subtitle: String = "Fill in the details below",
    createEnabled: Boolean,
    onDismiss: () -> Unit,
    onCreate: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        containerColor = Color.White,
        dragHandle = { BottomSheetDefaults.DragHandle(color = Color(0xFFD8C5C2)) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
        ) {
            // Sticky Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 16.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1112)
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF5C4A4D)
                    )
                }
                Surface(
                    onClick = onDismiss,
                    shape = CircleShape,
                    color = Color(0xFFF5ECE8),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Close",
                            tint = Color(0xFF5C4A4D),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            HorizontalDivider(color = Color(0xFFEAE0DC))

            // Scrollable Body
            Column(
                modifier = Modifier
                    .weight(1f, fill = false)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                content = content
            )

            // Sticky Footer
            HorizontalDivider(color = Color(0xFFEAE0DC))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, InputBorder),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Cancel", color = Color(0xFF5C4A4D), fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = onCreate,
                    enabled = createEnabled,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaroonAccent,
                        disabledContainerColor = Color(0xFFE8D5D5)
                    ),
                    modifier = Modifier
                        .weight(1.4f)
                        .height(48.dp)
                ) {
                    Text("Create", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun maroonInputColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = MaroonAccent,
    unfocusedBorderColor = InputBorder,
    focusedLabelColor = MaroonAccent,
    cursorColor = MaroonAccent
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTaskSheet(
    onDismiss: () -> Unit,
    onConfirm: (TaskCategory, String, String, String, String, String, String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf(TaskCategory.EVENT) }
    var title by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var eventTime by remember { mutableStateOf("") }
    var organisingBody by remember { mutableStateOf("") }
    var venue by remember { mutableStateOf("") }
    var deadline by remember { mutableStateOf("") }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    val typeOptions = listOf(
        Triple(TaskCategory.POST, "Social Post", R.drawable.ic_task_post),
        Triple(TaskCategory.EVENT, "Event", R.drawable.ic_task_event),
        Triple(TaskCategory.INSIDE_EVENT, "Others", R.drawable.ic_task_other)
    )

    MaroonBottomSheetShell(
        title = "Create Task",
        subtitle = "Choose a type and fill in the task details",
        createEnabled = selectedCategory != TaskCategory.INSIDE_EVENT && title.isNotBlank(),
        onDismiss = onDismiss,
        onCreate = { onConfirm(selectedCategory, title, date, eventTime, organisingBody, venue, deadline) }
    ) {
        Text(
            text = "TASK TYPE",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5C4A4D)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            typeOptions.forEach { (category, label, iconRes) ->
                val isSelected = selectedCategory == category
                Surface(
                    onClick = { selectedCategory = category },
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) BlushBg else Color(0xFFFAF8F6),
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) MaroonAccent else InputBorder
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Image(
                            painter = painterResource(id = iconRes),
                            contentDescription = label,
                            modifier = Modifier.size(26.dp)
                        )
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) MaroonAccent else Color(0xFF5C4A4D),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        when (selectedCategory) {
            TaskCategory.EVENT -> {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Event Name") },
                    leadingIcon = { Icon(Icons.Rounded.Event, contentDescription = null, tint = MaroonAccent) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = maroonInputColors(),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = date,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Event Date") },
                        placeholder = { Text("Pick date") },
                        trailingIcon = {
                            IconButton(onClick = { showDatePicker = true }) {
                                Icon(Icons.Rounded.CalendarToday, contentDescription = "Pick Date", tint = MaroonAccent)
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = maroonInputColors(),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = eventTime,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Event Time") },
                        placeholder = { Text("Pick time") },
                        trailingIcon = {
                            IconButton(onClick = { showTimePicker = true }) {
                                Icon(Icons.Rounded.Schedule, contentDescription = "Pick Time", tint = MaroonAccent)
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = maroonInputColors(),
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = venue,
                    onValueChange = { venue = it },
                    label = { Text("Event Venue") },
                    leadingIcon = { Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = Color(0xFF5C4A4D)) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = maroonInputColors(),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = organisingBody,
                    onValueChange = { organisingBody = it },
                    label = { Text("Organising Body") },
                    leadingIcon = { Icon(Icons.Rounded.Business, contentDescription = null, tint = Color(0xFF5C4A4D)) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = maroonInputColors(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            TaskCategory.POST -> {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Post Name") },
                    leadingIcon = { Icon(Icons.Rounded.EventNote, contentDescription = null, tint = MaroonAccent) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = maroonInputColors(),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = date,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Post Date") },
                    placeholder = { Text("Select post date") },
                    trailingIcon = {
                        IconButton(onClick = { showDatePicker = true }) {
                            Icon(Icons.Rounded.CalendarToday, contentDescription = "Pick Date", tint = MaroonAccent)
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = maroonInputColors(),
                    modifier = Modifier.fillMaxWidth()
                )
                if (deadline.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = BlushBg,
                        border = BorderStroke(1.dp, Color(0xFFE4D5CF))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Schedule, contentDescription = null, tint = MaroonAccent, modifier = Modifier.size(16.dp))
                            Text(
                                text = "Auto Deadline: $deadline (1 day before Post Date)",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaroonAccent
                            )
                        }
                    }
                }
            }

            TaskCategory.INSIDE_EVENT -> {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFAF8F6),
                    border = BorderStroke(1.dp, InputBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Inside Events & Others — Coming soon!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF5C4A4D),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val sdf = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())
                        date = sdf.format(java.util.Date(millis))
                        if (selectedCategory == TaskCategory.POST) {
                            val oneDayBefore = millis - 24L * 60L * 60L * 1000L
                            deadline = sdf.format(java.util.Date(oneDayBefore))
                        }
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val timePickerState = rememberTimePickerState()
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Select Event Time") },
            text = { TimePicker(state = timePickerState) },
            confirmButton = {
                TextButton(onClick = {
                    val hour24 = timePickerState.hour
                    val minute = timePickerState.minute
                    val amPm = if (hour24 >= 12) "PM" else "AM"
                    val hour12 = when {
                        hour24 == 0 -> 12
                        hour24 > 12 -> hour24 - 12
                        else -> hour24
                    }
                    eventTime = String.format(java.util.Locale.getDefault(), "%d:%02d %s", hour12, minute, amPm)
                    showTimePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) { Text("Cancel") }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEventSheet(
    seniors: List<ClubUser>,
    onDismiss: () -> Unit,
    onConfirm: (String, String, MeetingType, String, String, String, String, List<String>) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var meetingType by remember { mutableStateOf(MeetingType.ONLINE) }
    var locationOrLink by remember { mutableStateOf("") }
    var eventDate by remember { mutableStateOf("") }
    var eventTime by remember { mutableStateOf("") }
    var selectedDomain by remember { mutableStateOf("GENERAL") }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    val selectedSeniors = remember { mutableStateListOf<String>() }

    val domainOptions = listOf("GENERAL" to "General") + ClubDomain.entries.map { it.name to it.shortCode }

    MaroonBottomSheetShell(
        title = "Create Meeting",
        subtitle = "Schedule an online or offline club meeting",
        createEnabled = title.isNotBlank(),
        onDismiss = onDismiss,
        onCreate = {
            onConfirm(
                title,
                description,
                meetingType,
                locationOrLink,
                eventDate,
                eventTime,
                selectedDomain,
                selectedSeniors.toList()
            )
        }
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Meeting Title") },
            leadingIcon = { Icon(Icons.Rounded.Title, contentDescription = null, tint = MaroonAccent) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = maroonInputColors(),
            modifier = Modifier.fillMaxWidth()
        )

        // 2-Option Segmented Toggle
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "MEETING MODE",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5C4A4D)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MeetingType.entries.forEach { type ->
                    val isSelected = meetingType == type
                    Surface(
                        onClick = { meetingType = type },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) BlushBg else Color(0xFFFAF8F6),
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) MaroonAccent else InputBorder
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = if (type == MeetingType.ONLINE) Icons.Rounded.Videocam else Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = if (isSelected) MaroonAccent else Color(0xFF5C4A4D),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = type.displayName,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) MaroonAccent else Color(0xFF5C4A4D)
                            )
                        }
                    }
                }
            }
        }

        OutlinedTextField(
            value = locationOrLink,
            onValueChange = { locationOrLink = it },
            label = { Text(if (meetingType == MeetingType.ONLINE) "Meeting Link" else "Venue") },
            placeholder = {
                Text(if (meetingType == MeetingType.ONLINE) "https://meet.google.com/..." else "e.g. Room 204 / Auditorium")
            },
            leadingIcon = {
                Icon(
                    imageVector = if (meetingType == MeetingType.ONLINE) Icons.Rounded.Link else Icons.Rounded.LocationOn,
                    contentDescription = null,
                    tint = MaroonAccent
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = maroonInputColors(),
            modifier = Modifier.fillMaxWidth()
        )

        // 2-Column 50/50 Schedule Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = eventDate,
                onValueChange = {},
                readOnly = true,
                label = { Text("Date") },
                placeholder = { Text("Pick date") },
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Rounded.CalendarToday, contentDescription = "Pick Date", tint = MaroonAccent)
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = maroonInputColors(),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = eventTime,
                onValueChange = {},
                readOnly = true,
                label = { Text("Time") },
                placeholder = { Text("Pick time") },
                trailingIcon = {
                    IconButton(onClick = { showTimePicker = true }) {
                        Icon(Icons.Rounded.Schedule, contentDescription = "Pick Time", tint = MaroonAccent)
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = maroonInputColors(),
                modifier = Modifier.weight(1f)
            )
        }

        // Domain Chips
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "DOMAIN",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF5C4A4D)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                domainOptions.forEach { (key, label) ->
                    val isSelected = selectedDomain == key
                    Surface(
                        onClick = { selectedDomain = key },
                        shape = RoundedCornerShape(50),
                        color = if (isSelected) MaroonAccent else Color(0xFFFAF8F6),
                        border = if (isSelected) null else BorderStroke(1.dp, InputBorder)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (isSelected) Color.White else Color(0xFF5C4A4D),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Multi-line Description
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Meeting Description") },
            placeholder = { Text("Agenda, talking points, or Urgent...") },
            minLines = 3,
            shape = RoundedCornerShape(12.dp),
            colors = maroonInputColors(),
            modifier = Modifier.fillMaxWidth()
        )

        // Assign Domain Seniors Cards
        if (seniors.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "ASSIGN DOMAIN SENIORS",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5C4A4D)
                )
                seniors.forEach { senior ->
                    val isSelected = senior.uid in selectedSeniors
                    val initials = senior.name
                        .split(" ")
                        .filter { it.isNotBlank() }
                        .take(2)
                        .joinToString("") { it.first().uppercase() }
                        .ifBlank { "S" }

                    Surface(
                        onClick = {
                            if (isSelected) selectedSeniors.remove(senior.uid)
                            else selectedSeniors.add(senior.uid)
                        },
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) BlushBg else Color(0xFFFAF8F6),
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) MaroonAccent else InputBorder
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color(0xFFF3DCD8),
                                modifier = Modifier.size(34.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    if (senior.photoUrl.isNotBlank()) {
                                        AsyncImage(
                                            model = senior.photoUrl,
                                            contentDescription = senior.name,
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
                                            color = MaroonAccent
                                        )
                                    }
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = senior.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1A1112)
                                )
                                Text(
                                    text = senior.domainEnum().displayName,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF5C4A4D)
                                )
                            }
                            if (isSelected) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaroonAccent,
                                    modifier = Modifier.size(22.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = "Selected",
                                            tint = Color.White,
                                            modifier = Modifier.size(14.dp)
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

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val sdf = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())
                        eventDate = sdf.format(java.util.Date(millis))
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val timePickerState = rememberTimePickerState()
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Select Time") },
            text = { TimePicker(state = timePickerState) },
            confirmButton = {
                TextButton(onClick = {
                    val hour24 = timePickerState.hour
                    val minute = timePickerState.minute
                    val amPm = if (hour24 >= 12) "PM" else "AM"
                    val hour12 = when {
                        hour24 == 0 -> 12
                        hour24 > 12 -> hour24 - 12
                        else -> hour24
                    }
                    eventTime = String.format(java.util.Locale.getDefault(), "%d:%02d %s", hour12, minute, amPm)
                    showTimePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) { Text("Cancel") }
            }
        )
    }
}
