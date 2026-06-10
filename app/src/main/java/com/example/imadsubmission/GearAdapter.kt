package com.example.imadsubmission

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.imadsubmission.databinding.ItemGearCardBinding

class GearAdapter : ListAdapter<GearItem, GearAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemGearCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemGearCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: GearItem) {
            binding.itemName.text = item.name
            binding.itemCategory.text = item.category
            binding.itemComment.text = item.comment
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<GearItem>() {
        override fun areItemsTheSame(oldItem: GearItem, newItem: GearItem): Boolean {
            return oldItem.name == newItem.name && oldItem.category == newItem.category
        }

        override fun areContentsTheSame(oldItem: GearItem, newItem: GearItem): Boolean {
            return oldItem == newItem
        }
    }
}
