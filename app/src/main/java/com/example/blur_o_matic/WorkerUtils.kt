package com.example.blur_o_matic


import android.content.Context
import android.graphics.*
import java.io.File
import java.io.FileOutputStream
import java.net.URL

// Blur bitmap bằng StackBlur (không dùng RenderScript)
fun blurBitmap(bitmap: Bitmap, context: Context, level: Int): Bitmap {
    val radius = when(level) {
        1 -> 10f
        2 -> 20f
        else -> 25f
    }

    val paint = Paint().apply {
        isAntiAlias = true
        maskFilter = BlurMaskFilter(radius, BlurMaskFilter.Blur.NORMAL)
    }

    val output = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(output)
    canvas.drawBitmap(bitmap, 0f, 0f, paint)

    return output
}

fun downloadImage(url: String): Bitmap? {
    return try {
        BitmapFactory.decodeStream(URL(url).openStream())
    } catch (e: Exception) {
        null
    }
}

fun saveBitmap(context: Context, bitmap: Bitmap, filename: String): String {
    val file = File(context.filesDir, filename)
    FileOutputStream(file).use {
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
    }
    return file.absolutePath
}