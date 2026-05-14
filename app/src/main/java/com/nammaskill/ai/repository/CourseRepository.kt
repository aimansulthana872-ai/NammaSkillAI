package com.nammaskill.ai.repository

import com.nammaskill.ai.data.Course

class CourseRepository {
    fun getRecommendedCourses(education: String): List<Course> {
        val allCourses = getAllCourses()
        return when {
            education.contains("10th", ignoreCase = true) -> {
                allCourses.filter { it.difficulty == "Beginner" }
            }
            education.contains("12th", ignoreCase = true) -> {
                allCourses.filter { it.difficulty in listOf("Beginner", "Intermediate") }
            }
            education.contains("graduate", ignoreCase = true) || education.contains("degree", ignoreCase = true) -> {
                allCourses.filter { it.difficulty in listOf("Intermediate", "Advanced") }
            }
            else -> allCourses
        }
    }
    
    fun getAllCourses(): List<Course> {
        return listOf(
            // Vocational & Skill-based
            Course(1, "Data Entry & Office Skills", "Master Excel, Word and Data Entry", "1 month", "Beginner", "Office", "https://www.udemy.com/courses/search/?q=data+entry+excel&price=price-free&sort=most-relevant"),
            Course(2, "Basic Welding & Fabrication", "Industrial welding and metal work basics", "3 months", "Beginner", "Technical", "https://www.udemy.com/courses/search/?q=welding+fabrication&price=price-free&sort=most-relevant"),
            Course(3, "Tailoring & Sewing Machine", "Professional sewing and garment making", "2 months", "Beginner", "Vocational", "https://www.udemy.com/courses/search/?q=sewing+machine+tailoring&price=price-free&sort=most-relevant"),
            Course(4, "Clerical & Administrative Skills", "Office management and clerical duties", "2 months", "Beginner", "Office", "https://www.udemy.com/courses/search/?q=clerical+skills+administrative&price=price-free&sort=most-relevant"),
            
            // Engineering & Technical
            Course(5, "Mechanical Engineering Basics", "Core concepts of mechanical engineering", "4 months", "Intermediate", "Engineering", "https://www.udemy.com/courses/search/?q=mechanical+engineering+basics&price=price-free&sort=most-relevant"),
            Course(6, "Civil Engineering Essentials", "Structural design and construction basics", "4 months", "Intermediate", "Engineering", "https://www.udemy.com/courses/search/?q=civil+engineering&price=price-free&sort=most-relevant"),
            
            // IT & Digital
            Course(7, "Python Programming", "Learn Python from basics to advanced", "3 months", "Beginner", "Programming", "https://www.udemy.com/courses/search/?q=python+free&price=price-free&sort=most-relevant"),
            Course(8, "Digital Marketing", "SEO, Social Media, Ads", "2 months", "Beginner", "Marketing", "https://www.udemy.com/courses/search/?q=digital+marketing+free&price=price-free&sort=most-relevant"),
            
            // Mathematics & Analytics
            Course(9, "Practical Mathematics", "Applied math for daily and tech life", "2 months", "Beginner", "Academic", "https://www.udemy.com/courses/search/?q=mathematics&price=price-free&sort=most-relevant"),
            Course(10, "Data Analytics with Excel", "Business analytics using MS Excel", "3 months", "Intermediate", "Data", "https://www.udemy.com/courses/search/?q=excel+data+analytics&price=price-free&sort=most-relevant")
        )
    }
}
