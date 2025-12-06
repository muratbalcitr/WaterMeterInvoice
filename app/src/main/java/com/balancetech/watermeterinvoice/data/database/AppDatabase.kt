package com.balancetech.watermeterinvoice.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.balancetech.watermeterinvoice.data.dao.ApartmentDao
import com.balancetech.watermeterinvoice.data.dao.InvoiceDao
import com.balancetech.watermeterinvoice.data.dao.MeterReadingDao
import com.balancetech.watermeterinvoice.data.entity.Apartment
import com.balancetech.watermeterinvoice.data.entity.Invoice
import com.balancetech.watermeterinvoice.data.entity.MeterReading

@Database(
    entities = [Apartment::class, MeterReading::class, Invoice::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun apartmentDao(): ApartmentDao
    abstract fun meterReadingDao(): MeterReadingDao
    abstract fun invoiceDao(): InvoiceDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "water_meter_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
