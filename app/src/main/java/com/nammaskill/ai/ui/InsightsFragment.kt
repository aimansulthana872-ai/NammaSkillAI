package com.nammaskill.ai.ui

import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.formatter.PercentFormatter
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.nammaskill.ai.R
import com.nammaskill.ai.adapter.InsightsAdapter
import com.nammaskill.ai.data.CareerInsight
import com.nammaskill.ai.databinding.FragmentInsightsBinding
import com.nammaskill.ai.viewmodel.InsightsViewModel

class InsightsFragment : Fragment() {
    
    private var _binding: FragmentInsightsBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: InsightsViewModel
    private lateinit var insightsAdapter: InsightsAdapter
    
    // Premium vibrant palette for neater visualization
    private val chartColors = listOf(
        Color.parseColor("#4F46E5"), // Indigo 600
        Color.parseColor("#06B6D4"), // Cyan 500
        Color.parseColor("#10B981"), // Emerald 500
        Color.parseColor("#F59E0B"), // Amber 500
        Color.parseColor("#EC4899"), // Pink 500
        Color.parseColor("#8B5CF6")  // Violet 500
    )
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInsightsBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = ViewModelProvider(this)[InsightsViewModel::class.java]
        
        insightsAdapter = InsightsAdapter()
        binding.recyclerViewInsights.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = insightsAdapter
        }
        
        viewModel.insights.observe(viewLifecycleOwner) { insights ->
            insightsAdapter.submitList(insights)
            if (insights.isNotEmpty()) {
                setupBarChart(binding.barChart, insights)
                setupPieChart(binding.pieChart, insights)
            }
        }

        binding.btnLanguage.setOnClickListener {
            showLanguageDialog()
        }
    }

    private fun showLanguageDialog() {
        val languages = arrayOf(
            getString(R.string.english),
            getString(R.string.hindi),
            getString(R.string.kannada)
        )
        val languageCodes = arrayOf("en", "hi", "kn")

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.select_language)
            .setItems(languages) { _, which ->
                val appLocale = androidx.core.os.LocaleListCompat.forLanguageTags(languageCodes[which])
                androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(appLocale)
            }
            .show()
    }
    
    private fun setupBarChart(barChart: BarChart, insights: List<CareerInsight>) {
        val entries = insights.mapIndexed { index, insight ->
            BarEntry(index.toFloat(), insight.demand.toFloat())
        }
        
        val dataSet = BarDataSet(entries, "")
        dataSet.colors = chartColors
        dataSet.valueTextColor = Color.parseColor("#374151")
        dataSet.valueTextSize = 11f
        dataSet.setDrawValues(true)
        
        val barData = BarData(dataSet)
        barData.barWidth = 0.5f 
        
        barChart.data = barData
        
        // Premium styling for "neatness"
        barChart.description.isEnabled = false
        barChart.setFitBars(true)
        barChart.animateY(1200)
        barChart.extraBottomOffset = 70f 
        barChart.legend.isEnabled = false
        barChart.setDrawGridBackground(false)
        barChart.setTouchEnabled(true)
        barChart.isScaleXEnabled = true
        barChart.isScaleYEnabled = false
        
        // X-Axis styling
        val labels = insights.map { it.skill }
        val xAxis = barChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.setDrawGridLines(false)
        xAxis.labelRotationAngle = -35f
        xAxis.textSize = 11f
        xAxis.textColor = Color.parseColor("#4B5563")
        xAxis.labelCount = labels.size
        xAxis.setDrawAxisLine(true)
        xAxis.axisLineColor = Color.parseColor("#D1D5DB")
        xAxis.yOffset = 10f
        
        // Y-Axis styling
        barChart.axisLeft.apply {
            setDrawGridLines(true)
            gridColor = Color.parseColor("#F3F4F6")
            axisMinimum = 0f
            axisMaximum = 100f
            textColor = Color.parseColor("#4B5563")
            textSize = 11f
            setDrawAxisLine(false)
            xOffset = 10f
        }
        barChart.axisRight.isEnabled = false
        
        if (insights.size > 4) {
            barChart.setVisibleXRangeMaximum(4f)
        }
        
        barChart.invalidate()
    }
    
    private fun setupPieChart(pieChart: PieChart, insights: List<CareerInsight>) {
        val entries = insights.take(5).map { insight ->
            PieEntry(insight.demand.toFloat(), insight.skill)
        }
        
        val dataSet = PieDataSet(entries, "")
        dataSet.colors = chartColors
        dataSet.sliceSpace = 3f
        dataSet.selectionShift = 5f
        
        // Better value styling - outside the slices for neatness
        dataSet.xValuePosition = PieDataSet.ValuePosition.OUTSIDE_SLICE
        dataSet.yValuePosition = PieDataSet.ValuePosition.OUTSIDE_SLICE
        dataSet.valueLineColor = Color.parseColor("#9CA3AF")
        dataSet.valueLinePart1Length = 0.4f
        dataSet.valueLinePart2Length = 0.4f
        dataSet.valueLineWidth = 1.5f
        dataSet.valueLinePart1OffsetPercentage = 80f
        
        val pieData = PieData(dataSet)
        pieData.setValueFormatter(PercentFormatter(pieChart))
        pieData.setValueTextSize(11f)
        pieData.setValueTextColor(Color.parseColor("#4B5563"))
        
        pieChart.data = pieData
        
        pieChart.apply {
            description.isEnabled = false
            setUsePercentValues(true)
            holeRadius = 75f
            transparentCircleRadius = 80f
            setHoleColor(Color.TRANSPARENT)
            setDrawCenterText(true)
            
            val centerSpannable = SpannableString("Market\nDemand")
            centerSpannable.setSpan(RelativeSizeSpan(1.5f), 0, 6, 0)
            centerSpannable.setSpan(ForegroundColorSpan(Color.parseColor("#4F46E5")), 0, 6, 0)
            centerSpannable.setSpan(RelativeSizeSpan(1.0f), 7, centerSpannable.length, 0)
            centerSpannable.setSpan(ForegroundColorSpan(Color.parseColor("#6B7280")), 7, centerSpannable.length, 0)
            
            centerText = centerSpannable
            setDrawEntryLabels(false)
            animateY(1400, com.github.mikephil.charting.animation.Easing.EaseInOutQuad)
            
            // Extra offsets to accommodate outside labels
            setExtraOffsets(25f, 5f, 25f, 5f)
        }
        
        pieChart.legend.apply {
            isEnabled = true
            verticalAlignment = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.BOTTOM
            horizontalAlignment = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.CENTER
            orientation = com.github.mikephil.charting.components.Legend.LegendOrientation.HORIZONTAL
            setDrawInside(false)
            textSize = 12f
            textColor = Color.parseColor("#4B5563")
            form = com.github.mikephil.charting.components.Legend.LegendForm.CIRCLE
            isWordWrapEnabled = true
            yOffset = 20f
            xOffset = 0f
        }
        
        pieChart.invalidate()
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
