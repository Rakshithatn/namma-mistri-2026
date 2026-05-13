package com.example.nammamistri.ui.rates

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nammamistri.data.MaterialRate
import com.example.nammamistri.databinding.ItemRateBinding

class RatesAdapter(
    private val onDelete: (MaterialRate) -> Unit
) : ListAdapter<MaterialRate, RatesAdapter.VH>(Diff()) {

    inner class VH(private val b: ItemRateBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(r: MaterialRate) {
            b.tvMaterialName.text = r.materialName
            b.tvPrice.text = "Rs.${r.pricePerUnit} / ${r.unit}"
            b.tvSupplier.text = if (r.supplier.isNotEmpty()) "Supplier: ${r.supplier}" else ""
            b.btnDeleteRate.setOnClickListener { onDelete(r) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemRateBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    class Diff : DiffUtil.ItemCallback<MaterialRate>() {
        override fun areItemsTheSame(o: MaterialRate, n: MaterialRate) = o.id == n.id
        override fun areContentsTheSame(o: MaterialRate, n: MaterialRate) = o == n
    }
}

