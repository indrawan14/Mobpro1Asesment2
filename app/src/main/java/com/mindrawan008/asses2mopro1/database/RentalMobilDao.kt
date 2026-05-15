package com.mindrawan008.asses2mopro1.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.mindrawan008.asses2mopro1.model.RentalMobil
import kotlinx.coroutines.flow.Flow

@Dao
interface RentalMobilDao {

    @Query("SELECT * FROM RentalMobil")
    fun getRental(): Flow<List<RentalMobil>>

    @Query("SELECT * FROM RentalMobil WHERE id = :id")
    suspend fun getRentalById(id: Long): RentalMobil?

    @Insert
    suspend fun insert(rentalMobil: RentalMobil)

    @Update
    suspend fun update(rentalMobil: RentalMobil)

    @Delete
    suspend fun delete(rentalMobil: RentalMobil)
}