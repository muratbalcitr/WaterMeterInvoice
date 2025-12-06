package com.balancetech.watermeterinvoice.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.balancetech.watermeterinvoice.data.entity.Apartment
import com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository
import kotlinx.coroutines.launch

class CalculationViewModel(private val repository: WaterMeterRepository) : ViewModel() {
    val apartments: LiveData<List<Apartment>> = repository.getAllApartments().asLiveData()

    private val _calculationResult = MutableLiveData<String>()
    val calculationResult: LiveData<String> = _calculationResult

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun calculateAndSave(
        apartmentId: Long,
        previousReading: Double,
        newReading: Double,
        unitPrice: Double,
        period: String,
        notes: String? = null
    ) {
        if (newReading < previousReading) {
            _calculationResult.value = "Error: New reading cannot be less than previous reading"
            return
        }

        viewModelScope.launch {
            try {
                _isLoading.value = true
                repository.saveMeterReadingAndInvoice(
                    apartmentId, previousReading, newReading, unitPrice, period, notes
                )
                _calculationResult.value = "Calculation saved successfully!"
            } catch (e: Exception) {
                _calculationResult.value = "Error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    suspend fun getLastMeterReading(apartmentId: Long) = repository.getLastMeterReading(apartmentId)
}

class CalculationViewModelFactory(private val repository: WaterMeterRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CalculationViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CalculationViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

