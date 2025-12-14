package com.example.nfdb.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Represents the table search people table from the nfdb database
 */
@Entity(
    tableName = "history_search_people_table",
    indices = [Index(value = ["id_person"], unique = true)]
)
data class HistorySearchPeople(
    /**
     * id of the person
     */
    @ColumnInfo(name = "id_person")
    val idPerson: Int,
    /**
     * the image path in internet for the image
     */
    @ColumnInfo(name = "image_path")
    val imagePath: String?,
    /**
     * the name of the person
     */
    @ColumnInfo(name = "name")
    val name: String,
    /**
     * id of the history for people
     */
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    /**
     * the date of the last research for the person
     */
    @ColumnInfo(name = "search_date")
    val searchDate: Long = System.currentTimeMillis()
)