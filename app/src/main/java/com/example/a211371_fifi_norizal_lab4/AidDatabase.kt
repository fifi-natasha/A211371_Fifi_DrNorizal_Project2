
package com.example.a211371_fifi_norizal_lab4

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [AidApplication::class],
    version = 1,
    exportSchema = false
)
abstract class AidDatabase : RoomDatabase() {

    abstract fun aidApplicationDao(): AidApplicationDao

    companion object {

        @Volatile
        private var INSTANCE: AidDatabase? = null

        fun getDatabase(context: Context): AidDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AidDatabase::class.java,
                    "bantuku_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}
