package com.example.nfdb.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

/**
 * DAO for homemade movie table
 */
@Dao
interface HomemadeMovieDao {

    /**
     * Insert into table a new entry
     */
    @Insert
    suspend fun insert(homemadeMovie: HomemadeMovie)

    /**
     * Update an entry from table with new information
     */
    @Query("UPDATE homemade_movie_table SET title = :title, overview = :overview, author = :author, image_path = :imagePath, modified_date = :currentDate WHERE id = :id")
    suspend fun update(
        title: String,
        imagePath: String,
        overview: String,
        author: String,
        id: Long,
        currentDate: Long
    )

    /**
     * Get all entry from table order by the modified date
     */
    @Query("SELECT * FROM homemade_movie_table ORDER BY modified_date DESC")
    suspend fun getAll(): List<HomemadeMovie>

    /**
     * Get entry from table with the id
     */
    @Query("SELECT * FROM homemade_movie_table WHERE id = :id")
    suspend fun getHomemadeMovieWithId(id: Long): HomemadeMovie?

    /**
     * Delete an entry from the table with the id given
     */
    @Query("DELETE FROM homemade_movie_table WHERE id = :id")
    suspend fun deleteHomemadeMovieWithId(id: Long)
}
