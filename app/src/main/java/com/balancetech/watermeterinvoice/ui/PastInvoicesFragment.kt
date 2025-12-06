package com.balancetech.watermeterinvoice.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.balancetech.watermeterinvoice.data.database.AppDatabase
import com.balancetech.watermeterinvoice.data.repository.WaterMeterRepository
import com.balancetech.watermeterinvoice.databinding.FragmentPastInvoicesBinding
import com.balancetech.watermeterinvoice.viewmodel.PastInvoicesViewModel
import com.balancetech.watermeterinvoice.viewmodel.PastInvoicesViewModelFactory

class PastInvoicesFragment : Fragment() {
    private var _binding: FragmentPastInvoicesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PastInvoicesViewModel by viewModels {
        val database = AppDatabase.getDatabase(requireContext())
        val repository = WaterMeterRepository(
            database.apartmentDao(),
            database.meterReadingDao(),
            database.invoiceDao()
        )
        PastInvoicesViewModelFactory(repository)
    }

    private lateinit var adapter: InvoiceAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPastInvoicesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = InvoiceAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.allInvoices.observe(viewLifecycleOwner) { invoices ->
            adapter.submitList(invoices)
            val totalAmount = invoices.sumOf { it.amount }
            binding.tvTotalAmount.text = String.format("Total: %.2f ₺", totalAmount)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

