package com.example.nfdb.database

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

/**
 * Represents the table homemade movie from the nfdb database
 */
@Parcelize
@Entity(tableName = "homemade_movie_table")
data class HomemadeMovie(
    /**
     * title of the homemade movie
     */
    @ColumnInfo(name = "title")
    val title: String,
    /**
     * author of the homemade movie
     */
    @ColumnInfo(name = "author")
    val author: String,
    /**
     * overview of the homemade movie
     */
    @ColumnInfo(name = "overview")
    val overview: String,
    /**
     * the path of the image given for the homemade movie
     */
    @ColumnInfo(name = "image_path")
    val imagePath: String,
    /**
     * the date when the object is modified
     */
    @ColumnInfo(name = "modified_date")
    val modifiedDate: Long,
    /**
     * The id of the homemade movie
     */
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
): Parcelable