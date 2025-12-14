package com.example.nfdb.search.person

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.nfdb.databinding.GridViewPersonBinding
import com.example.nfdb.network.PersonProperty

class PersonGridAdapter(private val onClickListener: OnClickListener) : ListAdapter<PersonProperty, PersonGridAdapter.PersonViewHolder>(DiffCallBack){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PersonViewHolder {
        return PersonViewHolder(GridViewPersonBinding.inflate(LayoutInflater.from(parent.context)))
    }

    override fun onBindViewHolder(holder: PersonViewHolder, position: Int) {
        val person = getItem(position)
        holder.itemView.setOnClickListener {
            onClickListener.onClick(person)
        }
        holder.bind(person)
    }

    companion object DiffCallBack : DiffUtil.ItemCallback<PersonProperty>() {
        override fun areItemsTheSame(oldItem: PersonProperty, newItem: PersonProperty): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: PersonProperty, newItem: PersonProperty): Boolean {
            return oldItem.id == newItem.id
        }
    }

    class PersonViewHolder(private var binding: GridViewPersonBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(person: PersonProperty) {
            binding.property = person
            binding.executePendingBindings()
        }
    }

    class OnClickListener(val clickListener: (person: PersonProperty) -> Unit) {
        fun onClick(person: PersonProperty) = clickListener(person)
    }
}



