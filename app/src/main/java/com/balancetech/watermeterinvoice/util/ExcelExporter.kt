package com.balancetech.watermeterinvoice.util

import android.content.Context
import com.balancetech.watermeterinvoice.data.entity.ApartmentInvoiceInfo
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStreamWriter
import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat
import java.util.*

class ExcelExporter(private val context: Context) {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault())

    fun exportApartmentInvoicesToExcel(
        apartmentInvoiceInfoList: List<ApartmentInvoiceInfo>,
        period: String
    ): File? {
        return try {
            // Create CSV file compatible with Excel
            val fileName = "Water_Meter_Invoices_${period}_${dateFormat.format(Date())}.csv"
            val file = File(context.getExternalFilesDir(null), fileName)
            val fileOutputStream = FileOutputStream(file)
            val outputStreamWriter = OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8)
            
            // Add BOM for Turkish characters in Excel
            outputStreamWriter.write("\uFEFF")
            
            // Header row
            val headers = arrayOf(
                "Apartment No", "Floor No", "Block", "Owner Name", "Phone",
                "Previous Reading", "New Reading", "Consumed Amount (m³)", "Unit Price (₺)",
                "Total Amount (₺)", "Period", "Reading Date"
            )
            outputStreamWriter.write(headers.joinToString(",") { "\"$it\"" })
            outputStreamWriter.write("\n")
            
            // Data rows
            apartmentInvoiceInfoList.forEach { info ->
                val meterReading = info.meterReading
                val row = mutableListOf<String>()
                
                row.add(info.apartment.apartmentNumber)
                row.add(info.apartment.floorNumber.toString())
                row.add(info.apartment.blockNumber ?: "")
                row.add(info.apartment.ownerName ?: "")
                row.add(info.apartment.phone ?: "")
                
                if (meterReading != null) {
                    row.add(String.format("%.2f", meterReading.previousReading))
                    row.add(String.format("%.2f", meterReading.newReading))
                    row.add(String.format("%.2f", meterReading.consumedAmount))
                    row.add(String.format("%.2f", meterReading.unitPrice))
                    row.add(String.format("%.2f", meterReading.totalAmount))
                    row.add(meterReading.period)
                    
                    val dateStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                        .format(Date(meterReading.readingDate))
                    row.add(dateStr)
                } else {
                    row.add("")
                    row.add("")
                    row.add("")
                    row.add("")
                    row.add("")
                    row.add("")
                    row.add("")
                }
                
                // Write in CSV format (escape commas and quotes)
                outputStreamWriter.write(row.joinToString(",") { value ->
                    val escaped = value.replace("\"", "\"\"")
                    "\"$escaped\""
                })
                outputStreamWriter.write("\n")
            }
            
            outputStreamWriter.close()
            fileOutputStream.close()
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
