package com.nammaskill.ai.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.nammaskill.ai.R
import com.nammaskill.ai.utils.AnimationUtils.addClickScaleAnimation
import com.nammaskill.ai.utils.AnimationUtils.fadeIn

class HomeFragment : Fragment() {
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        view.fadeIn()

        view.findViewById<View>(R.id.cardCourses).apply {
            setOnClickListener {
                addClickScaleAnimation(scaleTo = 0.97f)
                findNavController().navigate(R.id.navigation_courses)
            }
        }
        
        view.findViewById<View>(R.id.cardResume).apply {
            setOnClickListener {
                addClickScaleAnimation(scaleTo = 0.97f)
                findNavController().navigate(R.id.navigation_resume)
            }
        }
        
        view.findViewById<View>(R.id.cardInsights).apply {
            setOnClickListener {
                addClickScaleAnimation(scaleTo = 0.97f)
                findNavController().navigate(R.id.navigation_insights)
            }
        }
        
        view.findViewById<View>(R.id.cardInterview).apply {
            setOnClickListener {
                addClickScaleAnimation(scaleTo = 0.97f)
                findNavController().navigate(R.id.navigation_interview)
            }
        }

        view.findViewById<View>(R.id.btnLanguage).apply {
            setOnClickListener {
                addClickScaleAnimation()
                showLanguageDialog()
            }
        }

        view.findViewById<View>(R.id.layoutLinkedIn).apply {
            setOnClickListener {
                addClickScaleAnimation(scaleTo = 0.98f)
                openUrl(getString(R.string.linkedin_url))
            }
        }

        view.findViewById<View>(R.id.layoutEmail).apply {
            setOnClickListener {
                addClickScaleAnimation(scaleTo = 0.98f)
                sendEmail(getString(R.string.contact_email))
            }
        }
    }

    private fun openUrl(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(requireContext(), R.string.could_not_open_link, Toast.LENGTH_SHORT).show()
        }
    }

    private fun sendEmail(email: String) {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$email")
                putExtra(Intent.EXTRA_SUBJECT, "Query regarding NammaSkill AI")
            }
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(requireContext(), R.string.could_not_open_link, Toast.LENGTH_SHORT).show()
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
                val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(languageCodes[which])
                AppCompatDelegate.setApplicationLocales(appLocale)
            }
            .show()
    }
}
