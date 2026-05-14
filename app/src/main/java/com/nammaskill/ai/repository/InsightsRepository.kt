package com.nammaskill.ai.repository

import com.nammaskill.ai.data.CareerInsight

class InsightsRepository {
    fun getCareerInsights(): List<CareerInsight> {
        return listOf(
            CareerInsight("Software Developer", 95, "₹8-25 LPA", "22%"),
            CareerInsight("Data Scientist", 92, "₹10-30 LPA", "35%"),
            CareerInsight("Android Developer", 88, "₹6-20 LPA", "18%"),
            CareerInsight("Web Developer", 85, "₹5-18 LPA", "15%"),
            CareerInsight("UI/UX Designer", 82, "₹6-15 LPA", "20%"),
            CareerInsight("Digital Marketer", 78, "₹4-12 LPA", "25%"),
            CareerInsight("Cloud Engineer", 90, "₹12-35 LPA", "30%"),
            CareerInsight("Cyber Security", 94, "₹10-40 LPA", "28%")
        )
    }
}
