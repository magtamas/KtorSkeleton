package com.magware.weday.model.document

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.bson.types.ObjectId

@Serializable
data class UserDocument(
    @SerialName("_id") override val id: String = ObjectId().toHexString(),
    val username: String,
    val email: String,
    val password: String
) : BaseDocument {
    companion object {
        const val USER_COLLECTION = "users"
    }
}