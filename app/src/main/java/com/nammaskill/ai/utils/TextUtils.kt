package com.nammaskill.ai.utils

object TextUtils {
    /**
     * Cleans markdown symbols and other artifacts from AI responses.
     */
    fun cleanMarkdown(text: String): String {
        return text
            .replace(Regex("\\*\\*(.*?)\\*\\*"), "$1") // Remove bold **
            .replace("*", "")                          // Remove remaining *
            .replace(Regex("#{1,6}\\s?"), "")          // Remove headers #, ##, etc.
            .replace("```", "")                        // Remove code blocks
            .replace("`", "")                          // Remove inline code
            .trim()
    }
}
