package com.balancetech.watermeterinvoice.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import com.balancetech.watermeterinvoice.data.entity.Invoice
import com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository

class PastInvoicesViewModel(private val repository: WaterMeterRepository) : ViewModel() {
    val allInvoices: LiveData<List<Invoice>> = repository.getAllInvoices().asLiveData()
    val allPeriods: LiveData<List<String>> = repository.getAllPeriods().asLiveData()
}

class PastInvoicesViewModelFactory(private val repository: WaterMeterRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PastInvoicesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PastInvoicesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

