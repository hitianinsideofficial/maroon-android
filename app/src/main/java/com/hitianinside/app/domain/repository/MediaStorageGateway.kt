package com.hitianinside.app.domain.repository

interface MediaStorageGateway {
    suspend fun uploadImage(imageBytes: ByteArray, fileName: String): Result<String>
}
