package com.balancetech.watermeterinvoice.data.dao

import androidx.room.*
import com.balancetech.watermeterinvoice.data.entity.Invoice
import kotlinx.coroutines.flow.Flow

@Dao
interface InvoiceDao {
    @Query("SELECT * FROM invoices WHERE period = :period ORDER BY creationDate DESC")
    fun getInvoicesByPeriod(period: String): Flow<List<Invoice>>

    @Query("SELECT * FROM invoices WHERE apartmentId = :apartmentId ORDER BY creationDate DESC")
    fun getInvoicesByApartmentId(apartmentId: Long): Flow<List<Invoice>>

    @Query("SELECT * FROM invoices ORDER BY creationDate DESC")
    fun getAllInvoices(): Flow<List<Invoice>>

    @Query("SELECT DISTINCT period FROM invoices ORDER BY period DESC")
    fun getAllPeriods(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInvoice(invoice: Invoice): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInvoices(invoices: List<Invoice>)

    @Update
    suspend fun updateInvoice(invoice: Invoice)

    @Delete
    suspend fun deleteInvoice(invoice: Invoice)

    @Query("DELETE FROM invoices WHERE period = :period")
    suspend fun deleteInvoicesByPeriod(period: String)
}

