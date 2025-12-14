package com.example.nfdb.network

import com.squareup.moshi.Json

/**
 * The data property for the token when creating a new session
 * @param success the result of the request
 * @param expiresDate the expires date of the token
 * @param requestToken the token given for a new account
 */
data class TokenProperty (
    val success: Boolean,
    @Json(name = "expires_at") val expiresDate: String,
    @Json(name = "request_token") val requestToken: String
)

/**
 * The data property for the creating of a session for the application
 * @param success the result of the request
 * @param sessionId the session id of the application for the user
 */
data class SessionProperty(
    val success: Boolean,
    @Json(name = "session_id") val sessionId: String
)

/**
 * The data property of the logout button for account user
 * @param success the result of the request
 */
data class LogoutProperty(
    val success: Boolean
)


