package com.Azril.hydracheck

import android.content.Context
import android.content.Intent

object ShareHelper {

    fun shareResult(context: Context, result: HydrationResult) {
        val text = "My hydration goal today: ${result.targetMl} ml. " +
                "Remaining: ${result.remainingMl} ml (${result.glassesLeft} glasses). " +
                "Status: ${result.status}. #HydraCheck"

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Share your result"))
    }
}