package com.balancetech.watermeterinvoice.data.repository

import com.balancetech.watermeterinvoice.data.dao.ApartmentDao
import com.balancetech.watermeterinvoice.data.dao.InvoiceDao
import com.balancetech.watermeterinvoice.data.dao.MeterReadingDao
import com.balancetech.watermeterinvoice.data.entity.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class WaterMeterRepository(
    private val apartmentDao: ApartmentDao,
    private val meterReadingDao: MeterReadingDao,
    private val invoiceDao: InvoiceDao
) {
    // Apartment operations
    fun getAllApartments(): Flow<List<Apartment>> = apartmentDao.getAllApartments()
    suspend fun getApartmentById(id: Long): Apartment? = apartmentDao.getApartmentById(id)
    suspend fun insertApartment(apartment: Apartment): Long = apartmentDao.insertApartment(apartment)
    suspend fun insertApartments(apartments: List<Apartment>) = apartmentDao.insertApartments(apartments)
    suspend fun updateApartment(apartment: Apartment) = apartmentDao.updateApartment(apartment)
    suspend fun deleteApartment(apartment: Apartment) = apartmentDao.deleteApartment(apartment)

    // Meter reading operations
    fun getAllMeterReadings(): Flow<List<MeterReading>> = meterReadingDao.getAllMeterReadings()
    fun getMeterReadingsByApartmentId(apartmentId: Long): Flow<List<MeterReading>> = 
        meterReadingDao.getMeterReadingsByApartmentId(apartmentId)
    fun getMeterReadingsByPeriod(period: String): Flow<List<MeterReading>> = 
        meterReadingDao.getMeterReadingsByPeriod(period)
    suspend fun getLastMeterReading(apartmentId: Long): MeterReading? = 
        meterReadingDao.getLastMeterReading(apartmentId)
    suspend fun insertMeterReading(meterReading: MeterReading): Long = 
        meterReadingDao.insertMeterReading(meterReading)

    // Invoice operations
    fun getAllInvoices(): Flow<List<Invoice>> = invoiceDao.getAllInvoices()
    fun getInvoicesByPeriod(period: String): Flow<List<Invoice>> = 
        invoiceDao.getInvoicesByPeriod(period)
    fun getInvoicesByApartmentId(apartmentId: Long): Flow<List<Invoice>> = 
        invoiceDao.getInvoicesByApartmentId(apartmentId)
    fun getAllPeriods(): Flow<List<String>> = invoiceDao.getAllPeriods()
    suspend fun insertInvoice(invoice: Invoice): Long = invoiceDao.insertInvoice(invoice)
    suspend fun updateInvoice(invoice: Invoice) = invoiceDao.updateInvoice(invoice)

    // Combine apartment and invoice information
    fun getApartmentInvoiceInfoByPeriod(period: String): Flow<List<ApartmentInvoiceInfo>> {
        return combine(
            getAllApartments(),
            getInvoicesByPeriod(period),
            getAllMeterReadings()
        ) { apartments, invoices, meterReadings ->
            apartments.map { apartment ->
                val invoice = invoices.find { it.apartmentId == apartment.id }
                val meterReading = invoice?.let { 
                    meterReadings.find { mr -> mr.id == it.meterReadingId }
                }
                ApartmentInvoiceInfo(apartment, invoice, meterReading)
            }
        }
    }

    // Save meter reading and create invoice
    suspend fun saveMeterReadingAndInvoice(
        apartmentId: Long,
        previousReading: Double,
        newReading: Double,
        unitPrice: Double,
        period: String,
        notes: String? = null
    ): Long {
        val consumedAmount = newReading - previousReading
        val totalAmount = consumedAmount * unitPrice

        val meterReading = MeterReading(
            apartmentId = apartmentId,
            previousReading = previousReading,
            newReading = newReading,
            unitPrice = unitPrice,
            consumedAmount = consumedAmount,
            totalAmount = totalAmount,
            period = period,
            notes = notes
        )

        val meterReadingId = insertMeterReading(meterReading)

        val invoice = Invoice(
            apartmentId = apartmentId,
            meterReadingId = meterReadingId,
            period = period,
            amount = totalAmount
        )

        insertInvoice(invoice)
        return meterReadingId
    }
}
