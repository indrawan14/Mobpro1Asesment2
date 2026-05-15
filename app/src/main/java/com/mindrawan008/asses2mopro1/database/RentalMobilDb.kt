package com.mindrawan008.asses2mopro1.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mindrawan008.asses2mopro1.model.RentalMobil

@Database(
    entities = [RentalMobil::class],
    version = 1,
    exportSchema = false
)
abstract class RentalMobilDb : RoomDatabase() {

    abstract val dao: RentalMobilDao

    companion object {

        @Volatile
        private var INSTANCE: RentalMobilDb? = null

        fun getInstance(context: Context): RentalMobilDb {

            synchronized(this) {

                var instance = INSTANCE

                if (instance == null) {

                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        RentalMobilDb::class.java,
                        "rental.db"
                    ).build()

                    INSTANCE = instance
                }

                return instance
            }
        }
    }
}