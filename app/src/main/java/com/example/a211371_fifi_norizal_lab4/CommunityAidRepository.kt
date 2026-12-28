
package com.example.a211371_fifi_norizal_lab4

import com.google.firebase.firestore.FirebaseFirestore

class CommunityAidRepository {

    private val db = FirebaseFirestore.getInstance()

    // READ: Get community aid data from Firebase SDK
    fun getCommunityAid(
        onSuccess: (List<CommunityAid>) -> Unit,
        onError: (String) -> Unit
    ) {
        db.collection("community_aid")
            .get()
            .addOnSuccessListener { result ->

                val aidList = result.documents.map { document ->

                    CommunityAid(
                        name = document.getString("name") ?: "",
                        category = document.getString("category") ?: "",
                        location = document.getString("location") ?: "",
                        description = document.getString("description") ?: "",
                        latitude = document.getDouble("latitude"),
                        longitude = document.getDouble("longitude")
                    )
                }

                onSuccess(aidList)
            }
            .addOnFailureListener { exception ->

                onError(
                    exception.message
                        ?: "Failed to load community aid"
                )
            }
    }

    // READ: Get community aid data using REST API + Retrofit
    suspend fun getCommunityAidFromApi(): List<CommunityAid> {

        val response = FirestoreApiService.api.getCommunityAid()

        return response.documents.orEmpty().map { document ->

            val fields = document.fields

            CommunityAid(
                name = fields?.name?.stringValue ?: "",
                category = fields?.category?.stringValue ?: "",
                location = fields?.location?.stringValue ?: "",
                description = fields?.description?.stringValue ?: "",
                latitude = fields?.latitude?.doubleValue,
                longitude = fields?.longitude?.doubleValue
            )
        }
    }

    // WRITE: Add new community aid data to Firestore
    fun addCommunityAid(
        name: String,
        category: String,
        location: String,
        description: String,
        latitude: Double,
        longitude: Double,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        val aidData = hashMapOf(
            "name" to name,
            "category" to category,
            "location" to location,
            "description" to description,
            "latitude" to latitude,
            "longitude" to longitude
        )

        db.collection("community_aid")
            .add(aidData)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->

                onError(
                    exception.message
                        ?: "Failed to add community aid"
                )
            }
    }
}
