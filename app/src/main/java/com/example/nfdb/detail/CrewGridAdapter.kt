package com.example.nfdb.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nfdb.databinding.GridViewCrewBinding
import com.example.nfdb.network.detail.Crew

class CrewGridAdapter(private val onClickListener: OnClickListener) : ListAdapter<Crew, CrewGridAdapter.CrewViewHolder>(DiffCallBack) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CrewViewHolder {
        return CrewViewHolder(GridViewCrewBinding.inflate(LayoutInflater.from(parent.context)))
    }

    override fun onBindViewHolder(holder: CrewViewHolder, position: Int) {
        val crew = getItem(position)
        holder.itemView.setOnClickListener{
            onClickListener.onClick(crew)
        }
        holder.bind(crew)
    }

    companion object DiffCallBack : DiffUtil.ItemCallback<Crew>(){
        override fun areItemsTheSame(oldItem: Crew, newItem: Crew): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Crew, newItem: Crew): Boolean {
            return oldItem.id == newItem.id
        }
    }

    class CrewViewHolder(private var binding: GridViewCrewBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(crew: Crew){
            binding.propertyCrew = crew
            binding.executePendingBindings()
        }
    }

    class OnClickListener(val clickListener: (cast: Crew) -> Unit){
        fun onClick(crew: Crew) = clickListener(crew)
    }
}