package com.balancetech.watermeterinvoice.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.balancetech.watermeterinvoice.data.database.AppDatabase
import com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository
import com.balancetech.watermeterinvoice.databinding.FragmentCalculationBinding
import com.balancetech.watermeterinvoice.viewmodel.CalculationViewModel
import com.balancetech.watermeterinvoice.viewmodel.CalculationViewModelFactory
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class CalculationFragment : Fragment() {
    private var _binding: FragmentCalculationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CalculationViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        val repository = WaterMeterRepository(
            database.apartmentDao(),
            database.meterReadingDao(),
            database.invoiceDao()
        )
        CalculationViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupApartmentSpinner()
        setupListeners()
        observeViewModel()
        
        // Default period (month-year format)
        val currentDate = SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Date())
        binding.etPeriod.setText(currentDate)
    }

    private fun setupApartmentSpinner() {
        viewModel.apartments.observe(viewLifecycleOwner) { apartments ->
            // Add sample apartments on first launch
            if (apartments.isEmpty()) {
                viewLifecycleOwner.lifecycleScope.launch {
                    val database = AppDatabase.getDatabase(requireContext())
                    val repository = WaterMeterRepository(
                        database.apartmentDao(),
                        database.meterReadingDao(),
                        database.invoiceDao()
                    )
                    val sampleApartments = listOf(
                        com.balancetech.watermeterinvoice.data.entity.Apartment(apartmentNumber = "1", floorNumber = 1, blockNumber = "A", ownerName = "Ahmet Yılmaz"),
                        com.balancetech.watermeterinvoice.data.entity.Apartment(apartmentNumber = "2", floorNumber = 1, blockNumber = "A", ownerName = "Mehmet Demir"),
                        com.balancetech.watermeterinvoice.data.entity.Apartment(apartmentNumber = "3", floorNumber = 2, blockNumber = "A", ownerName = "Ayşe Kaya"),
                        com.balancetech.watermeterinvoice.data.entity.Apartment(apartmentNumber = "4", floorNumber = 2, blockNumber = "A", ownerName = "Fatma Öz"),
                        com.balancetech.watermeterinvoice.data.entity.Apartment(apartmentNumber = "1", floorNumber = 1, blockNumber = "B", ownerName = "Ali Çelik"),
                        com.balancetech.watermeterinvoice.data.entity.Apartment(apartmentNumber = "2", floorNumber = 1, blockNumber = "B", ownerName = "Zeynep Arslan")
                    )
                    repository.insertApartments(sampleApartments)
                }
                return@observe
            }
            
            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                apartments.map { "${it.blockNumber ?: ""} ${it.floorNumber}. Floor - Apartment ${it.apartmentNumber}" }
            )
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerApartment.adapter = adapter
            
            // Select first apartment and load previous reading
            if (apartments.isNotEmpty()) {
                loadLastMeterReading(apartments[0].id)
            }
        }

        binding.spinnerApartment.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                viewModel.apartments.value?.get(position)?.let { apartment ->
                    loadLastMeterReading(apartment.id)
                }
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        })
    }

    private fun loadLastMeterReading(apartmentId: Long) {
        viewLifecycleOwner.lifecycleScope.launch {
            val lastReading = viewModel.getLastMeterReading(apartmentId)
            if (lastReading != null) {
                binding.etPreviousReading.setText(lastReading.newReading.toString())
            } else {
                binding.etPreviousReading.setText("0")
            }
        }
    }

    private fun setupListeners() {
        binding.btnCalculate.setOnClickListener {
            calculate()
        }
    }

    private fun observeViewModel() {
        viewModel.calculationResult.observe(viewLifecycleOwner) { result ->
            Toast.makeText(requireContext(), result, Toast.LENGTH_SHORT).show()
            if (result.contains("successfully")) {
                // Clear form
                binding.etNewReading.setText("")
                binding.etUnitPrice.setText("")
                binding.etNotes.setText("")
                // Update previous reading
                viewModel.apartments.value?.get(binding.spinnerApartment.selectedItemPosition)?.let { apartment ->
                    loadLastMeterReading(apartment.id)
                }
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.btnCalculate.isEnabled = !isLoading
        }
    }

    private fun calculate() {
        val selectedPosition = binding.spinnerApartment.selectedItemPosition
        val apartments = viewModel.apartments.value
        if (apartments == null || selectedPosition < 0 || selectedPosition >= apartments.size) {
            Toast.makeText(requireContext(), "Please select an apartment", Toast.LENGTH_SHORT).show()
            return
        }

        val apartment = apartments[selectedPosition]
        val previousReadingStr = binding.etPreviousReading.text.toString().trim()
        val newReadingStr = binding.etNewReading.text.toString().trim()
        val unitPriceStr = binding.etUnitPrice.text.toString().trim()
        val period = binding.etPeriod.text.toString().trim()
        val notes = binding.etNotes.text.toString().trim()

        if (previousReadingStr.isEmpty() || newReadingStr.isEmpty() || unitPriceStr.isEmpty() || period.isEmpty()) {
            Toast.makeText(requireContext(), "Please fill all required fields", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val previousReading = previousReadingStr.toDouble()
            val newReading = newReadingStr.toDouble()
            val unitPrice = unitPriceStr.toDouble()

            val consumedAmount = newReading - previousReading
            val totalAmount = consumedAmount * unitPrice

            binding.tvConsumedAmount.text = String.format("%.2f m³", consumedAmount)
            binding.tvTotalAmount.text = String.format("%.2f ₺", totalAmount)

            viewModel.calculateAndSave(
                apartment.id,
                previousReading,
                newReading,
                unitPrice,
                period,
                if (notes.isEmpty()) null else notes
            )
        } catch (e: NumberFormatException) {
            Toast.makeText(requireContext(), "Please enter valid numeric values", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

