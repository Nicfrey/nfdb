package com.example.nfdb.network.detail

import android.os.Parcelable
import com.squareup.moshi.Json
import kotlinx.parcelize.Parcelize

/**
 * The data property for the credits of a movie
 * @param id the id of the movie
 * @param cast the cast of the movie
 * @param crew the crew of the movie
 */
@Parcelize
data class DetailCastProperty(val id: Int, val cast: List<Cast>, val crew: List<Crew>) : Parcelable

/**
 * The data property of a person who is an actor
 * @param id the id of the person
 * @param name the name of the person
 * @param profilePath the path of the picture for the actor
 * @param character the character that the actor plays
 * @param department the department most popular for the actor
 */
@Parcelize
data class Cast(
    val id: Int,
    val name: String,
    @Json(name = "profile_path") val profilePath: String?,
    val character: String?,
    @Json(name = "known_for_department") val department: String
    ): Parcelable

/**
 * The data property of a person who is a crew member
 * @param id the id of the crew member
 * @param name the name of the crew member
 * @param profilePath the path of the picture for the crew member
 * @param department the department most popular for the crew member
 * @param job the job of the crew member during the production
 */
@Parcelize
data class Crew (
    val id: Int,
    val name: String,
    @Json(name = "profile_path") val profilePath: String?,
    val department: String,
    val job: String
    ): Parcelable