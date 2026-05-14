package com.nammaskill.ai.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nammaskill.ai.data.Course
import com.nammaskill.ai.databinding.ItemCourseBinding

class CourseAdapter(private val onCourseClick: (Course) -> Unit) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {
    
    private var courses = listOf<Course>()
    
    fun submitList(newCourses: List<Course>) {
        courses = newCourses
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemCourseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CourseViewHolder(binding, onCourseClick)
    }
    
    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        holder.bind(courses[position])
    }
    
    override fun getItemCount(): Int = courses.size
    
    class CourseViewHolder(
        private val binding: ItemCourseBinding,
        private val onCourseClick: (Course) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(course: Course) {
            binding.tvCourseName.text = course.name
            binding.tvCourseDescription.text = course.description
            binding.tvDuration.text = "Duration: ${course.duration}"
            binding.tvDifficulty.text = "Level: ${course.difficulty}"
            
            // Set dynamic icon and background color based on category
            val (iconRes, colorRes) = getCategoryStyling(course.name)
            binding.ivCourseIcon.setImageResource(iconRes)
            
            val context = binding.root.context
            val color = context.getColor(colorRes)
            binding.iconContainer.background.setTint(color)
            
            // Tint icon with a darker version of the background or primary
            binding.ivCourseIcon.imageTintList = android.content.res.ColorStateList.valueOf(
                getIconTintColor(colorRes)
            )

            binding.root.setOnClickListener {
                onCourseClick(course)
            }
        }

        private fun getIconTintColor(colorRes: Int): Int {
            val context = binding.root.context
            return when (colorRes) {
                com.nammaskill.ai.R.color.cat_blue -> context.getColor(com.nammaskill.ai.R.color.primary_variant)
                com.nammaskill.ai.R.color.cat_green -> context.getColor(com.nammaskill.ai.R.color.success)
                com.nammaskill.ai.R.color.cat_pink -> context.getColor(com.nammaskill.ai.R.color.error)
                com.nammaskill.ai.R.color.cat_orange -> context.getColor(com.nammaskill.ai.R.color.warning)
                else -> context.getColor(com.nammaskill.ai.R.color.primary)
            }
        }

        private fun getCategoryStyling(title: String): Pair<Int, Int> {
            val lowerTitle = title.lowercase()
            return when {
                lowerTitle.contains("data") || lowerTitle.contains("excel") || 
                lowerTitle.contains("office") || lowerTitle.contains("analytics") -> 
                    com.nammaskill.ai.R.drawable.ic_category_data to com.nammaskill.ai.R.color.cat_blue
                
                lowerTitle.contains("welding") || lowerTitle.contains("fabrication") || 
                lowerTitle.contains("mechanical") || lowerTitle.contains("tools") -> 
                    com.nammaskill.ai.R.drawable.ic_category_tools to com.nammaskill.ai.R.color.cat_green
                
                lowerTitle.contains("tailoring") || lowerTitle.contains("sewing") || 
                lowerTitle.contains("creative") -> 
                    com.nammaskill.ai.R.drawable.ic_category_sewing to com.nammaskill.ai.R.color.cat_pink
                
                lowerTitle.contains("clerical") || lowerTitle.contains("admin") || 
                lowerTitle.contains("document") || lowerTitle.contains("office") -> 
                    com.nammaskill.ai.R.drawable.ic_category_admin to com.nammaskill.ai.R.color.cat_orange
                
                else -> 
                    com.nammaskill.ai.R.drawable.ic_courses to com.nammaskill.ai.R.color.cat_indigo
            }
        }
    }
}
