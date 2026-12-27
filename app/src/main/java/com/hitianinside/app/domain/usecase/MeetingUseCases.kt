package com.hitianinside.app.domain.usecase

import com.hitianinside.app.domain.model.ClubEvent
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.MeetingType
import com.hitianinside.app.domain.repository.ClubGateway

class CreateMeetingUseCase(private val clubGateway: ClubGateway) {
    suspend operator fun invoke(
        creator: ClubUser,
        title: String,
        description: String,
        meetingType: MeetingType,
        locationOrLink: String,
        eventDate: String,
        eventTime: String,
        domain: String,
        assignedSeniorUids: List<String>
    ): Result<String> = clubGateway.createEvent(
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

class MarkMeetingDoneUseCase(private val clubGateway: ClubGateway) {
    suspend operator fun invoke(eventId: String): Result<Unit> =
        clubGateway.markEventDone(eventId)
}
