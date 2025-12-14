package com.example.nfdb.network.detail

import com.squareup.moshi.Json

/**
 * The data property for the movie detail
 * @param id the id of the movie
 * @param posterPath the path of the poster image
 * @param description the description of the movie
 * @param voteAverage the average vote of the movie
 * @param rating the rating given by the user
 */
data class DetailMovieProperty(
    val id: Int,
    @Json(name = "title") val title: String,
    @Json(name = "poster_path") val posterPath: String?,
    @Json(name = "overview") val description: String,
    @Json(name = "vote_average") val voteAverage: Double,
    val rating: Double?
)

/**
 * The data property for a response post message
 * @param statusCode the status code of the response
 * @param statusMessage the status message of the response
 */
data class ResponseProperty(
    @Json(name = "status_code") val statusCode: Int,
    @Json(name = "status_message") val statusMessage: String
)
