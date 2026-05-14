package com.nammaskill.ai.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammaskill.ai.adapter.CourseAdapter
import com.nammaskill.ai.databinding.FragmentCoursesBinding
import com.nammaskill.ai.viewmodel.CourseViewModel

class CoursesFragment : Fragment() {
    
    private var _binding: FragmentCoursesBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: CourseViewModel
    private lateinit var courseAdapter: CourseAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCoursesBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[CourseViewModel::class.java]
        
        courseAdapter = CourseAdapter { course ->
            try {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(course.courseUrl))
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Could not open link", Toast.LENGTH_SHORT).show()
            }
        }

        binding.recyclerViewCourses.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = courseAdapter
        }
        
        viewModel.courses.observe(viewLifecycleOwner) { courses ->
            courseAdapter.submitList(courses)
        }
        
        binding.btnRecommend.setOnClickListener {
            val education = binding.etEducation.text.toString().trim()
            if (education.isNotEmpty()) {
                viewModel.recommendCourses(education)
            } else {
                Toast.makeText(requireContext(), "Please enter your education", Toast.LENGTH_SHORT).show()
            }
        }
        
        // Load all courses initially
        viewModel.getAllCourses()
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
