package com.example.andromeda

import androidx.recyclerview.widget.RecyclerView
import com.example.andromeda.databinding.ItemCatBinding

class RecyclerViewHolder(
    private val binding: ItemCatBinding
) : RecyclerView.ViewHolder(binding.root) {
    fun onBind(items : User){
        binding.idUser.text = items.id.toString()
        binding.textView.text = items.name
    }
}