package com.balancetech.watermeterinvoice.data.dao

import androidx.room.*
import com.balancetech.watermeterinvoice.data.entity.Apartment
import kotlinx.coroutines.flow.Flow

@Dao
interface ApartmentDao {
    @Query("SELECT * FROM apartments ORDER BY floorNumber, apartmentNumber")
    fun getAllApartments(): Flow<List<Apartment>>

    @Query("SELECT * FROM apartments WHERE id = :id")
    suspend fun getApartmentById(id: Long): Apartment?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApartment(apartment: Apartment): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApartments(apartments: List<Apartment>)

    @Update
    suspend fun updateApartment(apartment: Apartment)

    @Delete
    suspend fun deleteApartment(apartment: Apartment)

    @Query("DELETE FROM apartments")
    suspend fun deleteAllApartments()
}

