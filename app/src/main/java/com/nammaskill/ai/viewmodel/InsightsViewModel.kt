package com.nammaskill.ai.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.nammaskill.ai.data.CareerInsight
import com.nammaskill.ai.repository.InsightsRepository

class InsightsViewModel : ViewModel() {
    private val insightsRepository = InsightsRepository()
    
    private val _insights = MutableLiveData<List<CareerInsight>>()
    val insights: LiveData<List<CareerInsight>> = _insights
    
    init {
        loadInsights()
    }
    
    private fun loadInsights() {
        _insights.value = insightsRepository.getCareerInsights()
    }
}
