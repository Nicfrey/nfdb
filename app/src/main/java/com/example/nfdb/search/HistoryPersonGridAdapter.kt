package com.example.nfdb.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nfdb.database.HistorySearchPeople
import com.example.nfdb.databinding.GridViewHistoryPersonBinding

class HistoryPersonGridAdapter(private val onClickListener: OnClickListener) : ListAdapter<HistorySearchPeople, HistoryPersonGridAdapter.HistoryPersonViewHolder>(DiffCallBack) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HistoryPersonViewHolder {
        return HistoryPersonViewHolder(
            GridViewHistoryPersonBinding.inflate(
                LayoutInflater.from(
                    parent.context
                )
            )
        )
    }

    override fun onBindViewHolder(
        holder: HistoryPersonViewHolder,
        position: Int
    ) {
        val person = getItem(position)
        holder.itemView.setOnClickListener {
            onClickListener.onClick(person)
        }
        holder.bind(person)
    }

    companion object DiffCallBack : DiffUtil.ItemCallback<HistorySearchPeople>() {
        override fun areItemsTheSame(
            oldItem: HistorySearchPeople,
            newItem: HistorySearchPeople
        ): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(
            oldItem: HistorySearchPeople,
            newItem: HistorySearchPeople
        ): Boolean {
            return oldItem.id == newItem.id
        }
    }

    class HistoryPersonViewHolder(private var binding: GridViewHistoryPersonBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(person: HistorySearchPeople) {
            binding.property = person
            binding.executePendingBindings()
        }
    }

    class OnClickListener(val clickListener: (person: HistorySearchPeople) -> Unit) {
        fun onClick(person: HistorySearchPeople) = clickListener(person)
    }

}