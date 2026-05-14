package com.nammaskill.ai.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.nammaskill.ai.databinding.FragmentInterviewBinding
import com.nammaskill.ai.viewmodel.InterviewViewModel

class InterviewFragment : Fragment() {
    
    private var _binding: FragmentInterviewBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: InterviewViewModel
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInterviewBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[InterviewViewModel::class.java]
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.btnStart.isEnabled = !isLoading
            binding.btnSubmitAnswer.isEnabled = !isLoading
        }
        
        viewModel.interviewContent.observe(viewLifecycleOwner) { content ->
            if (content.isNotEmpty()) {
                binding.tvInterviewContent.text = content
                binding.layoutInterview.visibility = View.VISIBLE
                binding.cardInitial.visibility = View.GONE
                binding.etAnswer.text?.clear()
            }
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }
        
        binding.btnStart.setOnClickListener {
            val skill = binding.etSkill.text.toString().trim()
            if (skill.isNotEmpty()) {
                viewModel.startInterview(skill)
            } else {
                Toast.makeText(requireContext(), "Please enter a job role", Toast.LENGTH_SHORT).show()
            }
        }
        
        binding.btnSubmitAnswer.setOnClickListener {
            val answer = binding.etAnswer.text.toString().trim()
            if (answer.isNotEmpty()) {
                viewModel.submitAnswer(answer)
            } else {
                Toast.makeText(requireContext(), "Please type your answer", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
