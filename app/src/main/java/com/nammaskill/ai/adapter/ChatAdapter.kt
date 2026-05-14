package com.nammaskill.ai.adapter

import android.view.Gravity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.nammaskill.ai.R
import com.nammaskill.ai.databinding.ItemChatMessageBinding
import com.nammaskill.ai.utils.TextUtils

class ChatAdapter : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {
    
    private var messages = listOf<Pair<String, Boolean>>()
    
    fun submitList(newMessages: List<Pair<String, Boolean>>) {
        messages = newMessages
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatMessageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(messages[position])
    }
    
    override fun getItemCount(): Int = messages.size
    
    class ChatViewHolder(private val binding: ItemChatMessageBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(message: Pair<String, Boolean>) {
            val (text, isUser) = message
            
            val containerParams = binding.layoutMessageContainer.layoutParams as LinearLayout.LayoutParams
            val bubbleParams = binding.cardMessage.layoutParams as LinearLayout.LayoutParams
            val senderParams = binding.tvSender.layoutParams as LinearLayout.LayoutParams
            val timeParams = binding.tvTimestamp.layoutParams as LinearLayout.LayoutParams
            
            if (isUser) {
                binding.layoutMessageContainer.gravity = Gravity.END
                binding.ivAiAvatar.visibility = android.view.View.GONE
                binding.layoutActions.visibility = android.view.View.GONE
                
                binding.tvMessage.setBackgroundResource(R.drawable.bg_chat_user_modern)
                binding.tvMessage.setTextColor(binding.root.context.getColor(R.color.white))
                binding.cardMessage.setCardBackgroundColor(android.graphics.Color.TRANSPARENT)
                binding.cardMessage.cardElevation = 0f
                
                bubbleParams.gravity = Gravity.END
                senderParams.gravity = Gravity.END
                timeParams.gravity = Gravity.END
                
                binding.tvSender.text = "You"
            } else {
                binding.layoutMessageContainer.gravity = Gravity.START
                binding.ivAiAvatar.visibility = android.view.View.VISIBLE
                binding.layoutActions.visibility = android.view.View.VISIBLE
                
                binding.tvMessage.setBackgroundResource(R.drawable.bg_chat_ai_modern)
                binding.tvMessage.setTextColor(binding.root.context.getColor(R.color.text_primary_dark))
                binding.cardMessage.setCardBackgroundColor(binding.root.context.getColor(R.color.chat_ai_bg))
                binding.cardMessage.cardElevation = 2f
                
                bubbleParams.gravity = Gravity.START
                senderParams.gravity = Gravity.START
                timeParams.gravity = Gravity.START
                
                binding.tvSender.text = binding.root.context.getString(R.string.chatbot)
            }
            
            binding.cardMessage.layoutParams = bubbleParams
            binding.tvSender.layoutParams = senderParams
            binding.tvTimestamp.layoutParams = timeParams
            
            val sdf = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.getDefault())
            binding.tvTimestamp.text = sdf.format(java.util.Date())
            
            val displayChatText = if (!isUser) TextUtils.cleanMarkdown(text) else text
            binding.tvMessage.text = displayChatText
        }
    }
}
