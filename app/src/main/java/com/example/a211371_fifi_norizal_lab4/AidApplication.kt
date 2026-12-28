
package com.example.a211371_fifi_norizal_lab4

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "aid_applications")
data class AidApplication(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val applicantName: String = "",
    val selectedProgramme: String = "",
    val reasonForApplying: String = ""
)
