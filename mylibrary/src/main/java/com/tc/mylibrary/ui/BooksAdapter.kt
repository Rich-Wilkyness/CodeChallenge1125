package com.tc.mylibrary.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.tc.mylibrary.data.BookDto
import com.tc.mylibrary.databinding.ItemBookBinding

class BooksAdapter(
    private val books: List<BookDto>,
    private val onBookClicked: (BookDto?) -> Unit = {}
): RecyclerView.Adapter<BooksAdapter.BookViewHolder>()  {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookViewHolder(binding, onBookClicked)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(books[position])
    }

    override fun getItemCount(): Int {
        return books.size
    }

    inner class BookViewHolder(
        private val binding: ItemBookBinding,
        private val onBookClicked: (BookDto?) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: BookDto?) {
            binding.apply {

            }
        }
    }
}