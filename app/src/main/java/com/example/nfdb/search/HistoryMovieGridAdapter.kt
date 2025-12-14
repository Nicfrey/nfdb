package com.example.nfdb.search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nfdb.database.HistorySearchMovie
import com.example.nfdb.databinding.GridViewHistoryMovieBinding

class HistoryMovieGridAdapter(private val onClickListener: OnClickListener) : ListAdapter<HistorySearchMovie, HistoryMovieGridAdapter.HistoryMovieViewHolder>(DiffCallBack) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HistoryMovieViewHolder {
        return HistoryMovieViewHolder(
            GridViewHistoryMovieBinding.inflate(
                LayoutInflater.from(
                    parent.context
                )
            )
        )
    }

    override fun onBindViewHolder(
        holder: HistoryMovieViewHolder,
        position: Int
    ) {
        val person = getItem(position)
        holder.itemView.setOnClickListener {
            onClickListener.onClick(person)
        }
        holder.bind(person)
    }

    companion object DiffCallBack : DiffUtil.ItemCallback<HistorySearchMovie>() {
        override fun areItemsTheSame(
            oldItem: HistorySearchMovie,
            newItem: HistorySearchMovie
        ): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(
            oldItem: HistorySearchMovie,
            newItem: HistorySearchMovie
        ): Boolean {
            return oldItem.id == newItem.id
        }
    }

    class HistoryMovieViewHolder(private var binding: GridViewHistoryMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: HistorySearchMovie) {
            binding.property = movie
            binding.executePendingBindings()
        }
    }

    class OnClickListener(val clickListener: (movie: HistorySearchMovie) -> Unit) {
        fun onClick(movie: HistorySearchMovie) = clickListener(movie)
    }
}