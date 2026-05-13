package com.example.nammamistri.ui.team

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
import com.example.nammamistri.data.Worker
import com.example.nammamistri.databinding.FragmentTeamBinding

class TeamFragment : Fragment() {

    private var _binding: FragmentTeamBinding? = null
    private val binding get() = _binding!!
    private lateinit var vm: TeamViewModel
    private lateinit var adapter: WorkerAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTeamBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm = ViewModelProvider(this)[TeamViewModel::class.java]
        adapter = WorkerAdapter(
            onAddDay = { vm.addDay(it); Toast.makeText(requireContext(), "Day added for ${it.name}", Toast.LENGTH_SHORT).show() },
            onAdvance = { showAdvanceDialog(it) },
            onDelete = { w ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete ${w.name}?")
                    .setPositiveButton("Yes") { _, _ -> vm.deleteWorker(w) }
                    .setNegativeButton("No", null).show()
            }
        )
        binding.rvWorkers.layoutManager = LinearLayoutManager(requireContext())
        binding.rvWorkers.adapter = adapter
        vm.workers.observe(viewLifecycleOwner) { adapter.submitList(it) }
        binding.btnAddWorker.setOnClickListener { showAddWorkerDialog() }
    }

    private fun showAddWorkerDialog() {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL; setPadding(50, 20, 50, 20)
        }
        val etName = EditText(requireContext()).apply { hint = "Worker Name" }
        val etRole = EditText(requireContext()).apply { hint = "Role (Mason/Helper)" }
        val etWage = EditText(requireContext()).apply {
            hint = "Daily Wage (Rs.)"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
        layout.addView(etName); layout.addView(etRole); layout.addView(etWage)
        AlertDialog.Builder(requireContext()).setTitle("Add Worker").setView(layout)
            .setPositiveButton("Add") { _, _ ->
                val name = etName.text.toString().trim()
                val role = etRole.text.toString().trim()
                val wage = etWage.text.toString().toDoubleOrNull()
                if (name.isNotEmpty() && role.isNotEmpty() && wage != null) {
                    vm.addWorker(Worker(name = name, role = role, dailyWage = wage))
                } else Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null).show()
    }

    private fun showAdvanceDialog(w: Worker) {
        val et = EditText(requireContext()).apply {
            hint = "Amount (Rs.)"
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
        AlertDialog.Builder(requireContext()).setTitle("Advance for ${w.name}").setView(et)
            .setPositiveButton("Add") { _, _ ->
                val amt = et.text.toString().toDoubleOrNull()
                if (amt != null && amt > 0) vm.addAdvance(w, amt)
                else Toast.makeText(requireContext(), "Enter valid amount", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null).show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
