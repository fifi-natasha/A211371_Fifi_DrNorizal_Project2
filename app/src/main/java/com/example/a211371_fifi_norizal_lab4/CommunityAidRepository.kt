package com.example.a211371_fifi_norizal_lab4

import com.google.firebase.firestore.FirebaseFirestore

class CommunityAidRepository {

    private val db = FirebaseFirestore.getInstance()

    // READ: Get community aid data from Firestore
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
                        description = document.getString("description") ?: ""
                    )
                }

                onSuccess(aidList)
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message ?: "Failed to load community aid"
                )
            }
    }

    // WRITE: Add new community aid data to Firestore
    fun addCommunityAid(
        name: String,
        category: String,
        location: String,
        description: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val aidData = hashMapOf(
            "name" to name,
            "category" to category,
            "location" to location,
            "description" to description
        )

        db.collection("community_aid")
            .add(aidData)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(
                    exception.message ?: "Failed to add community aid"
                )
            }
    }
}