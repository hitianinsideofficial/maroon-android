package com.hitianinside.app.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.hitianinside.app.data.model.ClubDomain
import com.hitianinside.app.data.model.ClubUser
import com.hitianinside.app.data.model.HierarchyLevel
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val usersCollection = firestore.collection("users")

    val currentFirebaseUser get() = auth.currentUser

    suspend fun signIn(email: String, password: String): Result<ClubUser> = runCatching {
        val result = auth.signInWithEmailAndPassword(email.trim(), password).await()
        val uid = result.user?.uid ?: error("Authentication succeeded but UID is missing")
        fetchUserProfile(uid)
    }

    suspend fun registerInternalMember(
        name: String,
        email: String,
        password: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel
    ): Result<ClubUser> = runCatching {
        val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()
        val uid = result.user?.uid ?: error("Registration succeeded but UID is missing")
        val user = ClubUser(
            uid = uid,
            name = name.trim(),
            email = email.trim(),
            domain = domain.name,
            hierarchyLevel = hierarchyLevel.name
        )
        usersCollection.document(uid).set(user).await()
        user
    }

    suspend fun signInWithGoogleIdToken(idToken: String): Result<ClubUser?> = runCatching {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val result = auth.signInWithCredential(credential).await()
        val uid = result.user?.uid ?: error("Google sign-in succeeded but UID is missing")
        val snapshot = usersCollection.document(uid).get().await()
        snapshot.toObject(ClubUser::class.java)
    }

    suspend fun completeGoogleProfile(
        name: String,
        domain: ClubDomain,
        hierarchyLevel: HierarchyLevel
    ): Result<ClubUser> = runCatching {
        val firebaseUser = auth.currentUser ?: error("Not signed in with Google")
        val user = ClubUser(
            uid = firebaseUser.uid,
            name = name.trim(),
            email = firebaseUser.email.orEmpty(),
            domain = domain.name,
            hierarchyLevel = hierarchyLevel.name
        )
        usersCollection.document(firebaseUser.uid).set(user).await()
        user
    }

    suspend fun fetchUserProfile(uid: String): ClubUser {
        val snapshot = usersCollection.document(uid).get().await()
        return snapshot.toObject(ClubUser::class.java)
            ?: error("User profile not found in Firestore")
    }

    fun signOut() {
        auth.signOut()
    }
}
