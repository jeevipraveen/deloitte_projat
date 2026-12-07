package com.example.deloitteprojat.responce

data class  BusinessUnitResponce(
    val items: List<BusinessUnitR>
)

data class BusinessUnitR(
    val DefaultBUFlag: Long,
    val BUId: String,
    val BUName: String
)