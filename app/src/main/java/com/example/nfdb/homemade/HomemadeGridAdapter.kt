package com.example.nfdb.homemade

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nfdb.database.HomemadeMovie
import com.example.nfdb.databinding.GridViewHomemadeBinding

/**
 * The Grid adapter for the list of movie in recycler view
 */
class HomemadeGridAdapter(private val onClickListener: OnClickListener) : ListAdapter<HomemadeMovie, HomemadeGridAdapter.HomemadeViewHolder>(DiffCallBack){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HomemadeViewHolder {
        return HomemadeViewHolder(GridViewHomemadeBinding.inflate(LayoutInflater.from(parent.context)))
    }

    override fun onBindViewHolder(holder: HomemadeViewHolder, position: Int) {
        val homemadeMovie = getItem(position)
        holder.itemView.setOnClickListener {
            onClickListener.onClick(homemadeMovie)
        }
        holder.bind(homemadeMovie)
    }

    companion object DiffCallBack : DiffUtil.ItemCallback<HomemadeMovie>() {
        override fun areItemsTheSame(oldItem: HomemadeMovie, newItem: HomemadeMovie): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: HomemadeMovie, newItem: HomemadeMovie): Boolean {
            return oldItem.id == newItem.id
        }
    }

    /**
     * The view holder for the grid view homemade
     */
    class HomemadeViewHolder(private var binding: GridViewHomemadeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(homemadeMovie: HomemadeMovie) {
            binding.property = homemadeMovie
            binding.executePendingBindings()
        }
    }

    /**
     * Click listener class of recycler view that handles the homemade movie list
     */
    class OnClickListener(val clickListener: (homemadeMovie: HomemadeMovie) -> Unit) {
        fun onClick(homemadeMovie: HomemadeMovie) = clickListener(homemadeMovie)
    }
}