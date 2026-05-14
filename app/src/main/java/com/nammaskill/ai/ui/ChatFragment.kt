package com.nammaskill.ai.ui

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaskill.ai.adapter.ChatAdapter
import com.nammaskill.ai.databinding.FragmentChatBinding
import com.nammaskill.ai.viewmodel.ChatViewModel
import com.nammaskill.ai.utils.AnimationUtils.addClickScaleAnimation
import com.nammaskill.ai.utils.AnimationUtils.fadeIn

class ChatFragment : Fragment() {
    
    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: ChatViewModel
    private lateinit var chatAdapter: ChatAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        view.fadeIn()
        startIconPulseAnimation()
        
        viewModel = ViewModelProvider(this)[ChatViewModel::class.java]
        
        chatAdapter = ChatAdapter()
        binding.recyclerViewChat.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = chatAdapter
        }
        
        viewModel.messages.observe(viewLifecycleOwner) { messages ->
            chatAdapter.submitList(messages)
            binding.recyclerViewChat.scrollToPosition(messages.size - 1)
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.fabSend.isEnabled = !isLoading
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }
        
        binding.fabSend.setOnClickListener {
            it.addClickScaleAnimation()
            val message = binding.etMessage.text.toString().trim()
            if (message.isNotEmpty()) {
                if (message.equals("zaimi", ignoreCase = true)) {
                    binding.etMessage.text?.clear()
                    startActivity(Intent(requireContext(), HiddenActivity::class.java))
                } else {
                    viewModel.sendMessage(message)
                    binding.etMessage.text?.clear()
                }
            }
        }
    }
    
    private fun startIconPulseAnimation() {
        ObjectAnimator.ofFloat(binding.cvRobotIconContainer, View.ALPHA, 0.8f, 1.0f).apply {
            duration = 1200
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
