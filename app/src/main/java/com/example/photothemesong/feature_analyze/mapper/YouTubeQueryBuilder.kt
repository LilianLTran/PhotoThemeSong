package com.example.photothemesong.feature_analyze.mapper

import android.net.Uri
import com.example.photothemesong.model.Mood

object YouTubeQueryBuilder {

    fun buildQuery(mood: Mood, labels: List<String>): String {
        val moodPhrase = when (mood) {
            Mood.HAPPY -> "happy upbeat music"
            Mood.CHILL -> "chill lofi music"
            Mood.ENERGETIC -> "energetic hype music"
            Mood.ROMANTIC -> "romantic love songs"
            Mood.SAD -> "sad emotional songs"
        }

        val topHints = labels.take(2).joinToString(" ")
        return listOf(moodPhrase, topHints).filter { it.isNotBlank() }.joinToString(" ").trim()
    }

    fun buildYouTubeSearchUrl(query: String): String {
        val encoded = Uri.encode(query)
        return "https://www.youtube.com/results?search_query=$encoded"
    }
}