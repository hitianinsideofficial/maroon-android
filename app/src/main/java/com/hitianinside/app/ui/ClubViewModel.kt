package com.hitianinside.app.ui

import android.content.SharedPreferences
import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
import com.hitianinside.app.domain.model.UiState
import com.hitianinside.app.domain.repository.AuthGateway
import com.hitianinside.app.domain.repository.ClubGateway
import com.hitianinside.app.domain.repository.MediaStorageGateway
import com.hitianinside.app.domain.usecase.AssignMemberToTaskUseCase
import com.hitianinside.app.domain.usecase.CreateMeetingUseCase
import com.hitianinside.app.domain.usecase.CreateTaskUseCase
import com.hitianinside.app.domain.usecase.MarkMeetingDoneUseCase
import com.hitianinside.app.domain.usecase.SubmitMyWorkUseCase
import com.hitianinside.app.domain.usecase.UnassignMemberFromTaskUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@Immutable
data class AuthUiState(
    val currentUser: ClubUser? = null,
    val needsGoogleProfileSetup: Boolean = false,
    val googleDefaultName: String = "",
    val googleEmail: String = "",
    val googlePhotoUrl: String = "",
    val isInitializing: Boolean = true,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class ClubViewModel(
    private val authGateway: AuthGateway,
    private val clubGateway: ClubGateway,
    private val mediaStorage: MediaStorageGateway,
    private val createTaskUseCase: CreateTaskUseCase,
    private val assignMemberToTaskUseCase: AssignMemberToTaskUseCase,
    private val unassignMemberFromTaskUseCase: UnassignMemberFromTaskUseCase,
    private val submitMyWorkUseCase: SubmitMyWorkUseCase,
    private val createMeetingUseCase: CreateMeetingUseCase,
    private val markMeetingDoneUseCase: MarkMeetingDoneUseCase,
    private val prefs: SharedPreferences
) : ViewModel() {

    private val _authState = MutableStateFlow(AuthUiState())
    val authState: StateFlow<AuthUiState> = _authState.asStateFlow()

    val users: StateFlow<List<ClubUser>> = clubGateway.observeAllUsers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val events: StateFlow<List<ClubEvent>> = clubGateway.observeEvents()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val tasks: StateFlow<List<ClubTask>> = clubGateway.observeTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val leaves: StateFlow<List<LeaveApplication>> = clubGateway.observeLeaves()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val polls: StateFlow<List<ClubPoll>> = clubGateway.observePolls()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val ideas: StateFlow<List<ClubIdea>> = clubGateway.observeIdeas()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val tasksUiState: StateFlow<UiState<List<ClubTask>>> = clubGateway.observeTasks()
        .map { list -> if (list.isEmpty()) UiState.Empty else UiState.Success(list) }
        .catch { emit(UiState.Error(it.localizedMessage ?: "Failed to load tasks")) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState.Loading)

    val eventsUiState: StateFlow<UiState<List<ClubEvent>>> = clubGateway.observeEvents()
        .map { list -> if (list.isEmpty()) UiState.Empty else UiState.Success(list) }
        .catch { emit(UiState.Error(it.localizedMessage ?: "Failed to load meetings")) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState.Loading)

    val usersUiState: StateFlow<UiState<List<ClubUser>>> = clubGateway.observeAllUsers()
        .map { list -> if (list.isEmpty()) UiState.Empty else UiState.Success(list) }
        .catch { emit(UiState.Error(it.localizedMessage ?: "Failed to load team")) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UiState.Loading)

    init {
        restoreSession()
    }

    private fun restoreSession() {
        val rememberDevice = prefs.getBoolean("remember_device", true)
        val uid = authGateway.currentUid()
        if (!rememberDevice || uid == null) {
            if (!rememberDevice && uid != null) {
                authGateway.signOut()
            }
            _authState.value = AuthUiState(currentUser = null, isInitializing = false)
            return
        }
        viewModelScope.launch {
            runCatching { authGateway.fetchUserProfile(uid) }
                .onSuccess { user ->
                    clubGateway.startSync()
                    _authState.value = AuthUiState(currentUser = user, isInitializing = false)
                }
                .onFailure {
                    _authState.value = AuthUiState(currentUser = null, isInitializing = false)
                }
        }
    }

    fun signIn(email: String, password: String, rememberDevice: Boolean) {
        prefs.edit().putBoolean("remember_device", rememberDevice).apply()
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            authGateway.signIn(email, password)
                .onSuccess { user ->
                    clubGateway.startSync()
                    _authState.value = AuthUiState(currentUser = user, isInitializing = false)
                }
                .onFailure { err ->
                    _authState.value = AuthUiState(
                        currentUser = null,
                        isInitializing = false,
                        errorMessage = err.localizedMessage ?: "Sign in failed"
                    )
                }
        }
    }

    fun register(
        name: String,
        email: String,
        password: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel,
        position: LeadPosition? = null
    ) {
        prefs.edit().putBoolean("remember_device", true).apply()
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            authGateway.registerInternalMember(name, email, password, domain, hierarchyLevel, position)
                .onSuccess { user ->
                    clubGateway.startSync()
                    _authState.value = AuthUiState(currentUser = user, isInitializing = false)
                }
                .onFailure { err ->
                    _authState.value = AuthUiState(
                        currentUser = null,
                        isInitializing = false,
                        errorMessage = err.localizedMessage ?: "Registration failed"
                    )
                }
        }
    }

    fun signInWithGoogle(idToken: String, rememberDevice: Boolean) {
        prefs.edit().putBoolean("remember_device", rememberDevice).apply()
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            authGateway.signInWithGoogleIdToken(idToken)
                .onSuccess { existingUser ->
                    if (existingUser != null) {
                        clubGateway.startSync()
                        _authState.value = AuthUiState(currentUser = existingUser, isInitializing = false)
                    } else {
                        _authState.value = AuthUiState(
                            currentUser = null,
                            needsGoogleProfileSetup = true,
                            googleDefaultName = authGateway.currentDisplayName(),
                            googleEmail = authGateway.currentEmail(),
                            googlePhotoUrl = authGateway.currentPhotoUrl(),
                            isInitializing = false
                        )
                    }
                }
                .onFailure { err ->
                    _authState.value = AuthUiState(
                        currentUser = null,
                        isInitializing = false,
                        errorMessage = err.localizedMessage ?: "Google Sign-In failed"
                    )
                }
        }
    }

    fun hasPasswordProvider(): Boolean = authGateway.hasPasswordProvider()

    fun updatePassword(newPassword: String, onResult: (Result<Unit>) -> Unit) {
        viewModelScope.launch {
            onResult(authGateway.setOrUpdatePassword(newPassword))
        }
    }

    fun completeGoogleProfile(
        name: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel,
        position: LeadPosition? = null
    ) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            authGateway.completeGoogleProfile(name, domain, hierarchyLevel, position)
                .onSuccess { user ->
                    clubGateway.startSync()
                    _authState.value = AuthUiState(currentUser = user, isInitializing = false)
                }
                .onFailure { err ->
                    _authState.value = _authState.value.copy(
                        isLoading = false,
                        errorMessage = err.localizedMessage ?: "Profile setup failed"
                    )
                }
        }
    }

    fun setAuthError(message: String) {
        _authState.value = _authState.value.copy(errorMessage = message)
    }

    fun signOut() {
        clubGateway.stopSync()
        authGateway.signOut()
        _authState.value = AuthUiState(isInitializing = false)
    }

    fun clearError() {
        _authState.value = _authState.value.copy(errorMessage = null)
    }

    fun createEvent(
        title: String,
        description: String,
        meetingType: MeetingType,
        locationOrLink: String,
        eventDate: String,
        eventTime: String,
        domain: String,
        assignedSeniorUids: List<String>
    ) {
        val creator = _authState.value.currentUser ?: return
        viewModelScope.launch {
            createMeetingUseCase(
                creator = creator,
                title = title,
                description = description,
                meetingType = meetingType,
                locationOrLink = locationOrLink,
                eventDate = eventDate,
                eventTime = eventTime,
                domain = domain,
                assignedSeniorUids = assignedSeniorUids
            )
        }
    }

    fun createTask(
        category: TaskCategory,
        title: String,
        eventDate: String,
        eventTime: String,
        organisingBody: String,
        venue: String,
        deadline: String
    ) {
        val creator = _authState.value.currentUser ?: return
        viewModelScope.launch {
            createTaskUseCase(
                creator = creator,
                category = category,
                title = title,
                eventDate = eventDate,
                eventTime = eventTime,
                organisingBody = organisingBody,
                venue = venue,
                deadline = deadline
            )
        }
    }

    fun assignMemberToTask(task: ClubTask, member: ClubUser) {
        viewModelScope.launch { assignMemberToTaskUseCase(task, member) }
    }

    fun unassignMemberFromTask(task: ClubTask, memberUid: String) {
        viewModelScope.launch { unassignMemberFromTaskUseCase(task, memberUid) }
    }

    fun submitMyWork(task: ClubTask) {
        val uid = _authState.value.currentUser?.uid ?: return
        viewModelScope.launch { submitMyWorkUseCase(task, uid) }
    }

    fun markEventDone(eventId: String) {
        viewModelScope.launch { markMeetingDoneUseCase(eventId) }
    }

    fun loadMoreTasks() {
        clubGateway.loadMoreTasks()
    }

    fun loadMoreEvents() {
        clubGateway.loadMoreEvents()
    }

    fun deleteUser(uid: String) {
        viewModelScope.launch { clubGateway.deleteUser(uid) }
    }

    fun updateMemberDetails(
        uid: String,
        name: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel,
        position: LeadPosition? = null
    ) {
        val posName = if (hierarchyLevel == HierarchyLevel.TEAM_DOMAIN_LEAD) position?.name.orEmpty() else ""
        viewModelScope.launch {
            clubGateway.updateMemberDetails(uid, name.trim(), domain.name, hierarchyLevel.name, posName)
            val current = _authState.value.currentUser
            if (current != null && current.uid == uid) {
                _authState.value = _authState.value.copy(
                    currentUser = current.copy(
                        name = name.trim(),
                        domain = domain.name,
                        hierarchyLevel = hierarchyLevel.name,
                        position = posName
                    )
                )
            }
        }
    }

    fun deleteEvent(eventId: String) {
        viewModelScope.launch { clubGateway.deleteEvent(eventId) }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch { clubGateway.deleteTask(taskId) }
    }

    val latestAppVersion: StateFlow<String> = clubGateway.observeLatestAppVersion()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "1.0.0")

    fun updateLatestAppVersion(version: String) {
        if (version.isBlank()) return
        viewModelScope.launch { clubGateway.updateLatestAppVersion(version) }
    }

    fun deletePoll(pollId: String) {
        viewModelScope.launch { clubGateway.deletePoll(pollId) }
    }

    fun deleteLeave(leaveId: String) {
        viewModelScope.launch { clubGateway.deleteLeave(leaveId) }
    }

    fun deleteIdea(ideaId: String) {
        viewModelScope.launch { clubGateway.deleteIdea(ideaId) }
    }

    fun updateLeaveStatus(leaveId: String, status: String) {
        val reviewer = _authState.value.currentUser?.name ?: return
        viewModelScope.launch {
            clubGateway.updateLeaveStatus(leaveId, status, reviewer)
        }
    }

    fun submitLeave(fromDate: String, toDate: String, reason: String) {
        val user = _authState.value.currentUser ?: return
        viewModelScope.launch {
            clubGateway.submitLeave(
                LeaveApplication(
                    uid = user.uid,
                    userName = user.name,
                    domain = user.domain,
                    fromDate = fromDate.trim(),
                    toDate = toDate.trim(),
                    reason = reason.trim()
                )
            )
        }
    }

    fun updateTaskDetails(
        taskId: String,
        title: String,
        organisingBody: String,
        eventVenue: String,
        eventDate: String,
        eventTime: String
    ) {
        viewModelScope.launch {
            clubGateway.updateTaskDetails(taskId, title, organisingBody, eventVenue, eventDate, eventTime)
        }
    }

    fun createPoll(question: String, options: List<String>, expiresAtMillis: Long? = null) {
        val user = _authState.value.currentUser ?: return
        val cleanOptions = options.map { it.trim() }.filter { it.isNotBlank() }
        if (question.isBlank() || cleanOptions.size < 2) return
        viewModelScope.launch {
            clubGateway.createPoll(
                ClubPoll(
                    question = question.trim(),
                    options = cleanOptions,
                    createdByUid = user.uid,
                    createdByName = user.name,
                    expiresAtMillis = expiresAtMillis
                )
            )
        }
    }

    fun terminatePoll(pollId: String) {
        viewModelScope.launch {
            clubGateway.terminatePoll(pollId)
        }
    }

    fun markIdeaDone(ideaId: String) {
        viewModelScope.launch {
            clubGateway.markIdeaDone(ideaId)
        }
    }

    fun voteIdeaComment(ideaId: String, comment: com.hitianinside.app.domain.model.IdeaComment, voteValue: Int) {
        val uid = _authState.value.currentUser?.uid ?: return
        val updatedVotes = comment.votes.toMutableMap().apply {
            if (get(uid) == voteValue) remove(uid) else put(uid, voteValue)
        }
        viewModelScope.launch {
            clubGateway.voteIdeaComment(ideaId, comment.id, updatedVotes)
        }
    }

    fun votePoll(poll: ClubPoll, optionIndex: Int) {
        val uid = _authState.value.currentUser?.uid ?: return
        val updatedVotes = poll.votes.toMutableMap().apply {
            if (get(uid) == optionIndex) {
                remove(uid)
            } else {
                put(uid, optionIndex)
            }
        }
        viewModelScope.launch {
            clubGateway.votePoll(poll.id, updatedVotes)
        }
    }

    fun createIdea(title: String, description: String) {
        val user = _authState.value.currentUser ?: return
        if (title.isBlank()) return
        viewModelScope.launch {
            clubGateway.createIdea(
                ClubIdea(
                    title = title.trim(),
                    description = description.trim(),
                    createdByUid = user.uid,
                    createdByName = user.name
                )
            )
        }
    }

    fun observeIdeaComments(ideaId: String): Flow<List<IdeaComment>> =
        clubGateway.observeIdeaComments(ideaId)

    fun addIdeaComment(ideaId: String, text: String) {
        val user = _authState.value.currentUser ?: return
        if (text.isBlank()) return
        viewModelScope.launch {
            clubGateway.addIdeaComment(
                IdeaComment(
                    ideaId = ideaId,
                    authorUid = user.uid,
                    authorName = user.name,
                    text = text.trim()
                )
            )
        }
    }

    fun uploadProfilePhoto(imageBytes: ByteArray, fileName: String, onDone: (Boolean) -> Unit) {
        val user = _authState.value.currentUser ?: return
        viewModelScope.launch {
            mediaStorage.uploadImage(imageBytes, fileName)
                .onSuccess { url ->
                    clubGateway.updateProfilePhoto(user.uid, url)
                    _authState.value = _authState.value.copy(currentUser = user.copy(photoUrl = url))
                    onDone(true)
                }
                .onFailure { onDone(false) }
        }
    }

    override fun onCleared() {
        super.onCleared()
        clubGateway.stopSync()
    }
}
