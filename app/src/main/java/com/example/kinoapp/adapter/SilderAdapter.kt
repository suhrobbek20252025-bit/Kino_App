package com.example.kinoapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.kinoapp.databinding.ViewholderSliderBinding
import com.example.kinoapp.model.SilderItems

class SilderAdapter(
    private var silderItem: MutableList<SilderItems>,
    private val viewPager2: ViewPager2
) : RecyclerView.Adapter<SilderAdapter.SilderViewHolder>() {


    private val runnable = Runnable {
        silderItem.addAll(silderItem)
        notifyDataSetChanged()
    }

    inner class SilderViewHolder(
        private val binding: ViewholderSliderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SilderItems) {
            Glide.with(itemView.context)
                .load(item.image)
                .apply(
                    RequestOptions()
                        .transform(CenterCrop(), RoundedCorners(60))
                )
                .into(binding.imgaeSilder)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SilderViewHolder {
        val binding = ViewholderSliderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SilderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SilderViewHolder, position: Int) {
        holder.bind(silderItem[position])

        if (position == silderItem.size - 2) {
            viewPager2.post(runnable)
        }
    }

    override fun getItemCount(): Int = silderItem.size
}
