package com.balancetech.watermeterinvoice.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.balancetech.watermeterinvoice.data.entity.Invoice
import com.balancetech.watermeterinvoice.databinding.ItemInvoiceBinding
import java.text.SimpleDateFormat
import java.util.*

class InvoiceAdapter : ListAdapter<Invoice, InvoiceAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemInvoiceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemInvoiceBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(invoice: Invoice) {
            binding.apply {
                tvPeriod.text = invoice.period
                tvAmount.text = String.format("%.2f ₺", invoice.amount)
                
                val dateStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                    .format(Date(invoice.creationDate))
                tvCreationDate.text = dateStr
                
                if (invoice.paymentStatus) {
                    tvPaymentStatus.text = "Paid"
                    tvPaymentStatus.setTextColor(binding.root.context.getColor(android.R.color.holo_green_dark))
                    if (invoice.paymentDate != null) {
                        val paymentDateStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                            .format(Date(invoice.paymentDate))
                        tvPaymentDate.text = "Payment: $paymentDateStr"
                        tvPaymentDate.visibility = ViewGroup.VISIBLE
                    } else {
                        tvPaymentDate.visibility = ViewGroup.GONE
                    }
                } else {
                    tvPaymentStatus.text = "Unpaid"
                    tvPaymentStatus.setTextColor(binding.root.context.getColor(android.R.color.holo_red_dark))
                    tvPaymentDate.visibility = ViewGroup.GONE
                }
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Invoice>() {
        override fun areItemsTheSame(oldItem: Invoice, newItem: Invoice): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Invoice, newItem: Invoice): Boolean {
            return oldItem == newItem
        }
    }
}

