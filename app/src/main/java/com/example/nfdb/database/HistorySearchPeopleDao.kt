package com.example.nfdb.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

/**
 * DAO for history search people table
 */
@Dao
interface HistorySearchPeopleDao {

    /**
     * Insert into table a new entry
     */
    @Insert
    suspend fun insert(historySearchPeople: HistorySearchPeople)

    /**
     * Update an entry from table with new information
     */
    @Query("UPDATE history_search_people_table SET search_date = :currentTime WHERE id_person = :personId")
    suspend fun update(personId: Int, currentTime: Long)

    /**
     * Get all entry from table order by the search date
     */
    @Query("SELECT * FROM history_search_people_table ORDER BY search_date DESC")
    suspend fun getAll(): List<HistorySearchPeople>

    /**
     * Get entry from table with the id
     */
    @Query("SELECT * FROM history_search_people_table WHERE id_person = :personId")
    suspend fun getHistoryWithPersonId(personId: Int): HistorySearchPeople?

    /**
     * Delete all entry from the table
     */
    @Query("DELETE FROM history_search_people_table")
    suspend fun clear()
}
