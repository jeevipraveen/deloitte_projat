package com.example.deloitteprojat.response

data class ChannelTypeResponse(
    val items: List<ChannelTypeItem>
)

data class ChannelTypeItem(
    val LookupType: String?,
    val LookupCode: String?,
    val Meaning: String?,
    val Description: String?,
    val EnabledFlag: String?,
    val StartDateActive: String?,
    val EndDateActive: String?,
    val DisplaySequence: Any?,
    val CreatedBy: String?,
    val CreationDate: String?,
    val LastUpdateDate: String?,
    val LastUpdateLogin: String?,
    val LastUpdatedBy: String?,
    val Tag: String?
)