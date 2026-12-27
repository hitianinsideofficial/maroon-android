package com.hitianinside.app.domain.usecase

import com.hitianinside.app.domain.model.TaskCategory
import com.hitianinside.app.domain.model.TaskStatus
import com.hitianinside.app.domain.model.WorkflowStage
import org.junit.Assert.assertEquals
import org.junit.Test

class TaskWorkflowRulesTest {

    @Test
    fun `unassigned event task stays in coverage pending`() {
        val (stage, status) = TaskWorkflowRules.computeAutoStage(
            category = TaskCategory.EVENT,
            totalAssigned = 0,
            submittedCount = 0
        )
        assertEquals(WorkflowStage.COVERAGE, stage)
        assertEquals(TaskStatus.PENDING, status)
    }

    @Test
    fun `assigned post task with partial submissions moves to senior verification`() {
        val (stage, status) = TaskWorkflowRules.computeAutoStage(
            category = TaskCategory.POST,
            totalAssigned = 3,
            submittedCount = 1
        )
        assertEquals(WorkflowStage.SENIOR_VERIFICATION, stage)
        assertEquals(TaskStatus.IN_PROGRESS, status)
    }

    @Test
    fun `task with all assigned members submitted moves to posted completed`() {
        val (stage, status) = TaskWorkflowRules.computeAutoStage(
            category = TaskCategory.EVENT,
            totalAssigned = 2,
            submittedCount = 2
        )
        assertEquals(WorkflowStage.POSTED, stage)
        assertEquals(TaskStatus.COMPLETED, status)
    }
}
