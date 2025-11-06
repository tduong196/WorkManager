package com.example.blur_o_matic


import android.content.Context
import androidx.work.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

interface BlurRepository {
    val outputWorkInfo: Flow<WorkInfo?>
    fun applyBlur(blurLevel: Int)
    fun cancelWork()
}

class WorkManagerBlurRepository(context: Context) : BlurRepository {
    private val workManager = WorkManager.getInstance(context)
    private var workId: UUID? = null

    override val outputWorkInfo: Flow<WorkInfo?> = workManager
        .getWorkInfosFlow(WorkQuery.Builder.fromUniqueWorkNames(listOf("blur_work")).build())
        .map { it.firstOrNull() }

    override fun applyBlur(blurLevel: Int) {
        val blurRequest = OneTimeWorkRequestBuilder<BlurWorker>()
            .setInputData(workDataOf(
                Constants.KEY_IMAGE_URI to Constants.IMAGE_URI,
                Constants.KEY_BLUR_LEVEL to blurLevel
            ))
            .build()

        workManager.enqueueUniqueWork(
            "blur_work",
            ExistingWorkPolicy.REPLACE,
            blurRequest
        )
        workId = blurRequest.id
    }

    override fun cancelWork() {
        workManager.cancelUniqueWork("blur_work")
    }
}