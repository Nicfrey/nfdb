package com.example.nfdb.network

import android.os.Parcelable
import com.example.nfdb.network.detail.Cast
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

/**
 * The data property for a discovery movie (see all page and discover page)
 * @param page the current page
 * @param results the list of the movie for the section
 * @param totalPages the total page of movie for the section
 * @param totalResults the total result of movie for the section
 */
@Parcelize
data class DiscoverMovieProperty(
    val page: Int,
    val results: List<Movie>,
    @Json(name = "total_pages") val totalPages: Int,
    @Json(name = "total_results") val totalResults: Int
): Parcelable

/**
 * The data property for a discovery actor (discovery page)
 * @param page the current page
 * @param results the list of the actors
 * @param totalPages the total page of actors
 * @param totalResults the total result of actors
 */
@Parcelize
data class DiscoverActorProperty(
    val page: Int,
    val results: List<Cast>,
    @Json(name = "total_pages") val totalPages: Int,
    @Json(name = "total_results") val totalResults: Int
): Parcelable

/**
 * The data property for a movie in a recycler view
 * @param id the id of the movie
 * @param title the title of the movie
 * @param posterPath the path of the poster image
 * @param rating the rate of the user
 */
@Parcelize
@JsonClass(generateAdapter = true)
data class Movie(
    val id: Int,
    @Json(name="title") val title: String,
    @Json(name="poster_path") val posterPath: String?,
    val rating: Double?,
): Parcelable

/**
 * Movie type of a movie for the see all fragment
 */
enum class MovieType{
    DISCOVER, POPULAR, TOP_RATED, RECOMMENDATION, FAVORITE_ACCOUNT, RATED_ACCOUNT, WATCHLIST
}
