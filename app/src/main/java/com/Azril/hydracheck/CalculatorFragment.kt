package com.Azril.hydracheck

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.Azril.hydracheck.databinding.FragmentCalculatorBinding

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = ArrayAdapter.createFromResource(
            requireContext(), R.array.activity_levels, android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spActivity.adapter = adapter

        binding.btnCalculate.setOnClickListener { onCalculate() }
    }

    private fun onCalculate() {
        binding.tilWeight.error = null
        binding.tilDrunk.error = null

        val weightText = binding.etWeight.text.toString().trim()
        val drunkText = binding.etDrunk.text.toString().trim()
        val weight = weightText.toIntOrNull()
        val drunk = drunkText.toIntOrNull()
        var valid = true

        if (weightText.isEmpty()) {
            binding.tilWeight.error = "Please enter your weight"
            valid = false
        } else if (weight == null ||
            weight < HydrationCalculator.MIN_WEIGHT || weight > HydrationCalculator.MAX_WEIGHT) {
            binding.tilWeight.error =
                "Weight must be a whole number between ${HydrationCalculator.MIN_WEIGHT} and ${HydrationCalculator.MAX_WEIGHT} kg"
            valid = false
        }

        if (drunkText.isEmpty()) {
            binding.tilDrunk.error = "Please enter water drunk today (enter 0 if none)"
            valid = false
        } else if (drunk == null || drunk < 0 || drunk > HydrationCalculator.MAX_INTAKE) {
            binding.tilDrunk.error =
                "Water must be a whole number between 0 and ${HydrationCalculator.MAX_INTAKE} ml"
            valid = false
        }

        if (!valid) {
            binding.cardResult.visibility = View.GONE
            return
        }

        val result = HydrationCalculator.calculate(
            weightKg = weight!!,
            activity = binding.spActivity.selectedItem.toString(),
            isHot = binding.rgWeather.checkedRadioButtonId == R.id.rbHot,
            drunkMl = drunk!!
        )

        binding.tvTarget.text = "Daily target: ${result.targetMl} ml"
        binding.tvRemaining.text =
            "Remaining: ${result.remainingMl} ml (${result.glassesLeft} glasses of 250 ml)"
        binding.tvStatus.text = "Status: ${result.status}"
        ResultStorage.save(requireContext(), result)
        binding.btnShare.setOnClickListener {
            ShareHelper.shareResult(requireContext(), result)
        }
        binding.cardResult.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}