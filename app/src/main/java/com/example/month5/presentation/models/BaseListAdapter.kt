package com.example.month5.presentation.models

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

class BaseListAdapter<T : Any, VB : ViewBinding>(
    private val inflate: (LayoutInflater, ViewGroup, Boolean) -> VB,
    private val areItemsSame: (old: T, new: T) -> Boolean,
    private val areContentsSame: (old: T, new: T) -> Boolean = { old, new -> old == new },
    private val onBind: (binding: VB, item: T, position: Int) -> Unit
) : ListAdapter<T, BaseListAdapter<T, VB>.BaseViewHolder>(
    object : DiffUtil.ItemCallback<T>() {
        override fun areItemsTheSame(oldItem: T, newItem: T): Boolean =
            areItemsSame(oldItem, newItem)

        override fun areContentsTheSame(oldItem: T, newItem: T): Boolean =
            areContentsSame(oldItem, newItem)
    }
) {

    inner class BaseViewHolder(
        val binding: VB
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
        val binding = inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BaseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BaseViewHolder, position: Int) {
        onBind(holder.binding, getItem(position), position)
    }
}