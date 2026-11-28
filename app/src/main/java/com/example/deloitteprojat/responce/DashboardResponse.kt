package com.example.deloitteprojat.responce


data class DashboardResponse(
    val success: Boolean,
    val userName: String,
    val designation: String,

    val portfolioValue: String,
    val portfolioGrowth: String,

    val meetings: Int,
    val openTasks: Int,
    val alerts: Int,
    val approvals: Int,

    val highPriorityClients: List<ClientItem>
)

data class ClientItem(
    val clientName: String,
    val portfolio: String,
    val status: String
)
