package com.example.deloitteprojat.responce

//data class  BusinessUnitResponce(
//    val items: List<BusinessUnitR>
//)
//
//data class BusinessUnitR(
//    val DefaultBUFlag: Long,
//    val BUId: String,
//    val BUName: String
//)
data class BusinessUnitResponce(
    val items: List<BusinessUnit>?
)

data class BusinessUnit(
    val BUId: Long,
    val BUName: String,
    val DefaultBUFlag: Boolean
)