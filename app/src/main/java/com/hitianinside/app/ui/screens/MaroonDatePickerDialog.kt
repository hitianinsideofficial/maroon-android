package com.hitianinside.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun MaroonDatePickerDialog(
    initialDateString: String = "",
    onDismiss: () -> Unit,
    onDateSelected: (formattedDate: String, millis: Long) -> Unit
) {
    val storageFormat = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }
    val headerFormat = remember { SimpleDateFormat("EEE, MMM d, yyyy", Locale.getDefault()) }
    val monthFormat = remember { SimpleDateFormat("MMMM yyyy", Locale.getDefault()) }

    val todayCal = remember {
        Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    var selectedMillis by remember {
        val parsed = runCatching {
            if (initialDateString.isNotBlank()) storageFormat.parse(initialDateString)?.time else null
        }.getOrNull()
        mutableStateOf(parsed ?: todayCal.timeInMillis)
    }

    var monthOffset by remember {
        val selCal = Calendar.getInstance().apply { timeInMillis = selectedMillis }
        val diff = (selCal.get(Calendar.YEAR) - todayCal.get(Calendar.YEAR)) * 12 +
            (selCal.get(Calendar.MONTH) - todayCal.get(Calendar.MONTH))
        mutableIntStateOf(diff)
    }

    var isManualInput by remember { mutableStateOf(false) }
    var manualText by remember { mutableStateOf(storageFormat.format(Date(selectedMillis))) }
    var manualError by remember { mutableStateOf<String?>(null) }

    val displayCal = remember(monthOffset) {
        (todayCal.clone() as Calendar).apply {
            set(Calendar.DAY_OF_MONTH, 1)
            add(Calendar.MONTH, monthOffset)
        }
    }
    val daysInMonth = displayCal.getActualMaximum(Calendar.DAY_OF_MONTH)
    val startDayOfWeek = displayCal.get(Calendar.DAY_OF_WEEK) - 1

    val selectedCal = remember(selectedMillis) {
        Calendar.getInstance().apply { timeInMillis = selectedMillis }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = Color.White,
            shadowElevation = 8.dp,
            border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 12.dp, top = 18.dp, bottom = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "SELECT DATE",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF801313)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = headerFormat.format(Date(selectedMillis)),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1112)
                        )
                    }
                    Surface(
                        onClick = {
                            isManualInput = !isManualInput
                            manualText = storageFormat.format(Date(selectedMillis))
                            manualError = null
                        },
                        shape = CircleShape,
                        color = Color(0xFFFCEAEA),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isManualInput) Icons.Rounded.CalendarToday else Icons.Rounded.Edit,
                                contentDescription = if (isManualInput) "Switch to calendar" else "Enter date manually",
                                tint = Color(0xFF801313),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
                HorizontalDivider(color = Color(0xFFEAE0DC))

                if (isManualInput) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = manualText,
                            onValueChange = {
                                manualText = it
                                manualError = null
                                runCatching { storageFormat.parse(it.trim()) }.getOrNull()?.let { d ->
                                    selectedMillis = d.time
                                }
                            },
                            label = { Text("Date (dd MMM yyyy)") },
                            placeholder = { Text("e.g. 25 Dec 2026") },
                            isError = manualError != null,
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF801313),
                                unfocusedBorderColor = Color(0xFFE8DFDC),
                                focusedLabelColor = Color(0xFF801313)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (manualError != null) {
                            Text(
                                text = manualError.orEmpty(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp)
                    ) {
                        // Month / Year Controls
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                onClick = { monthOffset = 0 },
                                shape = RoundedCornerShape(50),
                                color = Color(0xFFFAF6F4),
                                border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                            ) {
                                Text(
                                    text = monthFormat.format(displayCal.time),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1A1112),
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Surface(
                                    onClick = { monthOffset-- },
                                    shape = CircleShape,
                                    color = Color(0xFFFAF6F4),
                                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.ChevronLeft,
                                            contentDescription = "Previous month",
                                            tint = Color(0xFF1A1112)
                                        )
                                    }
                                }
                                Surface(
                                    onClick = { monthOffset++ },
                                    shape = CircleShape,
                                    color = Color(0xFFFAF6F4),
                                    border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.ChevronRight,
                                            contentDescription = "Next month",
                                            tint = Color(0xFF1A1112)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Weekday headers
                        Row(modifier = Modifier.fillMaxWidth()) {
                            listOf("S", "M", "T", "W", "T", "F", "S").forEach { day ->
                                Text(
                                    text = day,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF5C4A4D),
                                    modifier = Modifier.weight(1f),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Calendar Grid
                        val totalCells = startDayOfWeek + daysInMonth
                        val rows = (totalCells + 6) / 7
                        for (row in 0 until rows) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                for (col in 0 until 7) {
                                    val dayNum = row * 7 + col - startDayOfWeek + 1
                                    if (dayNum in 1..daysInMonth) {
                                        val cellCal = (displayCal.clone() as Calendar).apply {
                                            set(Calendar.DAY_OF_MONTH, dayNum)
                                        }
                                        val isSelected =
                                            cellCal.get(Calendar.YEAR) == selectedCal.get(Calendar.YEAR) &&
                                                cellCal.get(Calendar.DAY_OF_YEAR) == selectedCal.get(Calendar.DAY_OF_YEAR)
                                        val isToday =
                                            cellCal.get(Calendar.YEAR) == todayCal.get(Calendar.YEAR) &&
                                                cellCal.get(Calendar.DAY_OF_YEAR) == todayCal.get(Calendar.DAY_OF_YEAR)
                                        val isPast =
                                            cellCal.get(Calendar.YEAR) < todayCal.get(Calendar.YEAR) ||
                                                (cellCal.get(Calendar.YEAR) == todayCal.get(Calendar.YEAR) &&
                                                    cellCal.get(Calendar.DAY_OF_YEAR) < todayCal.get(Calendar.DAY_OF_YEAR))

                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .defaultMinSize(minHeight = 44.dp)
                                                .clip(CircleShape)
                                                .clickable(enabled = !isPast) {
                                                    selectedMillis = cellCal.timeInMillis
                                                    manualText = storageFormat.format(cellCal.time)
                                                },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = if (isSelected) Color(0xFF801313) else Color.Transparent,
                                                border = if (isToday && !isSelected) BorderStroke(1.5.dp, Color(0xFF801313)) else null,
                                                modifier = Modifier.size(36.dp)
                                            ) {
                                                Box(contentAlignment = Alignment.Center) {
                                                    Text(
                                                        text = "$dayNum",
                                                        style = TextStyle(
                                                            fontFeatureSettings = "tnum",
                                                            fontSize = MaterialTheme.typography.bodySmall.fontSize
                                                        ),
                                                        fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Medium,
                                                        color = when {
                                                            isSelected -> Color.White
                                                            isPast -> Color(0xFFBDB3B5)
                                                            isToday -> Color(0xFF801313)
                                                            else -> Color(0xFF1A1112)
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    } else {
                                        Spacer(modifier = Modifier.weight(1f).height(44.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                HorizontalDivider(color = Color(0xFFEAE0DC))

                // Footer
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = {
                            selectedMillis = todayCal.timeInMillis
                            monthOffset = 0
                            manualText = storageFormat.format(todayCal.time)
                            manualError = null
                        },
                        modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                    ) {
                        Text(
                            text = "Today",
                            color = Color(0xFF801313),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = onDismiss,
                            modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                        ) {
                            Text("Cancel", color = Color(0xFF5C4A4D), fontWeight = FontWeight.SemiBold)
                        }
                        Button(
                            onClick = {
                                if (isManualInput) {
                                    val parsed = runCatching { storageFormat.parse(manualText.trim()) }.getOrNull()
                                    if (parsed == null) {
                                        manualError = "Use format: 25 Dec 2026"
                                        return@Button
                                    }
                                    onDateSelected(storageFormat.format(parsed), parsed.time)
                                } else {
                                    onDateSelected(storageFormat.format(Date(selectedMillis)), selectedMillis)
                                }
                            },
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF801313)),
                            modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                        ) {
                            Text("OK", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
