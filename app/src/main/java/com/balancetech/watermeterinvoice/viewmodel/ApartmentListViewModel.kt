package com.balancetech.watermeterinvoice.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import com.balancetech.watermeterinvoice.data.entity.ApartmentInvoiceInfo
import com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository

class ApartmentListViewModel(private val repository: WaterMeterRepository) : ViewModel() {
    private val _selectedPeriod = MutableLiveData<String>()
    val selectedPeriod: LiveData<String> = _selectedPeriod

    val allPeriods: LiveData<List<String>> = repository.getAllPeriods().asLiveData()

    val apartmentInvoiceInfo: LiveData<List<ApartmentInvoiceInfo>> = 
        _selectedPeriod.switchMap { period ->
            if (period.isNullOrEmpty()) {
                MutableLiveData(emptyList())
            } else {
                repository.getApartmentInvoiceInfoByPeriod(period).asLiveData()
            }
        }

    fun setPeriod(period: String) {
        _selectedPeriod.value = period
    }

    fun getCurrentPeriod(): String = _selectedPeriod.value ?: ""
}

class ApartmentListViewModelFactory(private val repository: WaterMeterRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ApartmentListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ApartmentListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

