package com.hitianinside.app.data.remote

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.hitianinside.app.domain.model.ClubDomain
import com.hitianinside.app.domain.model.ClubUser
import com.hitianinside.app.domain.model.HierarchyLevel
import com.hitianinside.app.domain.model.LeadPosition
import com.hitianinside.app.domain.repository.AuthGateway
import kotlinx.coroutines.tasks.await

class FirebaseAuthRepository(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthGateway {
    private val usersCollection = firestore.collection("users")

    override fun currentUid(): String? = auth.currentUser?.uid

    override fun currentDisplayName(): String = auth.currentUser?.displayName.orEmpty()
    override fun currentEmail(): String = auth.currentUser?.email.orEmpty()
    override fun currentPhotoUrl(): String = auth.currentUser?.photoUrl?.toString().orEmpty()

    override fun hasPasswordProvider(): Boolean {
        val user = auth.currentUser ?: return false
        return user.providerData.any { it.providerId == com.google.firebase.auth.EmailAuthProvider.PROVIDER_ID }
    }

    override suspend fun setOrUpdatePassword(newPassword: String): Result<Unit> = runCatching {
        val user = auth.currentUser ?: error("Not signed in")
        if (hasPasswordProvider()) {
            user.updatePassword(newPassword).await()
        } else {
            val email = user.email ?: error("No email associated with this account")
            val credential = com.google.firebase.auth.EmailAuthProvider.getCredential(email, newPassword)
            user.linkWithCredential(credential).await()
        }
        Unit
    }

    override suspend fun signIn(email: String, password: String): Result<ClubUser> = runCatching {
        val result = auth.signInWithEmailAndPassword(email.trim(), password).await()
        val uid = result.user?.uid ?: error("Authentication succeeded but UID is missing")
        fetchUserProfile(uid)
    }

    override suspend fun registerInternalMember(
        name: String,
        email: String,
        password: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel,
        position: LeadPosition?
    ): Result<ClubUser> = runCatching {
        val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()
        val uid = result.user?.uid ?: error("Registration succeeded but UID is missing")
        val user = ClubUser(
            uid = uid,
            name = name.trim(),
            email = email.trim(),
            domain = domain.name,
            hierarchyLevel = hierarchyLevel.name,
            position = if (hierarchyLevel == HierarchyLevel.TEAM_DOMAIN_LEAD) position?.name.orEmpty() else ""
        )
        usersCollection.document(uid).set(user).await()
        user
    }

    override suspend fun signInWithGoogleIdToken(idToken: String): Result<ClubUser?> = runCatching {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val result = auth.signInWithCredential(credential).await()
        val uid = result.user?.uid ?: error("Google sign-in succeeded but UID is missing")
        val snapshot = usersCollection.document(uid).get().await()
        snapshot.toObject(ClubUser::class.java)
    }

    override suspend fun completeGoogleProfile(
        name: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel,
        position: LeadPosition?
    ): Result<ClubUser> = runCatching {
        val firebaseUser = auth.currentUser ?: error("Not signed in with Google")
        val user = ClubUser(
            uid = firebaseUser.uid,
            name = name.trim(),
            email = firebaseUser.email.orEmpty(),
            domain = domain.name,
            hierarchyLevel = hierarchyLevel.name,
            position = if (hierarchyLevel == HierarchyLevel.TEAM_DOMAIN_LEAD) position?.name.orEmpty() else "",
            photoUrl = firebaseUser.photoUrl?.toString().orEmpty()
        )
        usersCollection.document(firebaseUser.uid).set(user).await()
        user
    }

    override suspend fun fetchUserProfile(uid: String): ClubUser {
        val snapshot = usersCollection.document(uid).get().await()
        return snapshot.toObject(ClubUser::class.java)
            ?: error("User profile not found in Firestore")
    }

    override fun signOut() {
        auth.signOut()
    }
}
