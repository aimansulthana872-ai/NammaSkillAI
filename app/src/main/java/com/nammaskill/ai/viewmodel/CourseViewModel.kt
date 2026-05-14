package com.nammaskill.ai.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nammaskill.ai.data.Course
import com.nammaskill.ai.repository.CourseRepository

class CourseViewModel : ViewModel() {
    private val courseRepository = CourseRepository()
    
    private val _courses = MutableLiveData<List<Course>>()
    val courses: LiveData<List<Course>> = _courses
    
    private val _education = MutableLiveData<String>()
    val education: LiveData<String> = _education
    
    fun recommendCourses(education: String) {
        _education.value = education
        _courses.value = courseRepository.getRecommendedCourses(education)
    }
    
    fun getAllCourses() {
        _courses.value = courseRepository.getAllCourses()
    }
}
