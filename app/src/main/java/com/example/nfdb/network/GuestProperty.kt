package com.example.nfdb.network

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * The data property for the response of creating a guest session
 * @param success the result of the request
 * @param guestSessionId the session id created for the guest
 * @param expirationDate the expiration date of the guest session (24h)
 */
@JsonClass(generateAdapter = true)
data class GuestProperty(
    val success: Boolean,
    @Json(name = "guest_session_id") val guestSessionId: String,
    @Json(name = "expires_at") val expirationDate: String
)