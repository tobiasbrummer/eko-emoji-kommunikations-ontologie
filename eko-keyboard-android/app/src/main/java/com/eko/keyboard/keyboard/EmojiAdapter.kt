package com.eko.keyboard.keyboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.eko.keyboard.R
import com.eko.keyboard.core.EkoSymbol

/**
 * Adapter for the emoji grid in the keyboard
 */
class EmojiAdapter(
    private val onEmojiClick: (EkoSymbol) -> Unit,
    private val onEmojiLongClick: (EkoSymbol) -> Boolean
) : RecyclerView.Adapter<EmojiAdapter.EmojiViewHolder>() {

    private var symbols: List<EkoSymbol> = emptyList()

    fun updateSymbols(newSymbols: List<EkoSymbol>) {
        symbols = newSymbols
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmojiViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_emoji, parent, false)
        return EmojiViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmojiViewHolder, position: Int) {
        val symbol = symbols[position]
        holder.bind(symbol)
    }

    override fun getItemCount(): Int = symbols.size

    inner class EmojiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val emojiText: TextView = itemView.findViewById(R.id.emojiText)
        private val meaningText: TextView = itemView.findViewById(R.id.meaningText)

        fun bind(symbol: EkoSymbol) {
            emojiText.text = symbol.emoji
            meaningText.text = symbol.meaningChild

            itemView.setOnClickListener {
                onEmojiClick(symbol)
            }

            itemView.setOnLongClickListener {
                onEmojiLongClick(symbol)
            }
        }
    }
}
