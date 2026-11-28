package com.example.deloitteprojat.model

data class ServiceRequestModel(
    val title: String,
    val srNo: String,
    val clientName: String,
    val sla: String,
    val priority: String
)