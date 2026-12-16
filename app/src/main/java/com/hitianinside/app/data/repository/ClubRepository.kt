package com.hitianinside.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.hitianinside.app.data.model.ClubEvent
import com.hitianinside.app.data.model.ClubTask
import com.hitianinside.app.data.model.ClubUser
import com.hitianinside.app.data.model.HierarchyLevel
import com.hitianinside.app.data.model.LeaveApplication
import com.hitianinside.app.data.model.TaskStatus
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ClubRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val usersCollection = firestore.collection("users")
    private val eventsCollection = firestore.collection("events")
    private val tasksCollection = firestore.collection("tasks")
    private val leavesCollection = firestore.collection("leaves")

    fun observeAllUsers(): Flow<List<ClubUser>> = callbackFlow {
        val listener = usersCollection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                trySend(emptyList())
                return@addSnapshotListener
            }
            val users = snapshot?.toObjects(ClubUser::class.java).orEmpty()
            trySend(users)
        }
        awaitClose { listener.remove() }
    }

    fun observeEvents(): Flow<List<ClubEvent>> = callbackFlow {
        val listener = eventsCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val events = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(ClubEvent::class.java)?.copy(
                        id = doc.id,
                        isCompleted = doc.getBoolean("isCompleted") ?: doc.getBoolean("completed") ?: false
                    )
                }.orEmpty()
                trySend(events)
            }
        awaitClose { listener.remove() }
    }

    fun observeTasks(): Flow<List<ClubTask>> = callbackFlow {
        val listener = tasksCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val tasks = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(ClubTask::class.java)?.copy(id = doc.id)
                }.orEmpty()
                trySend(tasks)
            }
        awaitClose { listener.remove() }
    }

    suspend fun createEvent(event: ClubEvent): Result<String> = runCatching {
        val docRef = eventsCollection.document()
        val payload = event.copy(id = docRef.id)
        docRef.set(payload).await()
        docRef.id
    }

    suspend fun assignTask(task: ClubTask): Result<String> = runCatching {
        val docRef = tasksCollection.document()
        val payload = task.copy(id = docRef.id)
        docRef.set(payload).await()
        docRef.id
    }

    suspend fun updateTaskStatus(taskId: String, status: TaskStatus): Result<Unit> = runCatching {
        tasksCollection.document(taskId).update("status", status.name).await()
    }

    suspend fun updateTaskWorkflowStage(taskId: String, stage: String, status: TaskStatus): Result<Unit> = runCatching {
        tasksCollection.document(taskId).update(
            mapOf("workflowStage" to stage, "status" to status.name)
        ).await()
    }

    suspend fun assignMemberToTask(taskId: String, domainAssignees: Map<String, String>): Result<Unit> = runCatching {
        tasksCollection.document(taskId).update("domainAssignees", domainAssignees).await()
    }

    suspend fun updateTaskSubmissions(
        taskId: String,
        submittedMembers: Map<String, Long>,
        stage: String,
        status: TaskStatus
    ): Result<Unit> = runCatching {
        tasksCollection.document(taskId).update(
            mapOf(
                "submittedMembers" to submittedMembers,
                "workflowStage" to stage,
                "status" to status.name
            )
        ).await()
    }

    suspend fun markEventDone(eventId: String): Result<Unit> = runCatching {
        eventsCollection.document(eventId).update("isCompleted", true).await()
    }

    suspend fun deleteUser(uid: String): Result<Unit> = runCatching {
        usersCollection.document(uid).delete().await()
    }

    suspend fun deleteEvent(eventId: String): Result<Unit> = runCatching {
        eventsCollection.document(eventId).delete().await()
    }

    suspend fun deleteTask(taskId: String): Result<Unit> = runCatching {
        tasksCollection.document(taskId).delete().await()
    }

    fun observeLeaves(): Flow<List<LeaveApplication>> = callbackFlow {
        val listener = leavesCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val leaves = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(LeaveApplication::class.java)?.copy(id = doc.id)
                }.orEmpty()
                trySend(leaves)
            }
        awaitClose { listener.remove() }
    }

    suspend fun submitLeave(leave: LeaveApplication): Result<String> = runCatching {
        val docRef = leavesCollection.document()
        docRef.set(leave.copy(id = docRef.id)).await()
        docRef.id
    }

    suspend fun updateProfilePhoto(uid: String, photoUrl: String): Result<Unit> = runCatching {
        usersCollection.document(uid).update("photoUrl", photoUrl).await()
    }

    suspend fun getUsersByHierarchy(level: HierarchyLevel): List<ClubUser> {
        val snapshot = usersCollection
            .whereEqualTo("hierarchyLevel", level.name)
            .get()
            .await()
        return snapshot.toObjects(ClubUser::class.java)
    }
}
