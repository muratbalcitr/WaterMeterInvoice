package com.balancetech.watermeterinvoice.data.entity

data class ApartmentInvoiceInfo(
    val apartment: Apartment,
    val invoice: Invoice?,
    val meterReading: MeterReading?
)

