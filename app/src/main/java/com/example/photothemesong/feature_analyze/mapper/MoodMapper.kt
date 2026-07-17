package com.example.photothemesong.feature_analyze.mapper
import com.example.photothemesong.model.Mood

object MoodMapper {

    fun fromLabels(labels: List<String>): Mood {
        val l = labels.map { it.lowercase() }

        fun hasAny(vararg keywords: String) = keywords.any { k -> l.any { it.contains(k) } }

        return when {
            hasAny("party", "club", "concert", "dance", "stage") -> Mood.ENERGETIC
            hasAny("night", "city", "street", "neon") -> Mood.ENERGETIC
            hasAny("beach", "sunset", "ocean", "sea", "sky") -> Mood.CHILL
            hasAny("mountain", "forest", "nature", "lake") -> Mood.CHILL
            hasAny("couple", "wedding", "love", "rose") -> Mood.ROMANTIC
            hasAny("rain", "storm", "alone", "broken") -> Mood.SAD
            else -> Mood.HAPPY
        }
    }
}