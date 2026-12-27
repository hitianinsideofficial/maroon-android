package com.hitianinside.app.di

import android.content.Context
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.PersistentCacheSettings
import com.google.firebase.firestore.firestoreSettings
import com.hitianinside.app.data.local.ClubLocalCache
import com.hitianinside.app.data.remote.FirebaseAuthRepository
import com.hitianinside.app.data.remote.FirestoreClubRepository
import com.hitianinside.app.data.remote.ImageKitStorageRepository
import com.hitianinside.app.domain.repository.AuthGateway
import com.hitianinside.app.domain.repository.ClubGateway
import com.hitianinside.app.domain.repository.MediaStorageGateway
import com.hitianinside.app.domain.usecase.AssignMemberToTaskUseCase
import com.hitianinside.app.domain.usecase.CreateMeetingUseCase
import com.hitianinside.app.domain.usecase.CreateTaskUseCase
import com.hitianinside.app.domain.usecase.MarkMeetingDoneUseCase
import com.hitianinside.app.domain.usecase.SubmitMyWorkUseCase
import com.hitianinside.app.domain.usecase.UnassignMemberFromTaskUseCase
import com.hitianinside.app.ui.ClubViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Platform & Firebase singletons
    single { FirebaseAuth.getInstance() }
    single {
        FirebaseFirestore.getInstance().apply {
            firestoreSettings = firestoreSettings {
                setLocalCacheSettings(
                    PersistentCacheSettings.newBuilder()
                        .setSizeBytes(50L * 1024L * 1024L)
                        .build()
                )
            }
        }
    }
    single { androidContext().getSharedPreferences("maroon_prefs", Context.MODE_PRIVATE) }

    // Local SSOT Cache
    single { ClubLocalCache() }

    // Gateways / Repositories (Dependency Inversion)
    single<AuthGateway> { FirebaseAuthRepository(auth = get(), firestore = get()) }
    single<ClubGateway> { FirestoreClubRepository(firestore = get(), localCache = get()) }
    single<MediaStorageGateway> { ImageKitStorageRepository() }

    // Domain Use Cases
    factory { CreateTaskUseCase(clubGateway = get()) }
    factory { AssignMemberToTaskUseCase(clubGateway = get()) }
    factory { UnassignMemberFromTaskUseCase(clubGateway = get()) }
    factory { SubmitMyWorkUseCase(clubGateway = get()) }
    factory { CreateMeetingUseCase(clubGateway = get()) }
    factory { MarkMeetingDoneUseCase(clubGateway = get()) }

    // ViewModel
    viewModel {
        ClubViewModel(
            authGateway = get(),
            clubGateway = get(),
            mediaStorage = get(),
            createTaskUseCase = get(),
            assignMemberToTaskUseCase = get(),
            unassignMemberFromTaskUseCase = get(),
            submitMyWorkUseCase = get(),
            createMeetingUseCase = get(),
            markMeetingDoneUseCase = get(),
            prefs = get()
        )
    }
}
