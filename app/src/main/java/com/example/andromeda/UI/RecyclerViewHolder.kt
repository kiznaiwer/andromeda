package com.example.andromeda.UI

import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.andromeda.Domain.User
import com.example.andromeda.databinding.ItemCatBinding

class RecyclerViewHolder(
    private val binding: ItemCatBinding,
) : RecyclerView.ViewHolder(binding.root) {
    fun onBind(items : User, onClick: (Int) -> Unit){
        binding.idUser.text = items.id.toString()
        binding.textView.text = items.name
        binding.checkBox.isChecked = items.isChecked
        binding.checkBox.setOnClickListener {
            onClick(items.id)
        }
    }
}