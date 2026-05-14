package com.nammaskill.ai.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.nammaskill.ai.databinding.FragmentResumeBinding
import com.nammaskill.ai.viewmodel.ResumeViewModel
import com.nammaskill.ai.utils.AnimationUtils.addClickScaleAnimation
import com.nammaskill.ai.utils.AnimationUtils.fadeIn

class ResumeFragment : Fragment() {
    
    private var _binding: FragmentResumeBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: ResumeViewModel
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResumeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        view.fadeIn()
        
        viewModel = ViewModelProvider(this)[ResumeViewModel::class.java]
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.btnGenerate.isEnabled = !isLoading
        }
        
        viewModel.resumeContent.observe(viewLifecycleOwner) { content ->
            if (content.isNotEmpty()) {
                binding.tvResumeContent.text = content
                binding.cardResume.visibility = View.VISIBLE
                binding.cardResume.fadeIn()
            }
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
                viewModel.clearError()
            }
        }
        
        binding.btnGenerate.setOnClickListener {
            it.addClickScaleAnimation()
            val name = binding.etName.text.toString().trim()
            val education = binding.etEducation.text.toString().trim()
            val skill = binding.etSkill.text.toString().trim()
            
            if (name.isNotEmpty() && education.isNotEmpty() && skill.isNotEmpty()) {
                binding.cardResume.visibility = View.GONE
                viewModel.generateResume(name, education, skill)
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
