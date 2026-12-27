package com.hitianinside.app.domain.usecase

import com.hitianinside.app.domain.model.ClubTask
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.TaskCategory
import com.hitianinside.app.domain.model.TaskStatus
import com.hitianinside.app.domain.model.WorkflowStage
import com.hitianinside.app.domain.repository.ClubGateway

class CreateTaskUseCase(private val clubGateway: ClubGateway) {
    suspend operator fun invoke(
        creator: ClubUser,
        category: TaskCategory,
        title: String,
        eventDate: String,
        eventTime: String,
        organisingBody: String,
        venue: String,
        deadline: String
    ): Result<String> {
        val initialStage = if (category == TaskCategory.POST) {
            WorkflowStage.DESIGN_CONTENT
        } else {
            WorkflowStage.COVERAGE
        }
        return clubGateway.createTask(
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

class AssignMemberToTaskUseCase(private val clubGateway: ClubGateway) {
    suspend operator fun invoke(task: ClubTask, member: ClubUser) {
        val updated = task.domainAssignees.toMutableMap().apply {
            put(member.uid, "${member.name} (${member.domainEnum().displayName})")
        }
        val (stage, status) = TaskWorkflowRules.computeAutoStage(
            task.categoryEnum(),
            updated.size,
            task.submittedMembers.size
        )
        clubGateway.assignMemberToTask(task.id, updated)
        clubGateway.updateTaskSubmissions(task.id, task.submittedMembers, stage.name, status)
    }
}

class UnassignMemberFromTaskUseCase(private val clubGateway: ClubGateway) {
    suspend operator fun invoke(task: ClubTask, memberUid: String) {
        val updatedAssignees = task.domainAssignees.toMutableMap().apply { remove(memberUid) }
        val updatedSubmitted = task.submittedMembers.toMutableMap().apply { remove(memberUid) }
        val (stage, status) = TaskWorkflowRules.computeAutoStage(
            task.categoryEnum(),
            updatedAssignees.size,
            updatedSubmitted.size
        )
        clubGateway.assignMemberToTask(task.id, updatedAssignees)
        clubGateway.updateTaskSubmissions(task.id, updatedSubmitted, stage.name, status)
    }
}

class SubmitMyWorkUseCase(private val clubGateway: ClubGateway) {
    suspend operator fun invoke(task: ClubTask, uid: String) {
        if (uid !in task.domainAssignees.keys) return
        val updatedSubmitted = task.submittedMembers.toMutableMap().apply {
            put(uid, System.currentTimeMillis())
        }
        val (stage, status) = TaskWorkflowRules.computeAutoStage(
            task.categoryEnum(),
            task.domainAssignees.size,
            updatedSubmitted.size
        )
        clubGateway.updateTaskSubmissions(task.id, updatedSubmitted, stage.name, status)
    }
}

object TaskWorkflowRules {
    fun computeAutoStage(
        category: TaskCategory,
        totalAssigned: Int,
        submittedCount: Int
    ): Pair<WorkflowStage, TaskStatus> {
        val initial = if (category == TaskCategory.POST) {
            WorkflowStage.DESIGN_CONTENT
        } else {
            WorkflowStage.COVERAGE
        }
        return when {
            totalAssigned > 0 && submittedCount >= totalAssigned -> WorkflowStage.POSTED to TaskStatus.COMPLETED
            submittedCount > 0 -> WorkflowStage.SENIOR_VERIFICATION to TaskStatus.IN_PROGRESS
            totalAssigned > 0 -> (if (category == TaskCategory.POST) WorkflowStage.DESIGN_CONTENT else WorkflowStage.SORTING_EDITING) to TaskStatus.IN_PROGRESS
            else -> initial to TaskStatus.PENDING
        }
    }
}
