package com.balancetech.watermeterinvoice.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "apartments")
data class Apartment(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val apartmentNumber: String,
    val floorNumber: Int,
    val blockNumber: String? = null,
    val ownerName: String? = null,
    val phone: String? = null
)

