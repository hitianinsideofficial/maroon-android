package com.hitianinside.app.data.local

import com.hitianinside.app.domain.model.ClubTask
import com.hitianinside.app.domain.model.WorkflowStage
import org.junit.Assert.assertEquals
import org.junit.Test

class ClubLocalCacheTest {

    @Test
    fun `optimisticUpdateTask updates item immediately and allows rollback`() {
        val cache = ClubLocalCache()
        val initial = ClubTask(id = "t1", title = "Hackathon", workflowStage = WorkflowStage.COVERAGE.name)
        cache.updateTasks(listOf(initial))

        val previous = cache.optimisticUpdateTask("t1") {
            it.copy(workflowStage = WorkflowStage.POSTED.name)
        }

        assertEquals(WorkflowStage.POSTED.name, cache.tasks.value.first().workflowStage)

        // Rollback on simulated failure
        cache.updateTasks(previous)
        assertEquals(WorkflowStage.COVERAGE.name, cache.tasks.value.first().workflowStage)
    }
}
