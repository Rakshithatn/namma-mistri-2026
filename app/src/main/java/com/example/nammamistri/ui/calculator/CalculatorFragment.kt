package com.example.nammamistri.ui.calculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.nammamistri.data.AppDatabase
import com.example.nammamistri.databinding.FragmentCalculatorBinding
import kotlinx.coroutines.launch
import kotlin.math.ceil

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    private val thicknessOptions = arrayOf(
        "4.5 inch (Half Brick)",
        "9 inch (Full Brick)",
        "13.5 inch (1.5 Brick)"
    )
    private val thicknessInFeet = doubleArrayOf(0.375, 0.75, 1.125)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            thicknessOptions
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerThickness.adapter = adapter
        binding.btnCalculate.setOnClickListener { calculate() }
    }

    private fun calculate() {
        val lengthStr = binding.etLength.text.toString().trim()
        val widthStr = binding.etWidth.text.toString().trim()
        val heightStr = binding.etHeight.text.toString().trim()

        if (lengthStr.isEmpty() || widthStr.isEmpty() || heightStr.isEmpty()) {
            Toast.makeText(requireContext(), "Enter Length, Width and Height", Toast.LENGTH_SHORT).show()
            return
        }

        val length = lengthStr.toDoubleOrNull()
        val width = widthStr.toDoubleOrNull()
        val height = heightStr.toDoubleOrNull()

        if (length == null || width == null || height == null ||
            length <= 0 || width <= 0 || height <= 0) {
            Toast.makeText(requireContext(), "Enter valid numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val thickness = thicknessInFeet[binding.spinnerThickness.selectedItemPosition]
        val volumeCft = length * width * height * thickness
        val volumeM3 = volumeCft * 0.0283
        val bricks = ceil(volumeM3 * 500).toInt()
        val cement = ceil(volumeM3 * 1.2).toInt()
        val sandCft = ceil(volumeM3 * 0.27 * 35.3).toInt()

        binding.cardResults.visibility = View.VISIBLE
        binding.tvBricks.text = "Bricks: $bricks nos"
        binding.tvCement.text = "Cement Bags (50kg): $cement bags"
        binding.tvSand.text = "Sand: $sandCft cubic feet"
        binding.tvVolume.text = "Volume: ${"%.2f".format(volumeCft)} cft | ${"%.4f".format(volumeM3)} m3"

        // Fetch rates and calculate total cost
        val db = AppDatabase.getDatabase(requireContext())
        lifecycleScope.launch {
            val rates = db.materialRateDao().getAllRatesOnce()

            var brickRate = 0.0
            var cementRate = 0.0
            var sandRate = 0.0

            for (rate in rates) {
                when {
                    rate.materialName.contains("brick", ignoreCase = true) -> brickRate = rate.pricePerUnit
                    rate.materialName.contains("cement", ignoreCase = true) -> cementRate = rate.pricePerUnit
                    rate.materialName.contains("sand", ignoreCase = true) -> sandRate = rate.pricePerUnit
                }
            }

            val brickCost = bricks * brickRate
            val cementCost = cement * cementRate
            val sandCost = sandCft * sandRate
            val totalCost = brickCost + cementCost + sandCost

            activity?.runOnUiThread {
                if (totalCost > 0) {
                    binding.cardCost.visibility = View.VISIBLE
                    binding.tvBrickCost.text = "Bricks: $bricks × Rs.$brickRate = Rs.$brickCost"
                    binding.tvCementCost.text = "Cement: $cement × Rs.$cementRate = Rs.$cementCost"
                    binding.tvSandCost.text = "Sand: $sandCft × Rs.$sandRate = Rs.$sandCost"
                    binding.tvTotalCost.text = "Grand Total: Rs.$totalCost"
                } else {
                    binding.cardCost.visibility = View.GONE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}