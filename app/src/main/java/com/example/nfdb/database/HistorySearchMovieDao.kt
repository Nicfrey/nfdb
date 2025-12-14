package com.example.nfdb.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

/**
 * DAO for history search movie table
 */
@Dao
interface HistorySearchMovieDao {

    /**
     * Insert into table a new entry
     */
    @Insert
    suspend fun insert(historySearchMovie: HistorySearchMovie)

    /**
     * Update an entry from table with new information
     */
    @Query("UPDATE history_search_movie_table SET search_date = :currentTime WHERE id_movie = :movieId")
    suspend fun update(movieId: Int, currentTime: Long)

    /**
     * Get all entry from table order by the search date
     */
    @Query("SELECT * FROM history_search_movie_table ORDER BY search_date DESC")
    suspend fun getAll(): List<HistorySearchMovie>

    /**
     * Get entry from table with the id
     */
    @Query("SELECT * FROM history_search_movie_table WHERE id_movie = :movieId")
    suspend fun getHistoryWithMovieId(movieId: Int): HistorySearchMovie?

    /**
     * Delete all entry from the table
     */
    @Query("DELETE FROM history_search_movie_table")
    suspend fun clear()
}
