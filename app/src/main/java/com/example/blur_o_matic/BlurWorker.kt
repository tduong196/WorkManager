package com.example.blur_o_matic


import android.content.Context
import android.graphics.BitmapFactory
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.blur_o_matic.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class BlurWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        return@withContext try {
            val imageUriString = inputData.getString(Constants.KEY_IMAGE_URI)
            val blurLevel = inputData.getInt(Constants.KEY_BLUR_LEVEL, 1)

            val bitmap = if (imageUriString?.startsWith("http") == true) {
                downloadImage(imageUriString)
            } else {
                BitmapFactory.decodeFile(imageUriString)
            } ?: return@withContext Result.failure()

            val blurredBitmap = blurBitmap(bitmap, applicationContext, blurLevel)
            val outputPath = saveBitmap(applicationContext, blurredBitmap, "blurred_image.png")

            Result.success(workDataOf(Constants.KEY_IMAGE_URI to outputPath))
        } catch (e: Exception) {
            Result.failure()
        }
    }
}