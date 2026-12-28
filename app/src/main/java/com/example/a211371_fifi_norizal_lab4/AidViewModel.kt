
package com.example.a211371_fifi_norizal_lab4

import android.app.Application
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class AidViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dao = AidDatabase
        .getDatabase(application)
        .aidApplicationDao()

    // Current application form
    private val _application =
        mutableStateOf(AidApplication())

    val application: State<AidApplication> =
        _application

    // Saved applications from Room
    val savedApplications: Flow<List<AidApplication>> =
        dao.getAllApplications()

    // Update applicant name
    fun updateApplicantName(name: String) {
        _application.value =
            _application.value.copy(
                applicantName = name
            )
    }

    // Update selected programme
    fun updateSelectedProgramme(programme: String) {
        _application.value =
            _application.value.copy(
                selectedProgramme = programme
            )
    }

    // Update reason
    fun updateReason(reason: String) {
        _application.value =
            _application.value.copy(
                reasonForApplying = reason
            )
    }

    // Start new application
    fun startNewApplication(programme: String = "") {
        _application.value = AidApplication(
            selectedProgramme = programme
        )

        Log.d("BantuKu", "New application started")
    }

    // Save application into Room
    fun saveApplication(
        onSaved: (Boolean) -> Unit
    ) {

        val current = _application.value

        if (
            current.applicantName.isBlank() ||
            current.selectedProgramme.isBlank() ||
            current.reasonForApplying.isBlank()
        ) {
            Log.d(
                "BantuKu",
                "Application validation failed"
            )

            onSaved(false)
            return
        }

        val newApplication = current.copy(
            id = 0,
            applicantName = current.applicantName.trim(),
            reasonForApplying =
                current.reasonForApplying.trim()
        )

        viewModelScope.launch {

            try {

                dao.insertApplication(newApplication)

                Log.d(
                    "BantuKu",
                    "Application saved to Room"
                )

                onSaved(true)

            } catch (e: Exception) {

                Log.e(
                    "BantuKu",
                    "Failed to save application",
                    e
                )

                onSaved(false)
            }
        }
    }

    // Delete application from Room
    fun deleteApplication(
        application: AidApplication
    ) {

        viewModelScope.launch {

            try {

                dao.deleteApplication(application)

                Log.d(
                    "BantuKu",
                    "Application deleted from Room"
                )

            } catch (e: Exception) {

                Log.e(
                    "BantuKu",
                    "Failed to delete application",
                    e
                )
            }
        }
    }
}
