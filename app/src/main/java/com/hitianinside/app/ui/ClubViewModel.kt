package com.hitianinside.app.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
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
import com.hitianinside.app.data.repository.AuthRepository
import com.hitianinside.app.data.repository.ClubRepository
import com.hitianinside.app.data.repository.ImageKitUploader
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AuthUiState(
    val currentUser: ClubUser? = null,
    val needsGoogleProfileSetup: Boolean = false,
    val googleDefaultName: String = "",
    val isInitializing: Boolean = true,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class ClubViewModel(application: Application) : AndroidViewModel(application) {

    private val authRepository: AuthRepository = AuthRepository()
    private val clubRepository: ClubRepository = ClubRepository()
    private val prefs = application.getSharedPreferences("maroon_prefs", Context.MODE_PRIVATE)

    private val _authState = MutableStateFlow(AuthUiState())
    val authState: StateFlow<AuthUiState> = _authState.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val users: StateFlow<List<ClubUser>> = _authState
        .flatMapLatest { state ->
            if (state.currentUser != null) clubRepository.observeAllUsers()
            else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val events: StateFlow<List<ClubEvent>> = _authState
        .flatMapLatest { state ->
            if (state.currentUser != null) clubRepository.observeEvents()
            else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val tasks: StateFlow<List<ClubTask>> = _authState
        .flatMapLatest { state ->
            if (state.currentUser != null) clubRepository.observeTasks()
            else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val leaves: StateFlow<List<LeaveApplication>> = _authState
        .flatMapLatest { state ->
            if (state.currentUser != null) clubRepository.observeLeaves()
            else flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        restoreSession()
    }

    private fun restoreSession() {
        val rememberDevice = prefs.getBoolean("remember_device", true)
        val firebaseUser = authRepository.currentFirebaseUser
        if (!rememberDevice || firebaseUser == null) {
            if (!rememberDevice && firebaseUser != null) {
                authRepository.signOut()
            }
            _authState.value = AuthUiState(currentUser = null, isInitializing = false)
            return
        }
        viewModelScope.launch {
            runCatching { authRepository.fetchUserProfile(firebaseUser.uid) }
                .onSuccess { user ->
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
            authRepository.signIn(email, password)
                .onSuccess { user ->
                    _authState.value = AuthUiState(currentUser = user, isInitializing = false, isLoading = false)
                }
                .onFailure { err ->
                    _authState.value = AuthUiState(
                        currentUser = null,
                        isInitializing = false,
                        isLoading = false,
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
        hierarchyLevel: HierarchyLevel
    ) {
        prefs.edit().putBoolean("remember_device", true).apply()
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            authRepository.registerInternalMember(name, email, password, domain, hierarchyLevel)
                .onSuccess { user ->
                    _authState.value = AuthUiState(currentUser = user, isInitializing = false, isLoading = false)
                }
                .onFailure { err ->
                    _authState.value = AuthUiState(
                        currentUser = null,
                        isInitializing = false,
                        isLoading = false,
                        errorMessage = err.localizedMessage ?: "Registration failed"
                    )
                }
        }
    }

    fun signInWithGoogle(idToken: String, rememberDevice: Boolean) {
        prefs.edit().putBoolean("remember_device", rememberDevice).apply()
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            authRepository.signInWithGoogleIdToken(idToken)
                .onSuccess { existingUser ->
                    if (existingUser != null) {
                        _authState.value = AuthUiState(currentUser = existingUser, isInitializing = false)
                    } else {
                        _authState.value = AuthUiState(
                            currentUser = null,
                            needsGoogleProfileSetup = true,
                            googleDefaultName = authRepository.currentFirebaseUser?.displayName.orEmpty(),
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

    fun completeGoogleProfile(
        name: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel
    ) {
        viewModelScope.launch {
            _authState.value = _authState.value.copy(isLoading = true, errorMessage = null)
            authRepository.completeGoogleProfile(name, domain, hierarchyLevel)
                .onSuccess { user ->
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
        authRepository.signOut()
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
            clubRepository.createEvent(
                ClubEvent(
                    title = title.trim(),
                    description = description.trim(),
                    meetingType = meetingType.name,
                    locationOrLink = locationOrLink.trim(),
                    eventDate = eventDate.trim(),
                    eventTime = eventTime.trim(),
                    domain = domain,
                    createdByUid = creator.uid,
                    createdByName = creator.name,
                    assignedSeniorUids = assignedSeniorUids
                )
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
        val initialStage = if (category == TaskCategory.POST) WorkflowStage.DESIGN_CONTENT else WorkflowStage.COVERAGE
        viewModelScope.launch {
            clubRepository.assignTask(
                ClubTask(
                    category = category.name,
                    title = title.trim(),
                    eventDate = eventDate.trim(),
                    eventTime = eventTime.trim(),
                    organisingBody = organisingBody.trim(),
                    venue = venue.trim(),
                    deadline = deadline.trim(),
                    workflowStage = initialStage.name,
                    createdByUid = creator.uid,
                    createdByName = creator.name,
                    status = TaskStatus.PENDING.name
                )
            )
        }
    }

    fun assignMemberToTask(task: ClubTask, member: ClubUser) {
        val updated = task.domainAssignees.toMutableMap().apply {
            put(member.uid, "${member.name} (${member.domainEnum().displayName})")
        }
        val (stage, status) = computeAutoStage(task.categoryEnum(), updated.size, task.submittedMembers.size)
        viewModelScope.launch {
            clubRepository.assignMemberToTask(task.id, updated)
            clubRepository.updateTaskSubmissions(task.id, task.submittedMembers, stage.name, status)
        }
    }

    fun unassignMemberFromTask(task: ClubTask, memberUid: String) {
        val updatedAssignees = task.domainAssignees.toMutableMap().apply { remove(memberUid) }
        val updatedSubmitted = task.submittedMembers.toMutableMap().apply { remove(memberUid) }
        val (stage, status) = computeAutoStage(task.categoryEnum(), updatedAssignees.size, updatedSubmitted.size)
        viewModelScope.launch {
            clubRepository.assignMemberToTask(task.id, updatedAssignees)
            clubRepository.updateTaskSubmissions(task.id, updatedSubmitted, stage.name, status)
        }
    }

    fun submitMyWork(task: ClubTask) {
        val uid = _authState.value.currentUser?.uid ?: return
        if (uid !in task.domainAssignees.keys) return
        val updatedSubmitted = task.submittedMembers.toMutableMap().apply {
            put(uid, System.currentTimeMillis())
        }
        val (stage, status) = computeAutoStage(task.categoryEnum(), task.domainAssignees.size, updatedSubmitted.size)
        viewModelScope.launch {
            clubRepository.updateTaskSubmissions(task.id, updatedSubmitted, stage.name, status)
        }
    }

    private fun computeAutoStage(
        category: TaskCategory,
        totalAssigned: Int,
        submittedCount: Int
    ): Pair<WorkflowStage, TaskStatus> {
        val initial = if (category == TaskCategory.POST) WorkflowStage.DESIGN_CONTENT else WorkflowStage.COVERAGE
        return when {
            totalAssigned > 0 && submittedCount >= totalAssigned -> WorkflowStage.POSTED to TaskStatus.COMPLETED
            submittedCount > 0 -> WorkflowStage.SENIOR_VERIFICATION to TaskStatus.IN_PROGRESS
            totalAssigned > 0 -> (if (category == TaskCategory.POST) WorkflowStage.DESIGN_CONTENT else WorkflowStage.SORTING_EDITING) to TaskStatus.IN_PROGRESS
            else -> initial to TaskStatus.PENDING
        }
    }

    fun advanceTaskWorkflow(task: ClubTask) {
        val stages = if (task.categoryEnum() == TaskCategory.POST) {
            listOf(WorkflowStage.DESIGN_CONTENT, WorkflowStage.SENIOR_VERIFICATION, WorkflowStage.POSTED)
        } else {
            WorkflowStage.entries
        }
        val currentIdx = stages.indexOf(task.workflowStageEnum())
        val nextStage = if (currentIdx in 0 until stages.lastIndex) stages[currentIdx + 1] else WorkflowStage.POSTED
        val nextStatus = if (nextStage == WorkflowStage.POSTED) TaskStatus.COMPLETED else TaskStatus.IN_PROGRESS
        viewModelScope.launch {
            clubRepository.updateTaskWorkflowStage(task.id, nextStage.name, nextStatus)
        }
    }

    fun updateTaskStatus(taskId: String, status: TaskStatus) {
        viewModelScope.launch {
            clubRepository.updateTaskStatus(taskId, status)
        }
    }

    fun markEventDone(eventId: String) {
        viewModelScope.launch {
            clubRepository.markEventDone(eventId)
        }
    }

    fun deleteUser(uid: String) {
        viewModelScope.launch {
            clubRepository.deleteUser(uid)
        }
    }

    fun deleteEvent(eventId: String) {
        viewModelScope.launch {
            clubRepository.deleteEvent(eventId)
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            clubRepository.deleteTask(taskId)
        }
    }

    fun submitLeave(fromDate: String, toDate: String, reason: String) {
        val user = _authState.value.currentUser ?: return
        viewModelScope.launch {
            clubRepository.submitLeave(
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

    fun uploadProfilePhoto(imageBytes: ByteArray, fileName: String, onDone: (Boolean) -> Unit) {
        val user = _authState.value.currentUser ?: return
        viewModelScope.launch {
            ImageKitUploader.uploadImage(imageBytes, fileName)
                .onSuccess { url ->
                    clubRepository.updateProfilePhoto(user.uid, url)
                    _authState.value = _authState.value.copy(
                        currentUser = user.copy(photoUrl = url)
                    )
                    onDone(true)
                }
                .onFailure {
                    onDone(false)
                }
        }
    }
}
