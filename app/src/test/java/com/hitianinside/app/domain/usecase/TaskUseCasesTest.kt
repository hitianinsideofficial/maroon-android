package com.hitianinside.app.domain.usecase

import com.hitianinside.app.domain.model.ClubDomain
import com.hitianinside.app.domain.model.ClubEvent
import com.hitianinside.app.domain.model.ClubIdea
import com.hitianinside.app.domain.model.ClubPoll
import com.hitianinside.app.domain.model.ClubTask
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.IdeaComment
import com.hitianinside.app.domain.model.LeaveApplication
import com.hitianinside.app.domain.model.TaskCategory
import com.hitianinside.app.domain.model.TaskStatus
import com.hitianinside.app.domain.model.WorkflowStage
import com.hitianinside.app.domain.repository.ClubGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskUseCasesTest {

    private class FakeClubGateway : ClubGateway {
        val tasksFlow = MutableStateFlow<List<ClubTask>>(emptyList())
        override fun observeAllUsers(): Flow<List<ClubUser>> = MutableStateFlow(emptyList())
        override fun observeEvents(): Flow<List<ClubEvent>> = MutableStateFlow(emptyList())
        override fun observeTasks(): Flow<List<ClubTask>> = tasksFlow
        override fun observeLeaves(): Flow<List<LeaveApplication>> = MutableStateFlow(emptyList())
        override fun observePolls(): Flow<List<ClubPoll>> = MutableStateFlow(emptyList())
        override fun observeIdeas(): Flow<List<ClubIdea>> = MutableStateFlow(emptyList())
        override fun observeIdeaComments(ideaId: String): Flow<List<IdeaComment>> = MutableStateFlow(emptyList())
        override suspend fun startSync() {}
        override fun stopSync() {}
        override fun loadMoreTasks() {}
        override fun loadMoreEvents() {}
        override suspend fun createEvent(event: ClubEvent) = Result.success("e1")
        override suspend fun markEventDone(eventId: String) = Result.success(Unit)
        override suspend fun deleteEvent(eventId: String) = Result.success(Unit)
        override suspend fun createTask(task: ClubTask): Result<String> {
            tasksFlow.value = tasksFlow.value + task.copy(id = "t1")
            return Result.success("t1")
        }

        override suspend fun assignMemberToTask(taskId: String, domainAssignees: Map<String, String>): Result<Unit> {
            tasksFlow.value = tasksFlow.value.map {
                if (it.id == taskId) it.copy(domainAssignees = domainAssignees) else it
            }
            return Result.success(Unit)
        }

        override suspend fun updateTaskSubmissions(
            taskId: String,
            submittedMembers: Map<String, Long>,
            stage: String,
            status: TaskStatus
        ): Result<Unit> {
            tasksFlow.value = tasksFlow.value.map {
                if (it.id == taskId) it.copy(
                    submittedMembers = submittedMembers,
                    workflowStage = stage,
                    status = status.name
                )
                else it
            }
            return Result.success(Unit)
        }

        override suspend fun deleteTask(taskId: String) = Result.success(Unit)
        override suspend fun deleteUser(uid: String) = Result.success(Unit)
        override suspend fun updateMemberDetails(
            uid: String,
            name: String,
            domain: String,
            hierarchyLevel: String,
            position: String
        ) = Result.success(Unit)

        override suspend fun updateProfilePhoto(uid: String, photoUrl: String) = Result.success(Unit)
        override suspend fun submitLeave(leave: LeaveApplication) = Result.success("l1")
        override suspend fun updateLeaveStatus(leaveId: String, status: String, reviewedByName: String) =
            Result.success(Unit)

        override suspend fun updateTaskDetails(
            taskId: String,
            title: String,
            organisingBody: String,
            eventVenue: String,
            eventDate: String,
            eventTime: String
        ) = Result.success(Unit)

        override fun observeLatestAppVersion() = kotlinx.coroutines.flow.flowOf("1.0.0")
        override suspend fun updateLatestAppVersion(version: String) = Result.success(Unit)
        override suspend fun deletePoll(pollId: String) = Result.success(Unit)
        override suspend fun deleteLeave(leaveId: String) = Result.success(Unit)
        override suspend fun deleteIdea(ideaId: String) = Result.success(Unit)
        override suspend fun createPoll(poll: ClubPoll) = Result.success("p1")
        override suspend fun terminatePoll(pollId: String) = Result.success(Unit)
        override suspend fun votePoll(pollId: String, votes: Map<String, Int>) = Result.success(Unit)
        override suspend fun createIdea(idea: ClubIdea) = Result.success("i1")
        override suspend fun markIdeaDone(ideaId: String) = Result.success(Unit)
        override suspend fun voteIdeaComment(ideaId: String, commentId: String, votes: Map<String, Int>) =
            Result.success(Unit)

        override suspend fun addIdeaComment(comment: IdeaComment) = Result.success("c1")
    }

    @Test
    fun `create assign and submit work completes task`() = runTest {
        val gateway = FakeClubGateway()
        val creator = ClubUser(uid = "u1", name = "Lead", domain = ClubDomain.WEB_APP_DEV.name)
        val member = ClubUser(uid = "u2", name = "Designer", domain = ClubDomain.GRAPHIC_DESIGN.name)

        CreateTaskUseCase(gateway)(
            creator = creator,
            category = TaskCategory.POST,
            title = "Christmas Post",
            eventDate = "25 Dec 2026",
            eventTime = "",
            organisingBody = "",
            venue = "",
            deadline = "24 Dec 2026"
        )
        val created = gateway.tasksFlow.value.first()
        AssignMemberToTaskUseCase(gateway)(created, member)

        val assigned = gateway.tasksFlow.value.first()
        assertTrue(member.uid in assigned.domainAssignees)

        SubmitMyWorkUseCase(gateway)(assigned, member.uid)
        val completed = gateway.tasksFlow.value.first()
        assertEquals(WorkflowStage.POSTED.name, completed.workflowStage)
        assertEquals(TaskStatus.COMPLETED.name, completed.status)
    }
}
