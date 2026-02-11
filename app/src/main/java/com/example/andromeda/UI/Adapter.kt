package com.example.andromeda.UI

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.andromeda.Domain.MyDiffUtilCallback
import com.example.andromeda.Domain.User
import com.example.andromeda.databinding.ItemCatBinding

class Adapter(
    private val onItemClick : (Int) -> Unit
) : RecyclerView.Adapter<RecyclerViewHolder>() {

    private var items: List<User> = emptyList()

    fun updateList(newList : List<User>){
        val diffResult = DiffUtil.calculateDiff(
            MyDiffUtilCallback(
                oldList = items,
                newList = newList
            )
        )
        items = newList
        diffResult.dispatchUpdatesTo(this)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerViewHolder {
        Log.e("Kotik", "create")
        val binding = ItemCatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RecyclerViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: RecyclerViewHolder,
        position: Int
    ) {
        holder.onBind(items[position], onItemClick)
    }

    override fun getItemCount(): Int = items.size
}