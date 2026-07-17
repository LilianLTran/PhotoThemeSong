package com.example.photothemesong.feature_analyze.data

import android.content.Context
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.label.ImageLabeling
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import kotlinx.coroutines.tasks.await

class MlKitImageLabeler {

    private val labeler = ImageLabeling.getClient(
        ImageLabelerOptions.DEFAULT_OPTIONS
    )

    suspend fun labelImage(context: Context, uri: Uri): List<String> {
        val image = InputImage.fromFilePath(context, uri)
        val labels = labeler.process(image).await()
        return labels.map { it.text }
    }
}