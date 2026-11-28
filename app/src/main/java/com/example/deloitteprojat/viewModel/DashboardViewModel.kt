package com.example.deloitteprojat.viewModel

import androidx.lifecycle.ViewModel
import com.example.deloitteprojat.repository.DashboardRepository

class DashboardViewModel : ViewModel() {

    private val repository = DashboardRepository()

    fun getDashboard() =
        repository.getDashboard()
}