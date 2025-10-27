package com.ika.notesm14.ui.on_board.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ika.notesm14.data.models.OnBoardModel
import com.ika.notesm14.databinding.ItemOnBoardBinding

class OnBoardAdapter(private val onBoardList: List<OnBoardModel>, val onStart: () -> Unit) :
    RecyclerView.Adapter<OnBoardAdapter.OnBoardViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnBoardViewHolder {
        return OnBoardViewHolder(
            ItemOnBoardBinding.inflate(
                LayoutInflater.from(parent.context),
                parent, false,
            )
        )
    }

    override fun onBindViewHolder(
        holder: OnBoardViewHolder,
        position: Int
    ) {
        holder.onBind(onBoardList[position])
    }

    override fun getItemCount(): Int {
        return onBoardList.size
    }

    inner class OnBoardViewHolder(private val binding: ItemOnBoardBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun onBind(onBoard: OnBoardModel) {
            binding.tvTitle.text = onBoard.title
            binding.tvDesc.text = onBoard.desc
            if (adapterPosition == (onBoardList.size - 1)) {
                binding.tvSkip.visibility = View.INVISIBLE
                binding.btnStart.setOnClickListener {
                    onStart()
                }
            } else {
                binding.btnStart.visibility = View.INVISIBLE
                binding.tvSkip.setOnClickListener {
                    onStart()
                }
            }
        }
    }
}