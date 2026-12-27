package com.hitianinside.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material.icons.rounded.Schedule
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import java.util.Locale
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun MaroonTimePickerDialog(
    title: String = "Select Time",
    initialTimeString: String = "",
    onDismiss: () -> Unit,
    onTimeSelected: (formattedTime: String) -> Unit
) {
    var selectedHour12 by remember {
        val parsed = Regex("""(\d{1,2}):(\d{2})\s*(AM|PM)""", RegexOption.IGNORE_CASE)
            .find(initialTimeString)
        mutableIntStateOf(parsed?.groupValues?.get(1)?.toIntOrNull()?.coerceIn(1, 12) ?: 12)
    }
    var selectedMinute by remember {
        val parsed = Regex("""(\d{1,2}):(\d{2})\s*(AM|PM)""", RegexOption.IGNORE_CASE)
            .find(initialTimeString)
        mutableIntStateOf(parsed?.groupValues?.get(2)?.toIntOrNull()?.coerceIn(0, 59) ?: 0)
    }
    var isPm by remember {
        val parsed = Regex("""(\d{1,2}):(\d{2})\s*(AM|PM)""", RegexOption.IGNORE_CASE)
            .find(initialTimeString)
        mutableStateOf(parsed?.groupValues?.get(3)?.equals("PM", ignoreCase = true) ?: false)
    }

    var selectingHour by remember { mutableStateOf(true) }
    var isKeyboardInput by remember { mutableStateOf(false) }
    var hourInput by remember { mutableStateOf(selectedHour12.toString()) }
    var minuteInput by remember { mutableStateOf(String.format("%02d", selectedMinute)) }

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
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1112),
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
                )
                HorizontalDivider(color = Color(0xFFEAE0DC))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (isKeyboardInput) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedTextField(
                                value = hourInput,
                                onValueChange = { raw ->
                                    val digits = raw.filter { it.isDigit() }.take(2)
                                    hourInput = digits
                                    digits.toIntOrNull()?.takeIf { it in 1..12 }?.let { selectedHour12 = it }
                                },
                                label = { Text("Hour") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF801313),
                                    unfocusedBorderColor = Color(0xFFE8DFDC),
                                    focusedLabelColor = Color(0xFF801313)
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = ":",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A1112)
                            )
                            OutlinedTextField(
                                value = minuteInput,
                                onValueChange = { raw ->
                                    val digits = raw.filter { it.isDigit() }.take(2)
                                    minuteInput = digits
                                    digits.toIntOrNull()?.takeIf { it in 0..59 }?.let { selectedMinute = it }
                                },
                                label = { Text("Minute") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF801313),
                                    unfocusedBorderColor = Color(0xFFE8DFDC),
                                    focusedLabelColor = Color(0xFF801313)
                                ),
                                modifier = Modifier.weight(1f)
                            )
                            AmPmSegmentedControl(isPm = isPm, onToggle = { isPm = it })
                        }
                    } else {
                        // Digital Readout + AM/PM Toggle
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TimeReadoutBox(
                                text = String.format("%02d", selectedHour12),
                                isActive = selectingHour,
                                onClick = { selectingHour = true }
                            )
                            Text(
                                text = ":",
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A1112)
                            )
                            TimeReadoutBox(
                                text = String.format("%02d", selectedMinute),
                                isActive = !selectingHour,
                                onClick = { selectingHour = false }
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            AmPmSegmentedControl(isPm = isPm, onToggle = { isPm = it })
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Radial Clock Dial
                        RadialClockDial(
                            selectingHour = selectingHour,
                            selectedHour12 = selectedHour12,
                            selectedMinute = selectedMinute,
                            onHourSelected = { hr ->
                                selectedHour12 = hr
                                hourInput = hr.toString()
                                selectingHour = false
                            },
                            onMinuteSelected = { min ->
                                selectedMinute = min
                                minuteInput = String.format("%02d", min)
                            }
                        )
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
                    Surface(
                        onClick = {
                            isKeyboardInput = !isKeyboardInput
                            hourInput = selectedHour12.toString()
                            minuteInput = String.format("%02d", selectedMinute)
                        },
                        shape = CircleShape,
                        color = Color(0xFFFAF6F4),
                        border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isKeyboardInput) Icons.Rounded.Schedule else Icons.Rounded.Keyboard,
                                contentDescription = if (isKeyboardInput) "Switch to clock" else "Enter time manually",
                                tint = Color(0xFF5C4A4D),
                                modifier = Modifier.size(20.dp)
                            )
                        }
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
                                val finalHour = hourInput.toIntOrNull()?.takeIf { isKeyboardInput && it in 1..12 } ?: selectedHour12
                                val finalMin = minuteInput.toIntOrNull()?.takeIf { isKeyboardInput && it in 0..59 } ?: selectedMinute
                                val amPm = if (isPm) "PM" else "AM"
                                val formatted = String.format(Locale.getDefault(), "%d:%02d %s", finalHour, finalMin, amPm)
                                onTimeSelected(formatted)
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

@Composable
private fun TimeReadoutBox(
    text: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = if (isActive) Color(0xFFFCEAEA) else Color(0xFFFAF6F4),
        border = BorderStroke(
            width = if (isActive) 1.5.dp else 1.dp,
            color = if (isActive) Color(0xFF801313) else Color(0xFFEAE0DC)
        ),
        modifier = Modifier.size(width = 76.dp, height = 64.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                style = TextStyle(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    fontFeatureSettings = "tnum"
                ),
                color = if (isActive) Color(0xFF801313) else Color(0xFF1A1112),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun AmPmSegmentedControl(
    isPm: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFFAF6F4),
        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
    ) {
        Column(modifier = Modifier.width(52.dp)) {
            listOf(false to "AM", true to "PM").forEach { (pmFlag, label) ->
                val active = isPm == pmFlag
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(32.dp)
                        .background(if (active) Color(0xFF801313) else Color.Transparent)
                        .clickable { onToggle(pmFlag) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (active) Color.White else Color(0xFF5C4A4D)
                    )
                }
            }
        }
    }
}

@Composable
private fun RadialClockDial(
    selectingHour: Boolean,
    selectedHour12: Int,
    selectedMinute: Int,
    onHourSelected: (Int) -> Unit,
    onMinuteSelected: (Int) -> Unit
) {
    val dialSize = 236.dp
    val radiusDp = 86.dp
    val density = LocalDensity.current
    val radiusPx = with(density) { radiusDp.toPx() }
    val itemHalfPx = with(density) { 19.dp.toPx() }

    val selectedIndex = if (selectingHour) {
        selectedHour12 % 12
    } else {
        (selectedMinute / 5) % 12
    }
    val angleRad = (selectedIndex * 30.0 - 90.0) * (PI / 180.0)

    Surface(
        shape = CircleShape,
        color = Color(0xFFFAF6F4),
        border = BorderStroke(1.dp, Color(0xFFEAE0DC)),
        modifier = Modifier.size(dialSize)
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            // Clock hand & center dot
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2f, size.height / 2f)
                val target = Offset(
                    x = center.x + (radiusPx * cos(angleRad)).toFloat(),
                    y = center.y + (radiusPx * sin(angleRad)).toFloat()
                )
                drawLine(
                    color = Color(0xFF801313),
                    start = center,
                    end = target,
                    strokeWidth = 2.dp.toPx()
                )
                drawCircle(
                    color = Color(0xFF801313),
                    radius = 4.5.dp.toPx(),
                    center = center
                )
            }

            // 12 radial numbers
            for (i in 0 until 12) {
                val value = if (selectingHour) (if (i == 0) 12 else i) else (i * 5)
                val label = if (selectingHour) value.toString() else String.format("%02d", value)
                val theta = (i * 30.0 - 90.0) * (PI / 180.0)
                val dx = (radiusPx * cos(theta)).roundToInt()
                val dy = (radiusPx * sin(theta)).roundToInt()
                val isSelected = if (selectingHour) {
                    value == selectedHour12
                } else {
                    value == ((selectedMinute / 5) * 5) % 60
                }

                Box(
                    modifier = Modifier
                        .offset { IntOffset(dx, dy) }
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) Color(0xFF801313) else Color.Transparent)
                        .clickable {
                            if (selectingHour) onHourSelected(value) else onMinuteSelected(value)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontFeatureSettings = "tnum"
                        ),
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color.White else Color(0xFF1A1112)
                    )
                }
            }
        }
    }
}
