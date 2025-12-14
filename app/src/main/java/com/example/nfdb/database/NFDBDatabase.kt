package com.example.nfdb.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Abstract class that handle the database of the project
 */
@Database(
    entities = [HistorySearchMovie::class, HistorySearchPeople::class, HomemadeMovie::class],
    version = 1
)
abstract class NFDBDatabase : RoomDatabase() {

    /**
     * Dao for history search movie
     */
    abstract val historySearchMovieDao: HistorySearchMovieDao

    /**
     * Dao for history search people
     */
    abstract val historySearchPeopleDao: HistorySearchPeopleDao

    /**
     * Dao for homemade movie
     */
    abstract val homemadeMovieDao: HomemadeMovieDao

    companion object {
        /**
         * The instance of the database
         */
        @Volatile
        private var INSTANCE: NFDBDatabase? = null

        /**
         * Get the instance of the database
         */
        fun getInstance(context: Context): NFDBDatabase {
            synchronized(this) {
                var instance = INSTANCE
                if(instance == null){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        NFDBDatabase::class.java,
                        "nfdb_database"
                    ).fallbackToDestructiveMigration().build()
                }
                return instance
            }
        }
    }
}


