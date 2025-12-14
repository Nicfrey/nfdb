package com.example.nfdb.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Represents the table search movie table from the nfdb database
 */
@Entity(
    tableName = "history_search_movie_table",
    indices = [Index(value = ["id_movie"], unique = true)]
)
data class HistorySearchMovie(
    /**
     * id of the movie
     */
    @ColumnInfo(name = "id_movie")
    val idMovie: Int,
    /**
     * the image path in internet for the image
     */
    @ColumnInfo(name = "image_path")
    val imagePath: String?,
    /**
     * The name of the movie
     */
    @ColumnInfo(name = "name")
    val name: String,
    /**
     * if of the history for movie
     */
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    /**
     * the date of the last research for the movie
     */
    @ColumnInfo(name = "search_date")
    val searchDate: Long = System.currentTimeMillis()

)