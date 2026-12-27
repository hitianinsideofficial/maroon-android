package com.hitianinside.app.domain.repository

import com.hitianinside.app.domain.model.ClubDomain
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.HierarchyLevel
import com.hitianinside.app.domain.model.LeadPosition

interface AuthGateway {
    fun currentUid(): String?
    fun currentDisplayName(): String
    fun currentEmail(): String
    fun currentPhotoUrl(): String
    fun hasPasswordProvider(): Boolean
    suspend fun setOrUpdatePassword(newPassword: String): Result<Unit>
    suspend fun signIn(email: String, password: String): Result<ClubUser>
    suspend fun registerInternalMember(
        name: String,
        email: String,
        password: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel,
        position: LeadPosition? = null
    ): Result<ClubUser>
    suspend fun signInWithGoogleIdToken(idToken: String): Result<ClubUser?>
    suspend fun completeGoogleProfile(
        name: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel,
        position: LeadPosition? = null
    ): Result<ClubUser>
    suspend fun fetchUserProfile(uid: String): ClubUser
    fun signOut()
}
