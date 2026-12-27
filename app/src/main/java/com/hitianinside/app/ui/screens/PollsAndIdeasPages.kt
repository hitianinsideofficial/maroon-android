package com.hitianinside.app.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import com.hitianinside.app.domain.model.ClubUser
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.ThumbDown
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material.icons.rounded.Poll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hitianinside.app.domain.model.ClubIdea
import com.hitianinside.app.domain.model.ClubPoll
import com.hitianinside.app.domain.model.IdeaComment
import kotlinx.coroutines.flow.Flow

@Composable
fun PollCard(
    poll: ClubPoll,
    currentUserUid: String,
    onVote: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val totalVotes = poll.votes.size
    val myVoteIndex = poll.votes[currentUserUid]

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEDE4E0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFFCEAEA),
                    modifier = Modifier.size(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Poll,
                            contentDescription = null,
                            tint = Color(0xFF801313),
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = poll.question,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1112)
                    )
                    Text(
                        text = "By ${poll.createdByName} \u2022 $totalVotes ${if (totalVotes == 1) "vote" else "votes"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF5C4A4D)
                    )
                }
            }

            poll.options.forEachIndexed { index, optionText ->
                val count = poll.votes.values.count { it == index }
                val fraction = if (totalVotes > 0) count.toFloat() / totalVotes.toFloat() else 0f
                val pct = (fraction * 100).toInt()
                val isSelected = myVoteIndex == index

                Surface(
                    onClick = { onVote(index) },
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSelected) Color(0xFFFCEAEA) else Color(0xFFFAF6F4),
                    border = BorderStroke(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = if (isSelected) Color(0xFF801313) else Color(0xFFEAE0DC)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        if (totalVotes > 0) {
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .clip(RoundedCornerShape(10.dp))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(fraction)
                                        .height(44.dp)
                                        .background(
                                            if (isSelected) Color(0xFFF5D0D0).copy(alpha = 0.6f)
                                            else Color(0xFFEDE4E0).copy(alpha = 0.5f)
                                        )
                                )
                            }
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                AnimatedPollCheckbox(
                                    checked = isSelected,
                                    modifier = Modifier.size(24.dp)
                                )
                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) Color(0xFF801313) else Color(0xFF1A1112)
                                )
                            }
                            if (totalVotes > 0) {
                                Text(
                                    text = "$pct%",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color(0xFF801313) else Color(0xFF5C4A4D)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PollsPage(
    polls: List<ClubPoll>,
    currentUserUid: String,
    onCreatePoll: (String, List<String>, Long?) -> Unit,
    onVotePoll: (ClubPoll, Int) -> Unit,
    onTerminatePoll: (String) -> Unit = {},
    users: List<ClubUser> = emptyList()
) {
    var selectedTab by remember { mutableStateOf(0) } // 0 = Active, 1 = Past
    var showCreateDialog by remember { mutableStateOf(false) }
    var selectedPollForVoters by remember { mutableStateOf<ClubPoll?>(null) }

    val now = System.currentTimeMillis()
    val activePolls = remember(polls, now) { polls.filter { !it.isClosed(now) } }
    val pastPolls = remember(polls, now) { polls.filter { it.isClosed(now) } }
    val displayedPolls = if (selectedTab == 0) activePolls else pastPolls

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Active Polls (${activePolls.size})", "Past Polls (${pastPolls.size})").forEachIndexed { idx, label ->
                    val isSelected = selectedTab == idx
                    Surface(
                        color = if (isSelected) Color(0xFF801313) else Color.White,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, if (isSelected) Color(0xFF801313) else Color(0xFFEAE0DC)),
                        modifier = Modifier.clickable { selectedTab = idx }
                    ) {
                        Text(
                            text = label,
                            color = if (isSelected) Color.White else Color(0xFF2B1A1A),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            if (displayedPolls.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (selectedTab == 0) "No active polls right now. Tap + to create one." else "No past polls yet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF6B5B5E)
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    contentPadding = PaddingValues(top = 4.dp, bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(displayedPolls, key = { it.id }) { poll ->
                        val isClosed = poll.isClosed(now)
                        val totalVotes = poll.votes.size
                        val myVote = poll.votes[currentUserUid]
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedPollForVoters = poll },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(Color(0xFFFCEAEA)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            Icons.Rounded.Poll,
                                            contentDescription = null,
                                            tint = Color(0xFF801313),
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = poll.question,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        val voteLabel = if (totalVotes == 1) "1 vote" else "$totalVotes votes"
                                        Text(
                                            text = "By ${poll.createdByName} â€¢ $voteLabel",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFF6B5B5E)
                                        )
                                    }
                                    Surface(
                                        color = if (isClosed) Color(0xFFF3EFEF) else Color(0xFFE6F4EA),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = if (isClosed) "Closed" else "Active",
                                            color = if (isClosed) Color(0xFF5C4A4D) else Color(0xFF1E7E34),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                poll.options.forEachIndexed { idx, opt ->
                                    val count = poll.votes.values.count { it == idx }
                                    val pct = if (totalVotes > 0) (count * 100) / totalVotes else 0
                                    val isSelected = myVote == idx
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (isSelected) Color(0xFFFCEAEA) else Color(0xFFFAF6F4),
                                        border = BorderStroke(1.dp, if (isSelected) Color(0xFF801313) else Color(0xFFEAE0DC)),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .then(if (!isClosed) Modifier.clickable { onVotePoll(poll, idx) } else Modifier)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 12.dp, vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                AnimatedPollCheckbox(
                                                    checked = isSelected,
                                                    modifier = Modifier.size(26.dp)
                                                )
                                                Text(
                                                    text = opt,
                                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                                    color = if (isSelected) Color(0xFF801313) else Color(0xFF1A1112)
                                                )
                                            }
                                            Text(
                                                text = "$pct% ($count)",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = if (isSelected) Color(0xFF801313) else Color(0xFF6B5B5E)
                                            )
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Tap card to view voters",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF801313)
                                    )
                                    if (!isClosed && poll.createdByUid == currentUserUid) {
                                        TextButton(
                                            onClick = { onTerminatePoll(poll.id) },
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "End Poll",
                                                color = Color(0xFFB42318),
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.SemiBold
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

        FloatingActionButton(
            onClick = { showCreateDialog = true },
            containerColor = Color(0xFF801313),
            contentColor = Color.White,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Rounded.Add, contentDescription = "Create Poll")
        }
    }

    if (showCreateDialog) {
        var question by remember { mutableStateOf("") }
        val options = remember { mutableStateListOf("", "") }
        var expiryOption by remember { mutableStateOf(0) } // 0=None, 1=24h, 2=3d, 3=7d

        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            containerColor = Color.White,
            title = {
                Text("Create a Poll", fontWeight = FontWeight.Bold, color = Color(0xFF801313))
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = question,
                        onValueChange = { question = it },
                        label = { Text("Question") },
                        placeholder = { Text("What would you like to ask?") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    options.forEachIndexed { index, opt ->
                        OutlinedTextField(
                            value = opt,
                            onValueChange = { options[index] = it },
                            label = { Text("Option ${index + 1}") },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    if (options.size < 5) {
                        TextButton(onClick = { options.add("") }) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Option", color = Color(0xFF801313))
                        }
                    }
                    Text(
                        text = "Expiry",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF2B1A1A)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("No Expiry", "24h", "3d", "7d").forEachIndexed { idx, label ->
                            val selected = expiryOption == idx
                            Surface(
                                color = if (selected) Color(0xFF801313) else Color(0xFFFAF6F4),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, if (selected) Color(0xFF801313) else Color(0xFFEAE0DC)),
                                modifier = Modifier.clickable { expiryOption = idx }
                            ) {
                                Text(
                                    text = label,
                                    color = if (selected) Color.White else Color(0xFF2B1A1A),
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                val valid = question.isNotBlank() && options.count { it.isNotBlank() } >= 2
                Button(
                    onClick = {
                        val nowMs = System.currentTimeMillis()
                        val expiresAt = when (expiryOption) {
                            1 -> nowMs + 24L * 60 * 60 * 1000
                            2 -> nowMs + 3L * 24 * 60 * 60 * 1000
                            3 -> nowMs + 7L * 24 * 60 * 60 * 1000
                            else -> null
                        }
                        onCreatePoll(question, options.toList(), expiresAt)
                        showCreateDialog = false
                    },
                    enabled = valid,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF801313))
                ) {
                    Text("Post Poll")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    selectedPollForVoters?.let { poll ->
        AlertDialog(
            onDismissRequest = { selectedPollForVoters = null },
            containerColor = Color.White,
            title = {
                Text(poll.question, fontWeight = FontWeight.Bold, color = Color(0xFF801313))
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    poll.options.forEachIndexed { idx, opt ->
                        val voterUids = poll.votes.filterValues { it == idx }.keys
                        val voterNames = voterUids.map { uid ->
                            users.find { it.uid == uid }?.name ?: "Member"
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "$opt (${voterNames.size})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF2B1A1A)
                            )
                            if (voterNames.isEmpty()) {
                                Text(
                                    text = "No votes yet",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF8C7A7D)
                                )
                            } else {
                                voterNames.forEach { voterName ->
                                    Text(
                                        text = "â€¢ $voterName",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF5C4A4D)
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedPollForVoters = null }) {
                    Text("Close", color = Color(0xFF801313))
                }
            }
        )
    }
}

@Composable
fun IdeasPage(
    ideas: List<ClubIdea>,
    currentUserUid: String = "",
    onCreateIdea: (String, String) -> Unit,
    onMarkIdeaDone: (String) -> Unit = {},
    onOpenDiscussion: (ClubIdea) -> Unit
) {
    var showCreateDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        if (ideas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No idea topics yet. Tap + to start one.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF6B5B5E)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 14.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(ideas, key = { it.id }) { idea ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenDiscussion(idea) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(0xFFFCEAEA)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Rounded.Lightbulb,
                                        contentDescription = null,
                                        tint = Color(0xFF801313),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = idea.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "By ${idea.createdByName}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF6B5B5E)
                                    )
                                }
                                if (idea.isDone) {
                                    Surface(
                                        color = Color(0xFFE6F4EA),
                                        shape = RoundedCornerShape(50)
                                    ) {
                                        Text(
                                            text = "Done",
                                            color = Color(0xFF1E7E34),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                            if (idea.description.isNotBlank()) {
                                Text(
                                    text = idea.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF5C4A4D)
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Tap to open discussion",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF801313)
                                )
                                if (!idea.isDone && idea.createdByUid == currentUserUid) {
                                    TextButton(
                                        onClick = { onMarkIdeaDone(idea.id) },
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "Mark Idea Done",
                                            color = Color(0xFF1E7E34),
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { showCreateDialog = true },
            containerColor = Color(0xFF801313),
            contentColor = Color.White,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Rounded.Add, contentDescription = "Create Topic")
        }
    }

    if (showCreateDialog) {
        var title by remember { mutableStateOf("") }
        var description by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            containerColor = Color.White,
            title = {
                Text("New Idea Topic", fontWeight = FontWeight.Bold, color = Color(0xFF801313))
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Topic / Title") },
                        placeholder = { Text("e.g. Reel ideas for Annual Fest") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Details") },
                        placeholder = { Text("Add context for the team...") },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onCreateIdea(title, description)
                        showCreateDialog = false
                    },
                    enabled = title.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF801313))
                ) {
                    Text("Post Topic")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IdeaDiscussionPage(
    idea: ClubIdea,
    commentsFlow: Flow<List<IdeaComment>>,
    currentUserUid: String = "",
    onVoteComment: (IdeaComment, Int) -> Unit = { _, _ -> },
    onAddComment: (String) -> Unit,
    onBack: () -> Unit
) {
    val comments by commentsFlow.collectAsStateWithLifecycle(initialValue = emptyList())
    val rankedComments = remember(comments) { comments.sortedByDescending { it.score() } }
    var commentText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF6F4))
            .statusBarsPadding()
            .imePadding()
    ) {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFFFAF6F4),
                titleContentColor = Color(0xFF1A1112)
            ),
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                }
            },
            title = {
                Text(
                    text = idea.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        )
        HorizontalDivider(color = Color(0xFFEAE0DC), thickness = 1.dp)

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5ECE8)),
                    border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Started by ${idea.createdByName}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF801313)
                        )
                        if (idea.description.isNotBlank()) {
                            Text(
                                text = idea.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1A1112)
                            )
                        }
                    }
                }
            }

            if (rankedComments.isEmpty()) {
                item {
                    Text(
                        text = "No ideas submitted yet. Be the first to contribute!",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF5C4A4D),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            } else {
                items(rankedComments, key = { it.id }) { comment ->
                    val myVote = comment.votes[currentUserUid] ?: 0
                    val score = comment.score()
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, Color(0xFFEAE0DC))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = comment.authorName,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF801313)
                                )
                                Text(
                                    text = comment.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF1A1112)
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    onClick = { onVoteComment(comment, 1) },
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (myVote == 1) Color(0xFFE6F4EA) else Color(0xFFFAF6F4),
                                    border = BorderStroke(1.dp, if (myVote == 1) Color(0xFF1E7E34) else Color(0xFFEAE0DC))
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.ThumbUp,
                                        contentDescription = "Upvote",
                                        tint = if (myVote == 1) Color(0xFF1E7E34) else Color(0xFF6B5B5E),
                                        modifier = Modifier.padding(6.dp).size(16.dp)
                                    )
                                }
                                Text(
                                    text = score.toString(),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = when {
                                        score > 0 -> Color(0xFF1E7E34)
                                        score < 0 -> Color(0xFFB42318)
                                        else -> Color(0xFF5C4A4D)
                                    }
                                )
                                Surface(
                                    onClick = { onVoteComment(comment, -1) },
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (myVote == -1) Color(0xFFFDECEC) else Color(0xFFFAF6F4),
                                    border = BorderStroke(1.dp, if (myVote == -1) Color(0xFFB42318) else Color(0xFFEAE0DC))
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.ThumbDown,
                                        contentDescription = "Downvote",
                                        tint = if (myVote == -1) Color(0xFFB42318) else Color(0xFF6B5B5E),
                                        modifier = Modifier.padding(6.dp).size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Surface(
            color = Color.White,
            shadowElevation = 6.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = commentText,
                    onValueChange = { commentText = it },
                    placeholder = { Text("Share your idea...") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF801313),
                        unfocusedBorderColor = Color(0xFFE8DFDC)
                    ),
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = {
                        if (commentText.isNotBlank()) {
                            onAddComment(commentText)
                            commentText = ""
                        }
                    },
                    enabled = commentText.isNotBlank(),
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (commentText.isNotBlank()) Color(0xFF801313) else Color(0xFFEAE0DC))
                ) {
                    Icon(
                        Icons.AutoMirrored.Rounded.Send,
                        contentDescription = "Send",
                        tint = Color.White
                    )
                }
            }
        }
    }
}
@Composable
internal fun AnimatedPollCheckbox(
    checked: Boolean,
    modifier: Modifier = Modifier
) {
    val boxScale by animateFloatAsState(
        targetValue = if (checked) 1.04f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "pollBoxScale"
    )
    val fillProgress by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "pollFillProgress"
    )
    val checkProgress by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = tween(durationMillis = 260, delayMillis = if (checked) 60 else 0, easing = FastOutSlowInEasing),
        label = "pollCheckProgress"
    )
    val sparkProgress = remember { Animatable(0f) }
    LaunchedEffect(checked) {
        if (checked) {
            sparkProgress.snapTo(0f)
            sparkProgress.animateTo(1f, animationSpec = tween(durationMillis = 420))
        } else {
            sparkProgress.snapTo(0f)
        }
    }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f

        // 4 gold micro-dots burst
        if (sparkProgress.value > 0f && sparkProgress.value < 1f) {
            val s = sparkProgress.value
            val alpha = if (s < 0.45f) (s / 0.45f) * 0.95f else (1f - (s - 0.45f) / 0.55f) * 0.95f
            val dist = (w * 0.45f) * (0.5f + 0.65f * s)
            val dotR = w * 0.036f
            val goldDot = Color(0xFFE5A823).copy(alpha = alpha.coerceIn(0f, 1f))
            drawCircle(goldDot, radius = dotR, center = Offset(cx, cy - dist))
            drawCircle(goldDot, radius = dotR, center = Offset(cx + dist, cy))
            drawCircle(goldDot, radius = dotR, center = Offset(cx, cy + dist))
            drawCircle(goldDot, radius = dotR, center = Offset(cx - dist, cy))
        }

        scale(boxScale, pivot = Offset(cx, cy)) {
            val pad = w * 0.125f
            val boxSize = w - pad * 2f
            val corner = CornerRadius(w * 0.22f, w * 0.22f)

            // Unchecked cream/blush box + maroon border
            drawRoundRect(
                brush = Brush.linearGradient(listOf(Color(0xFFFFF8F1), Color(0xFFF6E1DC))),
                topLeft = Offset(pad, pad),
                size = Size(boxSize, boxSize),
                cornerRadius = corner
            )
            drawRoundRect(
                color = Color(0xFF800000),
                topLeft = Offset(pad, pad),
                size = Size(boxSize, boxSize),
                cornerRadius = corner,
                style = Stroke(width = w * 0.048f)
            )

            // Gold outer rim + Maroon inner fill
            if (fillProgress > 0.01f) {
                scale(0.82f + 0.18f * fillProgress, pivot = Offset(cx, cy)) {
                    val rimPad = w * 0.11f
                    val rimSize = w - rimPad * 2f
                    drawRoundRect(
                        brush = Brush.linearGradient(listOf(Color(0xFFFFE082), Color(0xFFE5A823))),
                        topLeft = Offset(rimPad, rimPad),
                        size = Size(rimSize, rimSize),
                        cornerRadius = CornerRadius(w * 0.23f, w * 0.23f),
                        alpha = fillProgress.coerceIn(0f, 1f)
                    )
                    val innerPad = w * 0.155f
                    val innerSize = w - innerPad * 2f
                    drawRoundRect(
                        brush = Brush.linearGradient(listOf(Color(0xFFA61C1C), Color(0xFF800000), Color(0xFF590000))),
                        topLeft = Offset(innerPad, innerPad),
                        size = Size(innerSize, innerSize),
                        cornerRadius = CornerRadius(w * 0.19f, w * 0.19f),
                        alpha = fillProgress.coerceIn(0f, 1f)
                    )
                }
            }

            // Animated checkmark stroke
            if (checkProgress > 0.01f) {
                val fullPath = Path().apply {
                    moveTo(w * 0.33f, h * 0.52f)
                    lineTo(w * 0.45f, h * 0.64f)
                    lineTo(w * 0.69f, h * 0.38f)
                }
                val pm = PathMeasure()
                pm.setPath(fullPath, false)
                val seg = Path()
                pm.getSegment(0f, pm.length * checkProgress.coerceIn(0f, 1f), seg, true)
                drawPath(
                    path = seg,
                    color = Color(0xFFFFF8F1),
                    style = Stroke(
                        width = w * 0.088f,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            }
        }
    }
}
