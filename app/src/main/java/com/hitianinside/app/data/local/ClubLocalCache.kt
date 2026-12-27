package com.hitianinside.app.data.local

import com.hitianinside.app.domain.model.ClubEvent
import com.hitianinside.app.domain.model.ClubIdea
import com.hitianinside.app.domain.model.ClubPoll
import com.hitianinside.app.domain.model.ClubTask
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.LeaveApplication
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Authoritative local Single Source of Truth (SSOT) for club entities.
 * UI observes this cache while remote Firestore sync jobs update it.
 */
class ClubLocalCache {
    private val _users = MutableStateFlow<List<ClubUser>>(emptyList())
    val users: StateFlow<List<ClubUser>> = _users.asStateFlow()

    private val _events = MutableStateFlow<List<ClubEvent>>(emptyList())
    val events: StateFlow<List<ClubEvent>> = _events.asStateFlow()

    private val _tasks = MutableStateFlow<List<ClubTask>>(emptyList())
    val tasks: StateFlow<List<ClubTask>> = _tasks.asStateFlow()

    private val _leaves = MutableStateFlow<List<LeaveApplication>>(emptyList())
    val leaves: StateFlow<List<LeaveApplication>> = _leaves.asStateFlow()

    private val _polls = MutableStateFlow<List<ClubPoll>>(emptyList())
    val polls: StateFlow<List<ClubPoll>> = _polls.asStateFlow()

    private val _ideas = MutableStateFlow<List<ClubIdea>>(emptyList())
    val ideas: StateFlow<List<ClubIdea>> = _ideas.asStateFlow()

    fun updateUsers(items: List<ClubUser>) {
        _users.value = items
    }

    fun updateEvents(items: List<ClubEvent>) {
        _events.value = items
    }

    fun updateTasks(items: List<ClubTask>) {
        _tasks.value = items
    }

    fun updateLeaves(items: List<LeaveApplication>) {
        _leaves.value = items
    }

    fun updatePolls(items: List<ClubPoll>) {
        _polls.value = items
    }

    fun updateIdeas(items: List<ClubIdea>) {
        _ideas.value = items
    }

    fun optimisticVotePoll(pollId: String, votes: Map<String, Int>): List<ClubPoll> {
        val previous = _polls.value
        _polls.value = previous.map { if (it.id == pollId) it.copy(votes = votes) else it }
        return previous
    }

    fun optimisticUpdateTask(taskId: String, transform: (ClubTask) -> ClubTask): List<ClubTask> {
        val previous = _tasks.value
        _tasks.value = previous.map { if (it.id == taskId) transform(it) else it }
        return previous
    }

    fun optimisticUpdateEvent(eventId: String, transform: (ClubEvent) -> ClubEvent): List<ClubEvent> {
        val previous = _events.value
        _events.value = previous.map { if (it.id == eventId) transform(it) else it }
        return previous
    }

    fun optimisticDeleteUser(uid: String): List<ClubUser> {
        val previous = _users.value
        _users.value = previous.filterNot { it.uid == uid }
        return previous
    }

    fun optimisticUpdateUser(uid: String, transform: (ClubUser) -> ClubUser): List<ClubUser> {
        val previous = _users.value
        _users.value = previous.map { if (it.uid == uid) transform(it) else it }
        return previous
    }

    fun optimisticDeleteEvent(eventId: String): List<ClubEvent> {
        val previous = _events.value
        _events.value = previous.filterNot { it.id == eventId }
        return previous
    }

    fun optimisticDeleteTask(taskId: String): List<ClubTask> {
        val previous = _tasks.value
        _tasks.value = previous.filterNot { it.id == taskId }
        return previous
    }

    fun clear() {
        _users.value = emptyList()
        _events.value = emptyList()
        _tasks.value = emptyList()
        _leaves.value = emptyList()
        _polls.value = emptyList()
        _ideas.value = emptyList()
    }
}
