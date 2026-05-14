package com.nammaskill.ai.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nammaskill.ai.data.CareerInsight
import com.nammaskill.ai.databinding.ItemInsightBinding

class InsightsAdapter : RecyclerView.Adapter<InsightsAdapter.InsightViewHolder>() {
    
    private var insights = listOf<CareerInsight>()
    
    fun submitList(newInsights: List<CareerInsight>) {
        insights = newInsights
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InsightViewHolder {
        val binding = ItemInsightBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return InsightViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: InsightViewHolder, position: Int) {
        holder.bind(insights[position])
    }
    
    override fun getItemCount(): Int = insights.size
    
    class InsightViewHolder(private val binding: ItemInsightBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(insight: CareerInsight) {
            binding.tvSkill.text = insight.skill
            binding.tvDemand.text = "${insight.demand}%"
            binding.tvSalary.text = insight.salary
            binding.tvGrowth.text = insight.growth
        }
    }
}
