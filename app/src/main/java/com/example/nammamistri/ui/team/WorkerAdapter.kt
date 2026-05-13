package com.example.nammamistri.ui.team

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nammamistri.R
import com.example.nammamistri.data.Worker
import com.example.nammamistri.databinding.ItemWorkerBinding

class WorkerAdapter(
    private val onAddDay: (Worker) -> Unit,
    private val onAdvance: (Worker) -> Unit,
    private val onDelete: (Worker) -> Unit
) : ListAdapter<Worker, WorkerAdapter.VH>(Diff()) {

    inner class VH(private val b: ItemWorkerBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(w: Worker) {
            b.tvWorkerName.text = w.name
            b.tvRole.text = w.role
            b.tvWageInfo.text = "Days: ${w.daysWorked}  |  Rate: Rs.${w.dailyWage}/day  |  Advance: Rs.${w.totalAdvance}"
            val balance = (w.daysWorked * w.dailyWage) - w.totalAdvance
            b.tvBalanceDue.text = "Balance Due: Rs.${"%.0f".format(balance)}"
            b.tvBalanceDue.setTextColor(
                if (balance >= 0) ContextCompat.getColor(b.root.context, R.color.green_success)
                else ContextCompat.getColor(b.root.context, R.color.red_error)
            )
            b.btnAddDay.setOnClickListener { onAddDay(w) }
            b.btnAdvance.setOnClickListener { onAdvance(w) }
            b.btnDelete.setOnClickListener { onDelete(w) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemWorkerBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    class Diff : DiffUtil.ItemCallback<Worker>() {
        override fun areItemsTheSame(o: Worker, n: Worker) = o.id == n.id
        override fun areContentsTheSame(o: Worker, n: Worker) = o == n
    }
}

