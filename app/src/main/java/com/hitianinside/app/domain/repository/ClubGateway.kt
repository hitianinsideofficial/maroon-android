package com.hitianinside.app.domain.repository

import com.hitianinside.app.domain.model.ClubEvent
import com.hitianinside.app.domain.model.ClubIdea
import com.hitianinside.app.domain.model.ClubPoll
import com.hitianinside.app.domain.model.ClubTask
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.IdeaComment
import com.hitianinside.app.domain.model.LeaveApplication
import com.hitianinside.app.domain.model.TaskStatus
import kotlinx.coroutines.flow.Flow

interface ClubGateway {
    fun observeAllUsers(): Flow<List<ClubUser>>
    fun observeEvents(): Flow<List<ClubEvent>>
    fun observeTasks(): Flow<List<ClubTask>>
    fun observeLeaves(): Flow<List<LeaveApplication>>
    fun observePolls(): Flow<List<ClubPoll>>
    fun observeIdeas(): Flow<List<ClubIdea>>
    fun observeIdeaComments(ideaId: String): Flow<List<IdeaComment>>

    suspend fun startSync()
    fun stopSync()
    fun loadMoreTasks()
    fun loadMoreEvents()

    suspend fun createEvent(event: ClubEvent): Result<String>
    suspend fun markEventDone(eventId: String): Result<Unit>
    suspend fun deleteEvent(eventId: String): Result<Unit>

    suspend fun createTask(task: ClubTask): Result<String>
    suspend fun assignMemberToTask(taskId: String, domainAssignees: Map<String, String>): Result<Unit>
    suspend fun updateTaskSubmissions(
        taskId: String,
        submittedMembers: Map<String, Long>,
        stage: String,
        status: TaskStatus
    ): Result<Unit>

    suspend fun deleteTask(taskId: String): Result<Unit>

    suspend fun deleteUser(uid: String): Result<Unit>
    suspend fun updateMemberDetails(
        uid: String,
        name: String,
        domain: String,
        hierarchyLevel: String,
        position: String = ""
    ): Result<Unit>

    suspend fun updateProfilePhoto(uid: String, photoUrl: String): Result<Unit>

    suspend fun submitLeave(leave: LeaveApplication): Result<String>
    suspend fun updateLeaveStatus(leaveId: String, status: String, reviewedByName: String): Result<Unit>

    suspend fun updateTaskDetails(
        taskId: String,
        title: String,
        organisingBody: String,
        eventVenue: String,
        eventDate: String,
        eventTime: String
    ): Result<Unit>

    fun observeLatestAppVersion(): Flow<String>
    suspend fun updateLatestAppVersion(version: String): Result<Unit>
    suspend fun deletePoll(pollId: String): Result<Unit>
    suspend fun deleteLeave(leaveId: String): Result<Unit>
    suspend fun deleteIdea(ideaId: String): Result<Unit>
    suspend fun createPoll(poll: ClubPoll): Result<String>
    suspend fun terminatePoll(pollId: String): Result<Unit>
    suspend fun votePoll(pollId: String, votes: Map<String, Int>): Result<Unit>

    suspend fun createIdea(idea: ClubIdea): Result<String>
    suspend fun markIdeaDone(ideaId: String): Result<Unit>
    suspend fun voteIdeaComment(ideaId: String, commentId: String, votes: Map<String, Int>): Result<Unit>
    suspend fun addIdeaComment(comment: IdeaComment): Result<String>
}
