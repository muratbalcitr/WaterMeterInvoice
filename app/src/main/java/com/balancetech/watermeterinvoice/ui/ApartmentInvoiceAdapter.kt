package com.balancetech.watermeterinvoice.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.balancetech.watermeterinvoice.data.entity.ApartmentInvoiceInfo
import com.balancetech.watermeterinvoice.databinding.ItemApartmentInvoiceBinding
import java.text.SimpleDateFormat
import java.util.*

class ApartmentInvoiceAdapter : ListAdapter<ApartmentInvoiceInfo, ApartmentInvoiceAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemApartmentInvoiceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemApartmentInvoiceBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(info: ApartmentInvoiceInfo) {
            binding.apply {
                val apartment = info.apartment
                val meterReading = info.meterReading
                val invoice = info.invoice

                tvApartmentNumber.text = "Apartment ${apartment.apartmentNumber}"
                tvFloorNumber.text = "${apartment.floorNumber}. Floor"
                if (apartment.blockNumber != null) {
                    tvBlockNumber.text = "Block: ${apartment.blockNumber}"
                    tvBlockNumber.visibility = ViewGroup.VISIBLE
                } else {
                    tvBlockNumber.visibility = ViewGroup.GONE
                }
                if (apartment.ownerName != null) {
                    tvOwnerName.text = apartment.ownerName
                    tvOwnerName.visibility = ViewGroup.VISIBLE
                } else {
                    tvOwnerName.visibility = ViewGroup.GONE
                }
                if (apartment.phone != null && apartment.phone.isNotEmpty()) {
                    tvPhone.text = apartment.phone
                    tvPhone.visibility = ViewGroup.VISIBLE
                } else {
                    tvPhone.visibility = ViewGroup.GONE
                }

                if (meterReading != null && invoice != null) {
                    tvConsumedAmount.text = String.format("%.2f m³", meterReading.consumedAmount)
                    tvAmount.text = String.format("%.2f ₺", invoice.amount)
                    tvPeriod.text = meterReading.period
                    
                    val dateStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                        .format(Date(meterReading.readingDate))
                    tvReadingDate.text = dateStr
                    
                    cardView.alpha = 1.0f
                } else {
                    tvConsumedAmount.text = "-"
                    tvAmount.text = "0.00 ₺"
                    tvPeriod.text = "-"
                    tvReadingDate.text = "-"
                    cardView.alpha = 0.6f
                }
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ApartmentInvoiceInfo>() {
        override fun areItemsTheSame(oldItem: ApartmentInvoiceInfo, newItem: ApartmentInvoiceInfo): Boolean {
            return oldItem.apartment.id == newItem.apartment.id
        }

        override fun areContentsTheSame(oldItem: ApartmentInvoiceInfo, newItem: ApartmentInvoiceInfo): Boolean {
            return oldItem == newItem
        }
    }
}

