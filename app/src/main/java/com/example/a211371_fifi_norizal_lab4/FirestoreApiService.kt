
package com.example.a211371_fifi_norizal_lab4

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface FirestoreApiService {

    @GET("v1/projects/fir-bantuku/databases/(default)/documents/community_aid")
    suspend fun getCommunityAid(): FirestoreResponse

    companion object {
        private const val BASE_URL =
            "https://firestore.googleapis.com/"

        val api: FirestoreApiService by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(FirestoreApiService::class.java)
        }
    }
}

data class FirestoreResponse(
    val documents: List<FirestoreDocument>?
)

data class FirestoreDocument(
    val fields: FirestoreFields?
)

data class FirestoreFields(
    val name: FirestoreValue?,
    val category: FirestoreValue?,
    val location: FirestoreValue?,
    val description: FirestoreValue?,
    val latitude: FirestoreValue?,
    val longitude: FirestoreValue?
)

data class FirestoreValue(
    val stringValue: String?,
    val doubleValue: Double?
)
