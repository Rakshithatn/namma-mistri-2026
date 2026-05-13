package com.example.nammamistri.ui.sites

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nammamistri.R
import com.example.nammamistri.data.Site
import com.example.nammamistri.databinding.ItemSiteBinding

class SiteAdapter(
    private val onComplete: (Site) -> Unit,
    private val onDelete: (Site) -> Unit
) : ListAdapter<Site, SiteAdapter.VH>(Diff()) {

    inner class VH(private val b: ItemSiteBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(s: Site) {
            b.tvSiteName.text = s.name
            b.tvOwner.text = "Owner: ${s.ownerName}"
            b.tvLocation.text = "Location: ${s.location}"
            b.tvDate.text = "Started: ${s.createdDate}"
            b.tvStatus.text = s.status
            b.tvStatus.setBackgroundColor(
                if (s.status == "Active") ContextCompat.getColor(b.root.context, R.color.green_success)
                else ContextCompat.getColor(b.root.context, R.color.grey)
            )
            b.btnComplete.setOnClickListener { onComplete(s) }
            b.btnDeleteSite.setOnClickListener { onDelete(s) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemSiteBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    class Diff : DiffUtil.ItemCallback<Site>() {
        override fun areItemsTheSame(o: Site, n: Site) = o.id == n.id
        override fun areContentsTheSame(o: Site, n: Site) = o == n
    }
}

