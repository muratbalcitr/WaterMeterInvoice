package com.balancetech.watermeterinvoice.data.dao

import androidx.room.*
import com.balancetech.watermeterinvoice.data.entity.MeterReading
import kotlinx.coroutines.flow.Flow

@Dao
interface MeterReadingDao {
    @Query("SELECT * FROM meter_readings ORDER BY readingDate DESC")
    fun getAllMeterReadings(): Flow<List<MeterReading>>

    @Query("SELECT * FROM meter_readings WHERE apartmentId = :apartmentId ORDER BY readingDate DESC")
    fun getMeterReadingsByApartmentId(apartmentId: Long): Flow<List<MeterReading>>

    @Query("SELECT * FROM meter_readings WHERE period = :period")
    fun getMeterReadingsByPeriod(period: String): Flow<List<MeterReading>>

    @Query("SELECT * FROM meter_readings WHERE id = :id")
    suspend fun getMeterReadingById(id: Long): MeterReading?

    @Query("SELECT * FROM meter_readings WHERE apartmentId = :apartmentId ORDER BY readingDate DESC LIMIT 1")
    suspend fun getLastMeterReading(apartmentId: Long): MeterReading?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeterReading(meterReading: MeterReading): Long

    @Update
    suspend fun updateMeterReading(meterReading: MeterReading)

    @Delete
    suspend fun deleteMeterReading(meterReading: MeterReading)
}

