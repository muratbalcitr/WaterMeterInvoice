package com.balancetech.watermeterinvoice.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "meter_readings",
    foreignKeys = [
        ForeignKey(
            entity = Apartment::class,
            parentColumns = ["id"],
            childColumns = ["apartmentId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["apartmentId"])]
)
data class MeterReading(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val apartmentId: Long,
    val previousReading: Double,
    val newReading: Double,
    val unitPrice: Double,
    val consumedAmount: Double,
    val totalAmount: Double,
    val readingDate: Long = System.currentTimeMillis(),
    val period: String, // e.g. "2024-01"
    val notes: String? = null
)

