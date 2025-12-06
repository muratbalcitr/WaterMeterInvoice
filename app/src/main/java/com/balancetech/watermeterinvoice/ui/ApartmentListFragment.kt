package com.balancetech.watermeterinvoice.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.balancetech.watermeterinvoice.R
import com.balancetech.watermeterinvoice.data.database.AppDatabase
import com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository
import com.balancetech.watermeterinvoice.databinding.FragmentApartmentListBinding
import com.balancetech.watermeterinvoice.util.ExcelExporter
import com.balancetech.watermeterinvoice.viewmodel.ApartmentListViewModel
import com.balancetech.watermeterinvoice.viewmodel.ApartmentListViewModelFactory
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class ApartmentListFragment : Fragment() {
    private var _binding: FragmentApartmentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ApartmentListViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        val repository = WaterMeterRepository(
            database.apartmentDao(),
            database.meterReadingDao(),
            database.invoiceDao()
        )
        ApartmentListViewModelFactory(repository)
    }

    private lateinit var adapter: ApartmentInvoiceAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentApartmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupPeriodSpinner()
        setupListeners()
        observeViewModel()
    }
    
    private fun setupPeriodSpinner() {
        viewModel.allPeriods.observe(viewLifecycleOwner) { periods ->
            val periodList = periods.toMutableList()
            
            // If no periods, add current month
            val currentDate = SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Date())
            if (!periodList.contains(currentDate)) {
                periodList.add(0, currentDate)
            }
            
            // Show periods in descending order (newest first)
            periodList.sortDescending()
            
            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                periodList
            )
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerPeriod.adapter = adapter
            
            // Select first period
            if (periodList.isNotEmpty()) {
                val selectedPeriod = periodList[0]
                viewModel.setPeriod(selectedPeriod)
                val position = periodList.indexOf(selectedPeriod)
                if (position >= 0) {
                    binding.spinnerPeriod.setSelection(position)
                }
            }
        }
        
        binding.spinnerPeriod.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedPeriod = parent?.getItemAtPosition(position) as? String
                selectedPeriod?.let {
                    viewModel.setPeriod(it)
                }
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        })
    }

    private fun setupRecyclerView() {
        adapter = ApartmentInvoiceAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnExcelExport.setOnClickListener {
            exportToExcel()
        }
        
        binding.fabAddApartment.setOnClickListener {
            showAddApartmentDialog()
        }
    }
    
    private fun showAddApartmentDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_apartment, null)
        val etApartmentNumber = dialogView.findViewById<TextInputEditText>(R.id.etApartmentNumber)
        val etFloorNumber = dialogView.findViewById<TextInputEditText>(R.id.etFloorNumber)
        val etBlockNumber = dialogView.findViewById<TextInputEditText>(R.id.etBlockNumber)
        val etOwnerName = dialogView.findViewById<TextInputEditText>(R.id.etOwnerName)
        val etPhone = dialogView.findViewById<TextInputEditText>(R.id.etPhone)
        
        val dialog = AlertDialog.Builder(requireContext())
            .setTitle("Add New Apartment")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val apartmentNumber = etApartmentNumber.text.toString().trim()
                val floorNumberStr = etFloorNumber.text.toString().trim()
                val blockNumber = etBlockNumber.text.toString().trim()
                val ownerName = etOwnerName.text.toString().trim()
                val phone = etPhone.text.toString().trim()
                
                if (apartmentNumber.isEmpty() || floorNumberStr.isEmpty()) {
                    Toast.makeText(requireContext(), "Apartment Number and Floor Number are required", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                
                try {
                    val floorNumber = floorNumberStr.toInt()
                    viewLifecycleOwner.lifecycleScope.launch {
                        val database = AppDatabase.getDatabase(requireContext())
                        val repository = WaterMeterRepository(
                            database.apartmentDao(),
                            database.meterReadingDao(),
                            database.invoiceDao()
                        )
                        val apartment = com.balancetech.watermeterinvoice.data.entity.Apartment(
                            apartmentNumber = apartmentNumber,
                            floorNumber = floorNumber,
                            blockNumber = if (blockNumber.isEmpty()) null else blockNumber,
                            ownerName = if (ownerName.isEmpty()) null else ownerName,
                            phone = if (phone.isEmpty()) null else phone
                        )
                        repository.insertApartment(apartment)
                        Toast.makeText(requireContext(), "Apartment added successfully", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: NumberFormatException) {
                    Toast.makeText(requireContext(), "Please enter a valid floor number", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .create()
        
        dialog.show()
    }

    private fun observeViewModel() {
        viewModel.apartmentInvoiceInfo.observe(viewLifecycleOwner) { infoList ->
            adapter.submitList(infoList)
            val totalAmount = infoList.sumOf { it.invoice?.amount ?: 0.0 }
            binding.tvTotalAmount.text = String.format("Total: %.2f ₺", totalAmount)
        }
    }

    private fun exportToExcel() {
        val infoList = viewModel.apartmentInvoiceInfo.value ?: emptyList()
        if (infoList.isEmpty()) {
            Toast.makeText(requireContext(), "No data to export", Toast.LENGTH_SHORT).show()
            return
        }

        val period = viewModel.getCurrentPeriod()
        val exporter = ExcelExporter(requireContext())
        val file = exporter.exportApartmentInvoicesToExcel(infoList, period)

        if (file != null) {
            shareFile(file)
        } else {
            Toast.makeText(requireContext(), "Error creating CSV file", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun shareFile(file: java.io.File) {
        try {
            val uri: Uri = FileProvider.getUriForFile(
                requireContext(),
                "${requireContext().packageName}.fileprovider",
                file
            )
            
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_STREAM, uri)
                type = "text/csv"
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            
            startActivity(Intent.createChooser(shareIntent, "Share CSV file"))
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Error sharing file", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

