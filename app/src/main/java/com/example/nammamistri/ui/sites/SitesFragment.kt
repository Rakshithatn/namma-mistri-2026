package com.example.nammamistri.ui.sites

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nammamistri.data.Site
import com.example.nammamistri.databinding.FragmentSitesBinding
import java.text.SimpleDateFormat
import java.util.*

class SitesFragment : Fragment() {

    private var _binding: FragmentSitesBinding? = null
    private val binding get() = _binding!!
    private lateinit var vm: SitesViewModel
    private lateinit var adapter: SiteAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSitesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm = ViewModelProvider(this)[SitesViewModel::class.java]
        adapter = SiteAdapter(
            onComplete = { vm.completeSite(it); Toast.makeText(requireContext(), "Marked complete", Toast.LENGTH_SHORT).show() },
            onDelete = { s ->
                AlertDialog.Builder(requireContext()).setTitle("Delete ${s.name}?")
                    .setPositiveButton("Yes") { _, _ -> vm.deleteSite(s) }
                    .setNegativeButton("No", null).show()
            }
        )
        binding.rvSites.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSites.adapter = adapter
        vm.sites.observe(viewLifecycleOwner) { adapter.submitList(it) }
        binding.btnAddSite.setOnClickListener { showAddDialog() }
    }

    private fun showAddDialog() {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL; setPadding(50, 20, 50, 20)
        }
        val etName = EditText(requireContext()).apply { hint = "Site Name" }
        val etLoc = EditText(requireContext()).apply { hint = "Location / Area" }
        val etOwner = EditText(requireContext()).apply { hint = "Owner Name" }
        layout.addView(etName); layout.addView(etLoc); layout.addView(etOwner)
        AlertDialog.Builder(requireContext()).setTitle("New Site").setView(layout)
            .setPositiveButton("Add") { _, _ ->
                val name = etName.text.toString().trim()
                val loc = etLoc.text.toString().trim()
                val owner = etOwner.text.toString().trim()
                if (name.isNotEmpty() && loc.isNotEmpty() && owner.isNotEmpty()) {
                    val date = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
                    vm.addSite(Site(name = name, location = loc, ownerName = owner, createdDate = date))
                } else Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null).show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
