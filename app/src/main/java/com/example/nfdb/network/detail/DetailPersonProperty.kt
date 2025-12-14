package com.example.nfdb.network.detail

import com.example.nfdb.network.Movie
import com.squareup.moshi.Json

/**
 * The data property for a person
 * @param id the id of the person
 * @param name the name of the person
 * @param birthday the date birthday of the person
 * @param deathday the date the person is dead
 * @param profilePath the path of the image for the person
 * @param knowFor the most popular department for the person
 */
data class DetailPersonProperty(
    val id: Int,
    val name: String?,
    val birthday: String?,
    val biography: String?,
    val deathday: String?,
    @Json(name = "profile_path") val profilePath: String?,
    @Json(name = "known_for_department") val knowFor: String,
)

/**
 * The data property for the participation movies
 * @param id the id of the person
 * @param cast the list of movie the person played in
 * @param crew the list of movie the person was hired
 */
data class DetailMovieCreditProperty(
    val id: Int,
    val cast: List<Movie>?,
    val crew: List<Movie>?
)
