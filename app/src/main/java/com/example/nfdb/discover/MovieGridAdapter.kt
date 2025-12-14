package com.example.nfdb.discover

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nfdb.databinding.GridViewMovieBinding
import com.example.nfdb.network.Movie

class MovieGridAdapter(private val onClickListener: OnClickListener) : ListAdapter<Movie, MovieGridAdapter.MovieViewHolder>(DiffCallBack) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        return MovieViewHolder(GridViewMovieBinding.inflate(LayoutInflater.from(parent.context)))
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = getItem(position)
        holder.itemView.setOnClickListener{
            onClickListener.onClick(movie)
        }
        holder.bind(movie)
    }

    companion object DiffCallBack : DiffUtil.ItemCallback<Movie>(){
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Movie, newItem: Movie): Boolean {
            return oldItem.id == newItem.id
        }
    }

    class MovieViewHolder(private var binding: GridViewMovieBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(movie: Movie){
            binding.property = movie
            binding.executePendingBindings()
        }
    }

    class OnClickListener(val clickListener: (movie:Movie) -> Unit){
        fun onClick(movie: Movie) = clickListener(movie)
    }
}