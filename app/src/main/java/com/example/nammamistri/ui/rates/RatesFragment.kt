package com.example.nammamistri.ui.rates

import android.app.AlertDialog
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nammamistri.data.MaterialRate
import com.example.nammamistri.databinding.FragmentRatesBinding

class RatesFragment : Fragment() {

    private var _binding: FragmentRatesBinding? = null
    private val binding get() = _binding!!
    private lateinit var vm: RatesViewModel
    private lateinit var adapter: RatesAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRatesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm = ViewModelProvider(this)[RatesViewModel::class.java]
        adapter = RatesAdapter(onDelete = { vm.deleteRate(it) })
        binding.rvRates.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRates.adapter = adapter
        vm.rates.observe(viewLifecycleOwner) { adapter.submitList(it) }
        binding.btnAddRate.setOnClickListener { showAddRateDialog() }
    }

    private fun showAddRateDialog() {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL; setPadding(50, 20, 50, 20)
        }
        val etName = EditText(requireContext()).apply { hint = "Material (Brick/Cement/Sand)" }
        val etUnit = EditText(requireContext()).apply { hint = "Unit (per piece/per bag/per cft)" }
        val etPrice = EditText(requireContext()).apply {
            hint = "Price (Rs.)"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
        val etSupplier = EditText(requireContext()).apply { hint = "Supplier (optional)" }
        layout.addView(etName); layout.addView(etUnit); layout.addView(etPrice); layout.addView(etSupplier)
        AlertDialog.Builder(requireContext()).setTitle("Add Material Rate").setView(layout)
            .setPositiveButton("Save") { _, _ ->
                val name = etName.text.toString().trim()
                val unit = etUnit.text.toString().trim()
                val price = etPrice.text.toString().toDoubleOrNull()
                if (name.isNotEmpty() && unit.isNotEmpty() && price != null) {
                    vm.addRate(MaterialRate(materialName = name, unit = unit, pricePerUnit = price, supplier = etSupplier.text.toString().trim()))
                } else Toast.makeText(requireContext(), "Fill required fields", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null).show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}

