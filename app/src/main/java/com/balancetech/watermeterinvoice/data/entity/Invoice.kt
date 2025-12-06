package com.balancetech.watermeterinvoice.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "invoices",
    foreignKeys = [
        ForeignKey(
            entity = Apartment::class,
            parentColumns = ["id"],
            childColumns = ["apartmentId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = MeterReading::class,
            parentColumns = ["id"],
            childColumns = ["meterReadingId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["apartmentId"]), Index(value = ["meterReadingId"])]
)
data class Invoice(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val apartmentId: Long,
    val meterReadingId: Long,
    val period: String, // e.g. "2024-01"
    val amount: Double,
    val paymentStatus: Boolean = false,
    val paymentDate: Long? = null,
    val creationDate: Long = System.currentTimeMillis()
)

