package com.hitianinside.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hitianinside.app.ui.ClubViewModel
import com.hitianinside.app.ui.screens.AuthScreen
import com.hitianinside.app.ui.screens.CompleteGoogleProfileScreen
import com.hitianinside.app.ui.screens.DashboardScreen
import com.hitianinside.app.ui.theme.HitianInsideTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            HitianInsideTheme {
                val viewModel: ClubViewModel = koinViewModel()
                val authState by viewModel.authState.collectAsStateWithLifecycle()
                val latestAppVersion by viewModel.latestAppVersion.collectAsStateWithLifecycle()
                val users by viewModel.users.collectAsStateWithLifecycle()
                val events by viewModel.events.collectAsStateWithLifecycle()
                val tasks by viewModel.tasks.collectAsStateWithLifecycle()
                val leaves by viewModel.leaves.collectAsStateWithLifecycle()
                val polls by viewModel.polls.collectAsStateWithLifecycle()
                val ideas by viewModel.ideas.collectAsStateWithLifecycle()

                val currentUser = authState.currentUser
                when {
                    authState.isInitializing -> SplashLoadingScreen()
                    authState.needsGoogleProfileSetup -> CompleteGoogleProfileScreen(
                        authState = authState,
                        onCompleteProfile = viewModel::completeGoogleProfile,
                        onCancelSignOut = viewModel::signOut
                    )

                    currentUser == null -> AuthScreen(
                        authState = authState,
                        onSignIn = viewModel::signIn,
                        onRegister = viewModel::register,
                        onGoogleSignInToken = viewModel::signInWithGoogle,
                        onGoogleError = viewModel::setAuthError,
                        onClearError = viewModel::clearError
                    )

                    else -> DashboardScreen(
                        currentUser = currentUser,
                        users = users,
                        events = events,
                        tasks = tasks,
                        leaves = leaves,
                        polls = polls,
                        ideas = ideas,
                        onSignOut = viewModel::signOut,
                        hasPasswordProvider = viewModel.hasPasswordProvider(),
                        onUpdatePassword = viewModel::updatePassword,
                        onCreateEvent = viewModel::createEvent,
                        onCreateTask = viewModel::createTask,
                        onAssignMemberToTask = viewModel::assignMemberToTask,
                        onUnassignMemberFromTask = viewModel::unassignMemberFromTask,
                        onSubmitMyWork = viewModel::submitMyWork,
                        onMarkEventDone = viewModel::markEventDone,
                        onDeleteUser = viewModel::deleteUser,
                        onUpdateMemberDetails = viewModel::updateMemberDetails,
                        onDeleteEvent = viewModel::deleteEvent,
                        onDeleteTask = viewModel::deleteTask,
                        onSubmitLeave = viewModel::submitLeave,
                        onDeletePoll = viewModel::deletePoll,
                        onDeleteLeave = viewModel::deleteLeave,
                        onDeleteIdea = viewModel::deleteIdea,
                        latestAppVersion = latestAppVersion,
                        onUpdateLatestAppVersion = viewModel::updateLatestAppVersion,
                        onUpdateLeaveStatus = viewModel::updateLeaveStatus,
                        onCreatePoll = viewModel::createPoll,
                        onMarkIdeaDone = viewModel::markIdeaDone,
                        onVoteIdeaComment = viewModel::voteIdeaComment,
                        onUpdateTaskDetails = viewModel::updateTaskDetails,
                        onTerminatePoll = viewModel::terminatePoll,
                        onVotePoll = viewModel::votePoll,
                        onCreateIdea = viewModel::createIdea,
                        observeIdeaComments = viewModel::observeIdeaComments,
                        onAddIdeaComment = viewModel::addIdeaComment,
                        onUploadProfilePhoto = viewModel::uploadProfilePhoto
                    )
                }
            }
        }
    }
}

@Composable
private fun SplashLoadingScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF6F4)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.club_logo),
            contentDescription = "Maroon Club Logo",
            modifier = Modifier.size(96.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Maroon",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Somewhere between Better and the Best!",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(24.dp))
        CircularProgressIndicator(color = Color(0xFF7F0000))
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Checking club session...",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
