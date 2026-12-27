package com.hitianinside.app.data.remote

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import com.hitianinside.app.data.local.ClubLocalCache
import com.hitianinside.app.domain.model.ClubDomain
import com.hitianinside.app.domain.model.ClubEvent
import com.hitianinside.app.domain.model.ClubIdea
import com.hitianinside.app.domain.model.ClubPoll
import com.hitianinside.app.domain.model.ClubTask
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.IdeaComment
import com.hitianinside.app.domain.model.LeaveApplication
import com.hitianinside.app.domain.model.MeetingType
import com.hitianinside.app.domain.model.TaskCategory
import com.hitianinside.app.domain.model.TaskStatus
import com.hitianinside.app.domain.model.WorkflowStage
import com.hitianinside.app.domain.repository.ClubGateway
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class FirestoreClubRepository(
    private val firestore: FirebaseFirestore,
    private val localCache: ClubLocalCache
) : ClubGateway {

    private val usersCollection = firestore.collection("users")
    private val eventsCollection = firestore.collection("events")
    private val tasksCollection = firestore.collection("tasks")
    private val leavesCollection = firestore.collection("leaves")
    private val pollsCollection = firestore.collection("polls")
    private val ideasCollection = firestore.collection("ideas")

    private val syncScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val listeners = mutableListOf<ListenerRegistration>()
    private var eventsListener: ListenerRegistration? = null
    private var tasksListener: ListenerRegistration? = null
    private var eventsLimit = PAGE_SIZE
    private var tasksLimit = PAGE_SIZE

    companion object {
        private const val PAGE_SIZE = 25L
    }

    override fun observeAllUsers(): Flow<List<ClubUser>> = localCache.users
    override fun observeEvents(): Flow<List<ClubEvent>> = localCache.events
    override fun observeTasks(): Flow<List<ClubTask>> = localCache.tasks
    override fun observeLeaves(): Flow<List<LeaveApplication>> = localCache.leaves
    override fun observePolls(): Flow<List<ClubPoll>> = localCache.polls
    override fun observeIdeas(): Flow<List<ClubIdea>> = localCache.ideas

    override fun observeIdeaComments(ideaId: String): Flow<List<IdeaComment>> = callbackFlow {
        val reg = ideasCollection.document(ideaId)
            .collection("comments")
            .orderBy("createdAt", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error == null && snapshot != null) {
                    val items = snapshot.documents.map { doc ->
                        val rawVotes = doc.get("votes") as? Map<*, *>
                        val votes = rawVotes?.mapNotNull { (k, v) ->
                            val uid = k as? String ?: return@mapNotNull null
                            val num = (v as? Number)?.toInt() ?: return@mapNotNull null
                            uid to num
                        }?.toMap() ?: emptyMap()
                        IdeaComment(
                            id = doc.id,
                            ideaId = ideaId,
                            authorUid = doc.getString("authorUid").orEmpty(),
                            authorName = doc.getString("authorName").orEmpty(),
                            text = doc.getString("text").orEmpty(),
                            createdAtMillis = doc.getTimestamp("createdAt")?.toDate()?.time
                                ?: System.currentTimeMillis(),
                            votes = votes
                        )
                    }
                    trySend(items)
                }
            }
        awaitClose { reg.remove() }
    }

    override suspend fun startSync() {
        stopSync()
        eventsLimit = PAGE_SIZE
        tasksLimit = PAGE_SIZE
        listeners += usersCollection.limit(100L).addSnapshotListener { snapshot, error ->
            if (error == null && snapshot != null) {
                syncScope.launch {
                    localCache.updateUsers(snapshot.documents.mapNotNull { it.toObject(ClubUser::class.java) })
                }
            }
        }
        subscribeEvents()
        subscribeTasks()
        listeners += leavesCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(PAGE_SIZE)
            .addSnapshotListener { snapshot, error ->
                if (error == null && snapshot != null) {
                    syncScope.launch {
                        localCache.updateLeaves(snapshot.documents.mapNotNull { it.toLeaveApplication() })
                    }
                }
            }
        listeners += pollsCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(PAGE_SIZE)
            .addSnapshotListener { snapshot, error ->
                if (error == null && snapshot != null) {
                    syncScope.launch {
                        localCache.updatePolls(snapshot.documents.map { it.toClubPoll() })
                    }
                }
            }
        listeners += ideasCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(PAGE_SIZE)
            .addSnapshotListener { snapshot, error ->
                if (error == null && snapshot != null) {
                    syncScope.launch {
                        localCache.updateIdeas(snapshot.documents.map { it.toClubIdea() })
                    }
                }
            }
    }

    private fun subscribeEvents() {
        eventsListener?.remove()
        eventsListener = eventsCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(eventsLimit)
            .addSnapshotListener { snapshot, error ->
                if (error == null && snapshot != null) {
                    syncScope.launch {
                        localCache.updateEvents(snapshot.documents.mapNotNull { it.toClubEvent() })
                    }
                }
            }
    }

    private fun subscribeTasks() {
        tasksListener?.remove()
        tasksListener = tasksCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(tasksLimit)
            .addSnapshotListener { snapshot, error ->
                if (error == null && snapshot != null) {
                    syncScope.launch {
                        localCache.updateTasks(snapshot.documents.mapNotNull { it.toClubTask() })
                    }
                }
            }
    }

    override fun loadMoreTasks() {
        tasksLimit += PAGE_SIZE
        subscribeTasks()
    }

    override fun loadMoreEvents() {
        eventsLimit += PAGE_SIZE
        subscribeEvents()
    }

    override fun stopSync() {
        syncScope.coroutineContext.cancelChildren()
        listeners.forEach { it.remove() }
        listeners.clear()
        eventsListener?.remove()
        eventsListener = null
        tasksListener?.remove()
        tasksListener = null
        localCache.clear()
    }

    override suspend fun createEvent(event: ClubEvent): Result<String> = runCatching {
        val docRef = eventsCollection.document()
        val payload = mapOf(
            "id" to docRef.id,
            "title" to event.title,
            "description" to event.description,
            "meetingType" to event.meetingType,
            "locationOrLink" to event.locationOrLink,
            "eventDate" to event.eventDate,
            "eventTime" to event.eventTime,
            "domain" to event.domain,
            "createdByUid" to event.createdByUid,
            "createdByName" to event.createdByName,
            "assignedSeniorUids" to event.assignedSeniorUids,
            "isCompleted" to event.isCompleted,
            "createdAt" to Timestamp.now()
        )
        docRef.set(payload).await()
        com.hitianinside.app.notifications.PushNotificationClient.notifyMeetingScheduled(
            event.title,
            "${event.eventDate} ${event.eventTime}".trim()
        )
        docRef.id
    }


    override suspend fun markEventDone(eventId: String): Result<Unit> {
        val previous = localCache.optimisticUpdateEvent(eventId) { it.copy(isCompleted = true) }
        return runCatching {
            eventsCollection.document(eventId).update("isCompleted", true).await()
        Unit
        }.onFailure {
            localCache.updateEvents(previous)
        }
    }

    override suspend fun deleteEvent(eventId: String): Result<Unit> {
        val previous = localCache.optimisticDeleteEvent(eventId)
        return runCatching {
            eventsCollection.document(eventId).delete().await()
        Unit
        }.onFailure {
            localCache.updateEvents(previous)
        }
    }

    override suspend fun createTask(task: ClubTask): Result<String> = runCatching {
        val docRef = tasksCollection.document()
        val payload = mapOf(
            "id" to docRef.id,
            "category" to task.category,
            "title" to task.title,
            "eventDate" to task.eventDate,
            "eventTime" to task.eventTime,
            "organisingBody" to task.organisingBody,
            "venue" to task.venue,
            "deadline" to task.deadline,
            "workflowStage" to task.workflowStage,
            "domainAssignees" to task.domainAssignees,
            "submittedMembers" to task.submittedMembers,
            "createdByUid" to task.createdByUid,
            "createdByName" to task.createdByName,
            "status" to task.status,
            "createdAt" to Timestamp.now()
        )
        docRef.set(payload).await()
        docRef.id
    }


    override suspend fun assignMemberToTask(taskId: String, domainAssignees: Map<String, String>): Result<Unit> {
        val previous = localCache.optimisticUpdateTask(taskId) { it.copy(domainAssignees = domainAssignees) }
        return runCatching {
            tasksCollection.document(taskId).update("domainAssignees", domainAssignees).await()
            val taskTitle = previous.find { it.id == taskId }?.title ?: "a task"
            val uids = domainAssignees.values
                .flatMap { it.split(",") }
                .map { it.trim() }
                .filter { it.isNotEmpty() }
            com.hitianinside.app.notifications.PushNotificationClient.notifyTaskAssigned(taskTitle, uids)
        Unit
        }.onFailure {
            localCache.updateTasks(previous)
        }
    }

    override suspend fun updateTaskSubmissions(
        taskId: String,
        submittedMembers: Map<String, Long>,
        stage: String,
        status: TaskStatus
    ): Result<Unit> {
        val previous = localCache.optimisticUpdateTask(taskId) {
            it.copy(submittedMembers = submittedMembers, workflowStage = stage, status = status.name)
        }
        return runCatching {
            tasksCollection.document(taskId).update(
                mapOf(
                    "submittedMembers" to submittedMembers,
                    "workflowStage" to stage,
                    "status" to status.name
                )
            ).await()
        Unit
        }.onFailure {
            localCache.updateTasks(previous)
        }
    }

    override suspend fun deleteTask(taskId: String): Result<Unit> {
        val previous = localCache.optimisticDeleteTask(taskId)
        return runCatching {
            tasksCollection.document(taskId).delete().await()
        Unit
        }.onFailure {
            localCache.updateTasks(previous)
        }
    }

    override suspend fun deleteUser(uid: String): Result<Unit> {
        val previous = localCache.optimisticDeleteUser(uid)
        return runCatching {
            usersCollection.document(uid).delete().await()
        Unit
        }.onFailure {
            localCache.updateUsers(previous)
        }
    }

    override suspend fun updateMemberDetails(
        uid: String,
        name: String,
        domain: String,
        hierarchyLevel: String,
        position: String
    ): Result<Unit> {
        val previous = localCache.optimisticUpdateUser(uid) {
            it.copy(name = name, domain = domain, hierarchyLevel = hierarchyLevel, position = position)
        }
        return runCatching {
            usersCollection.document(uid).update(
                mapOf(
                    "name" to name,
                    "domain" to domain,
                    "hierarchyLevel" to hierarchyLevel,
                    "position" to position
                )
            ).await()
        Unit
        }.onFailure {
            localCache.updateUsers(previous)
        }
    }

    override suspend fun updateProfilePhoto(uid: String, photoUrl: String): Result<Unit> = runCatching {
        usersCollection.document(uid).update("photoUrl", photoUrl).await()
        Unit
    }

    override suspend fun submitLeave(leave: LeaveApplication): Result<String> = runCatching {
        val docRef = leavesCollection.document()
        val payload = mapOf(
            "id" to docRef.id,
            "uid" to leave.uid,
            "userName" to leave.userName,
            "domain" to leave.domain,
            "fromDate" to leave.fromDate,
            "toDate" to leave.toDate,
            "reason" to leave.reason,
            "status" to leave.status,
            "createdAt" to Timestamp.now()
        )
        docRef.set(payload).await()
        com.hitianinside.app.notifications.PushNotificationClient.notifyLeaveApplied(leave.userName)
        docRef.id
    }


    override suspend fun updateLeaveStatus(leaveId: String, status: String, reviewedByName: String): Result<Unit> =
        runCatching {
            leavesCollection.document(leaveId).update(
                mapOf(
                    "status" to status,
                    "reviewedByName" to reviewedByName
                )
            ).await()
        Unit
        }

    override fun observeLatestAppVersion(): Flow<String> = callbackFlow {
        val reg = firestore.collection("app_config").document("version")
            .addSnapshotListener { snap, _ ->
                trySend(snap?.getString("latestVersion")?.takeIf { it.isNotBlank() } ?: "1.0.0")
            }
        awaitClose { reg.remove() }
    }

    override suspend fun updateLatestAppVersion(version: String): Result<Unit> = runCatching {
        firestore.collection("app_config").document("version")
            .set(mapOf("latestVersion" to version.trim()), com.google.firebase.firestore.SetOptions.merge())
            .await()
        Unit
    }

    override suspend fun deletePoll(pollId: String): Result<Unit> = runCatching {
        pollsCollection.document(pollId).delete().await()
        Unit
    }

    override suspend fun deleteLeave(leaveId: String): Result<Unit> = runCatching {
        leavesCollection.document(leaveId).delete().await()
        Unit
    }

    override suspend fun deleteIdea(ideaId: String): Result<Unit> = runCatching {
        ideasCollection.document(ideaId).delete().await()
        Unit
    }

    override suspend fun updateTaskDetails(
        taskId: String,
        title: String,
        organisingBody: String,
        eventVenue: String,
        eventDate: String,
        eventTime: String
    ): Result<Unit> = runCatching {
        tasksCollection.document(taskId).update(
            mapOf(
                "title" to title,
                "organisingBody" to organisingBody,
                "eventVenue" to eventVenue,
                "eventDate" to eventDate,
                "eventTime" to eventTime
            )
        ).await()
        Unit
    }

    override suspend fun createPoll(poll: ClubPoll): Result<String> = runCatching {
        val docRef = pollsCollection.document()
        val payload = mapOf(
            "id" to docRef.id,
            "question" to poll.question,
            "options" to poll.options,
            "votes" to poll.votes,
            "createdByUid" to poll.createdByUid,
            "createdByName" to poll.createdByName,
            "createdAt" to Timestamp.now(),
            "expiresAtMillis" to poll.expiresAtMillis,
            "isTerminated" to poll.isTerminated
        )
        docRef.set(payload).await()
        docRef.id
    }


    override suspend fun terminatePoll(pollId: String): Result<Unit> = runCatching {
        pollsCollection.document(pollId).update("isTerminated", true).await()
        Unit
    }

    override suspend fun votePoll(pollId: String, votes: Map<String, Int>): Result<Unit> {
        val previous = localCache.optimisticVotePoll(pollId, votes)
        return runCatching {
            pollsCollection.document(pollId).update("votes", votes).await()
        Unit
        }.onFailure {
            localCache.updatePolls(previous)
        }
    }

    override suspend fun createIdea(idea: ClubIdea): Result<String> = runCatching {
        val docRef = ideasCollection.document()
        val payload = mapOf(
            "id" to docRef.id,
            "title" to idea.title,
            "description" to idea.description,
            "createdByUid" to idea.createdByUid,
            "createdByName" to idea.createdByName,
            "createdAt" to Timestamp.now(),
            "isDone" to idea.isDone
        )
        docRef.set(payload).await()
        docRef.id
    }


    override suspend fun markIdeaDone(ideaId: String): Result<Unit> = runCatching {
        ideasCollection.document(ideaId).update("isDone", true).await()
        Unit
    }

    override suspend fun voteIdeaComment(
        ideaId: String,
        commentId: String,
        votes: Map<String, Int>
    ): Result<Unit> = runCatching {
        ideasCollection.document(ideaId)
            .collection("comments")
            .document(commentId)
            .update("votes", votes)
            .await()
        Unit
    }

    override suspend fun addIdeaComment(comment: IdeaComment): Result<String> = runCatching {
        val docRef = ideasCollection.document(comment.ideaId).collection("comments").document()
        val payload = mapOf(
            "id" to docRef.id,
            "ideaId" to comment.ideaId,
            "authorUid" to comment.authorUid,
            "authorName" to comment.authorName,
            "text" to comment.text,
            "createdAt" to Timestamp.now()
        )
        docRef.set(payload).await()
        docRef.id
    }


    @Suppress("UNCHECKED_CAST")
    private fun DocumentSnapshot.toClubEvent(): ClubEvent = ClubEvent(
        id = id,
        title = getString("title").orEmpty(),
        description = getString("description").orEmpty(),
        meetingType = getString("meetingType") ?: MeetingType.ONLINE.name,
        locationOrLink = getString("locationOrLink").orEmpty(),
        eventDate = getString("eventDate").orEmpty(),
        eventTime = getString("eventTime").orEmpty(),
        domain = getString("domain") ?: "GENERAL",
        createdByUid = getString("createdByUid").orEmpty(),
        createdByName = getString("createdByName").orEmpty(),
        assignedSeniorUids = (get("assignedSeniorUids") as? List<String>).orEmpty(),
        isCompleted = getBoolean("isCompleted") ?: getBoolean("completed") ?: false,
        createdAtMillis = getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis()
    )

    @Suppress("UNCHECKED_CAST")
    private fun DocumentSnapshot.toClubTask(): ClubTask {
        val rawAssignees = (get("domainAssignees") as? Map<String, Any?>).orEmpty()
            .mapValues { it.value?.toString().orEmpty() }
        val rawSubmissions = (get("submittedMembers") as? Map<String, Any?>).orEmpty()
            .mapValues { (it.value as? Number)?.toLong() ?: 0L }
        return ClubTask(
            id = id,
            category = getString("category") ?: TaskCategory.EVENT.name,
            title = getString("title").orEmpty(),
            eventDate = getString("eventDate").orEmpty(),
            eventTime = getString("eventTime").orEmpty(),
            organisingBody = getString("organisingBody").orEmpty(),
            venue = getString("venue").orEmpty(),
            deadline = getString("deadline").orEmpty(),
            workflowStage = getString("workflowStage") ?: WorkflowStage.COVERAGE.name,
            domainAssignees = rawAssignees,
            submittedMembers = rawSubmissions,
            createdByUid = getString("createdByUid").orEmpty(),
            createdByName = getString("createdByName").orEmpty(),
            status = getString("status") ?: TaskStatus.PENDING.name,
            createdAtMillis = getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis()
        )
    }

    private fun DocumentSnapshot.toLeaveApplication(): LeaveApplication = LeaveApplication(
        id = id,
        uid = getString("uid").orEmpty(),
        userName = getString("userName").orEmpty(),
        domain = getString("domain") ?: ClubDomain.PHOTOGRAPHY.name,
        fromDate = getString("fromDate").orEmpty(),
        toDate = getString("toDate").orEmpty(),
        reason = getString("reason").orEmpty(),
        status = getString("status") ?: "Pending",
        createdAtMillis = getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis()
    )

    @Suppress("UNCHECKED_CAST")
    private fun DocumentSnapshot.toClubPoll(): ClubPoll {
        val rawOptions = (get("options") as? List<String>).orEmpty()
        val rawVotes = (get("votes") as? Map<String, Any?>).orEmpty()
            .mapValues { (it.value as? Number)?.toInt() ?: 0 }
        return ClubPoll(
            id = id,
            question = getString("question").orEmpty(),
            options = rawOptions,
            votes = rawVotes,
            createdByUid = getString("createdByUid").orEmpty(),
            createdByName = getString("createdByName").orEmpty(),
            createdAtMillis = getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis()
        )
    }

    private fun DocumentSnapshot.toClubIdea(): ClubIdea = ClubIdea(
        id = id,
        title = getString("title").orEmpty(),
        description = getString("description").orEmpty(),
        createdByUid = getString("createdByUid").orEmpty(),
        createdByName = getString("createdByName").orEmpty(),
        createdAtMillis = getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis()
    )
}


