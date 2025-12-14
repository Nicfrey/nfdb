package com.example.nfdb.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nfdb.databinding.GridViewActorBinding
import com.example.nfdb.network.detail.Cast

class ActorGridAdapter(private val onClickListener: OnClickListener) :
    ListAdapter<Cast, ActorGridAdapter.CastViewHolder>(DiffCallBack) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CastViewHolder {
        return CastViewHolder(GridViewActorBinding.inflate(LayoutInflater.from(parent.context)))
    }

    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        val cast = getItem(position)
        holder.itemView.setOnClickListener {
            onClickListener.onClick(cast)
        }
        holder.bind(cast)
    }

    companion object DiffCallBack : DiffUtil.ItemCallback<Cast>() {
        override fun areItemsTheSame(oldItem: Cast, newItem: Cast): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Cast, newItem: Cast): Boolean {
            return oldItem.id == newItem.id
        }
    }

    class CastViewHolder(private var binding: GridViewActorBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(cast: Cast) {
            binding.property = cast
            binding.executePendingBindings()
        }
    }

    class OnClickListener(val clickListener: (cast: Cast) -> Unit) {
        fun onClick(cast: Cast) = clickListener(cast)
    }
}