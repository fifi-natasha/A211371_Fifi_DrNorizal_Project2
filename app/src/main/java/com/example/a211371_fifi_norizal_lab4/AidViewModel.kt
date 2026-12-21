
package com.example.a211371_fifi_norizal_lab4

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class AidViewModel : ViewModel() {

    // Current application form
    private val _application = mutableStateOf(AidApplication())

    val application: State<AidApplication> = _application

    // List of saved applications
    private val _savedApplications =
        mutableStateOf<List<AidApplication>>(emptyList())

    val savedApplications: State<List<AidApplication>> =
        _savedApplications

    // Update applicant's name
    fun updateApplicantName(name: String) {
        _application.value = _application.value.copy(
            applicantName = name
        )
    }

    // Update selected aid programme
    fun updateSelectedProgramme(programme: String) {
        _application.value = _application.value.copy(
            selectedProgramme = programme
        )
    }

    // Update reason for applying
    fun updateReason(reason: String) {
        _application.value = _application.value.copy(
            reasonForApplying = reason
        )
    }

    // Start a new application
    fun startNewApplication(programme: String = "") {
        _application.value = AidApplication(
            selectedProgramme = programme
        )

        Log.d("BantuKu", "New application started")
    }

    // Save current application
    fun saveApplication(): Boolean {

        val current = _application.value

        // Check all required fields
        if (
            current.applicantName.isBlank() ||
            current.selectedProgramme.isBlank() ||
            current.reasonForApplying.isBlank()
        ) {
            Log.d("BantuKu", "Application validation failed")
            return false
        }

        // Add the application to the saved list
        _savedApplications.value =
            _savedApplications.value + current.copy(
                applicantName = current.applicantName.trim(),
                reasonForApplying = current.reasonForApplying.trim()
            )

        Log.d(
            "BantuKu",
            "Application saved. Total: ${_savedApplications.value.size}"
        )

        return true
    }

    // Delete a saved application
    fun deleteApplication(index: Int) {
        if (index in _savedApplications.value.indices) {

            _savedApplications.value =
                _savedApplications.value.filterIndexed { i, _ ->
                    i != index
                }

            Log.d("BantuKu", "Application deleted")
        }
    }
}
