package com.hitianinside.app.domain.model

import androidx.compose.runtime.Immutable

enum class HierarchyLevel(val displayName: String) {
    MEMBER("Member"),
    DOMAIN_SENIOR("Domain Senior"),
    TEAM_DOMAIN_LEAD("Team & Domain Lead")
}

enum class ClubDomain(val displayName: String, val shortCode: String) {
    PHOTOGRAPHY("Photographer", "PH"),
    VIDEO_EDITING("Video Editor", "VE"),
    GRAPHIC_DESIGN("Graphic Designer", "GD"),
    PUBLIC_RELATIONS("Public Relation Manager", "PR"),
    CONTENT_WRITING("Content Writer", "CW"),
    WEB_APP_DEV("Web/App Developer", "DEV")
}

enum class LeadPosition(val displayName: String) {
    TEAM_HEAD("Team Head"),
    TREASURER("Treasurer"),
    MEDIA_HEAD("Media Head"),
    CONTENT_HEAD("Content Head"),
    EDITOR_IN_CHIEF("Editor in Chief"),
    PHOTOGRAPHY_HEAD("Photography Head"),
    GRAPHICS_HEAD("Graphics Head"),
    VIDEO_EDITING_HEAD("Video Editing Head"),
    TECH_EVENT_HEAD("Tech and Event Head")
}

enum class TaskCategory(val displayName: String) {
    EVENT("Event"),
    POST("Post"),
    INSIDE_EVENT("Inside Events")
}

enum class WorkflowStage(val displayName: String) {
    COVERAGE("Event Coverage (Photo/Video)"),
    SORTING_EDITING("Sorting & Editing"),
    DESIGN_CONTENT("Design & Caption"),
    SENIOR_VERIFICATION("Senior Verification"),
    POSTED("Posted / Done")
}

enum class TaskStatus(val displayName: String) {
    PENDING("Pending"),
    IN_PROGRESS("In Progress"),
    IN_REVIEW("In Review"),
    COMPLETED("Completed")
}

enum class MeetingType(val displayName: String) {
    ONLINE("Online"),
    OFFLINE("Offline")
}

@Immutable
data class ClubUser(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val domain: String = ClubDomain.PHOTOGRAPHY.name,
    val hierarchyLevel: String = HierarchyLevel.MEMBER.name,
    val position: String = "",
    val photoUrl: String = ""
) {
    fun domainEnum(): ClubDomain =
        ClubDomain.entries.find { it.name == domain } ?: ClubDomain.PHOTOGRAPHY

    fun hierarchyEnum(): HierarchyLevel =
        HierarchyLevel.entries.find { it.name == hierarchyLevel } ?: HierarchyLevel.MEMBER

    fun positionEnum(): LeadPosition =
        LeadPosition.entries.find { it.name == position } ?: LeadPosition.TEAM_HEAD

    fun roleDetailLabel(): String =
        if (hierarchyEnum() == HierarchyLevel.TEAM_DOMAIN_LEAD && position.isNotBlank()) {
            positionEnum().displayName
        } else {
            domainEnum().displayName
        }

    fun isSuperAdmin(): Boolean =
        email.equals("jcsyan7@gmail.com", ignoreCase = true) ||
            domainEnum() == ClubDomain.WEB_APP_DEV
}

@Immutable
data class ClubEvent(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val meetingType: String = MeetingType.ONLINE.name,
    val locationOrLink: String = "",
    val eventDate: String = "",
    val eventTime: String = "",
    val domain: String = "GENERAL",
    val createdByUid: String = "",
    val createdByName: String = "",
    val assignedSeniorUids: List<String> = emptyList(),
    val isCompleted: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis()
) {
    fun meetingTypeEnum(): MeetingType =
        MeetingType.entries.find { it.name == meetingType } ?: MeetingType.ONLINE

    fun domainDisplayName(): String =
        if (domain == "GENERAL") "General"
        else ClubDomain.entries.find { it.name == domain }?.displayName ?: "General"
}

@Immutable
data class ClubTask(
    val id: String = "",
    val category: String = TaskCategory.EVENT.name,
    val title: String = "",
    val eventDate: String = "",
    val eventTime: String = "",
    val organisingBody: String = "",
    val venue: String = "",
    val deadline: String = "",
    val workflowStage: String = WorkflowStage.COVERAGE.name,
    val domainAssignees: Map<String, String> = emptyMap(),
    val submittedMembers: Map<String, Long> = emptyMap(),
    val createdByUid: String = "",
    val createdByName: String = "",
    val status: String = TaskStatus.PENDING.name,
    val createdAtMillis: Long = System.currentTimeMillis()
) {
    fun categoryEnum(): TaskCategory =
        TaskCategory.entries.find { it.name == category } ?: TaskCategory.EVENT

    fun workflowStageEnum(): WorkflowStage =
        WorkflowStage.entries.find { it.name == workflowStage } ?: WorkflowStage.COVERAGE

    fun statusEnum(): TaskStatus =
        TaskStatus.entries.find { it.name == status } ?: TaskStatus.PENDING
}

@Immutable
data class LeaveApplication(
    val id: String = "",
    val uid: String = "",
    val userName: String = "",
    val domain: String = ClubDomain.PHOTOGRAPHY.name,
    val fromDate: String = "",
    val toDate: String = "",
    val reason: String = "",
    val status: String = "Pending",
    val reviewedByName: String = "",
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Immutable
data class ClubPoll(
    val id: String = "",
    val question: String = "",
    val options: List<String> = emptyList(),
    val votes: Map<String, Int> = emptyMap(),
    val createdByUid: String = "",
    val createdByName: String = "",
    val createdAtMillis: Long = System.currentTimeMillis(),
    val expiresAtMillis: Long? = null,
    val isTerminated: Boolean = false,
    val isDone: Boolean = false
) {
    fun isClosed(nowMillis: Long = System.currentTimeMillis()): Boolean =
        isTerminated || (expiresAtMillis != null && nowMillis > expiresAtMillis)
}

@Immutable
data class ClubIdea(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val createdByUid: String = "",
    val createdByName: String = "",
    val createdAtMillis: Long = System.currentTimeMillis(),
    val expiresAtMillis: Long? = null,
    val isTerminated: Boolean = false,
    val isDone: Boolean = false
) {
    fun isClosed(nowMillis: Long = System.currentTimeMillis()): Boolean =
        isTerminated || (expiresAtMillis != null && nowMillis > expiresAtMillis)
}

@Immutable
data class IdeaComment(
    val id: String = "",
    val ideaId: String = "",
    val authorUid: String = "",
    val authorName: String = "",
    val text: String = "",
    val createdAtMillis: Long = System.currentTimeMillis(),
    val votes: Map<String, Int> = emptyMap()
) {
    fun score(): Int = votes.values.sum()
}
