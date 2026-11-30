package com.Azril.hydracheck

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.Azril.hydracheck.databinding.FragmentHistoryBinding

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val record = ResultStorage.load(requireContext())

        if (record == null) {
            binding.tvEmpty.visibility = View.VISIBLE
            binding.cardSaved.visibility = View.GONE
            return
        }

        val r = record.result
        binding.tvSavedTime.text = "Saved on ${record.savedAt}"
        binding.tvSavedTarget.text = "Daily target: ${r.targetMl} ml"
        binding.tvSavedRemaining.text =
            "Remaining: ${r.remainingMl} ml (${r.glassesLeft} glasses of 250 ml)"
        binding.tvSavedStatus.text = "Status: ${r.status}"
        binding.cardSaved.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE

        binding.btnShareSaved.setOnClickListener {
            ShareHelper.shareResult(requireContext(), r)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}