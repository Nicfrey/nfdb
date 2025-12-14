package com.example.nfdb.network

import com.squareup.moshi.Json

/**
 * The data property for a person
 * @param id the id of the person
 * @param name the name of the person
 * @param profilePath the path of the person's image
 */
data class PersonProperty(
    val id: Int,
    val name: String,
    @Json(name = "profile_path") val profilePath: String?
)

/**
 * The data property for the search person
 * @param page the current page
 * @param results the list of persons for the current page
 * @param totalPages the total page of list of person
 * @param totalResults the total person in the list
 */
data class PersonSearchProperty(
    val page: Int,
    val results: List<PersonProperty>,
    @Json(name = "total_pages") val totalPages: Int,
    @Json(name = "total_results") val totalResults: Int
)
