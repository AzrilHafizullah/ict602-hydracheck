package com.Azril.hydracheck

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class SavedRecord(
    val result: HydrationResult,
    val savedAt: String
)

object ResultStorage {

    private const val PREFS = "hydracheck_prefs"
    private const val KEY_TARGET = "target"
    private const val KEY_REMAINING = "remaining"
    private const val KEY_GLASSES = "glasses"
    private const val KEY_STATUS = "status"
    private const val KEY_TIME = "saved_at"

    fun save(context: Context, result: HydrationResult) {
        val time = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date())
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putInt(KEY_TARGET, result.targetMl)
            .putInt(KEY_REMAINING, result.remainingMl)
            .putInt(KEY_GLASSES, result.glassesLeft)
            .putString(KEY_STATUS, result.status)
            .putString(KEY_TIME, time)
            .apply()
    }

    fun load(context: Context): SavedRecord? {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (!prefs.contains(KEY_TARGET)) return null

        val result = HydrationResult(
            targetMl = prefs.getInt(KEY_TARGET, 0),
            remainingMl = prefs.getInt(KEY_REMAINING, 0),
            glassesLeft = prefs.getInt(KEY_GLASSES, 0),
            status = prefs.getString(KEY_STATUS, "") ?: ""
        )
        return SavedRecord(result, prefs.getString(KEY_TIME, "") ?: "")
    }
}