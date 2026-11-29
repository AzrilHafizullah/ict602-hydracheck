package com.Azril.hydracheck

data class HydrationResult(
    val targetMl: Int,
    val remainingMl: Int,
    val glassesLeft: Int,
    val status: String
)

object HydrationCalculator {

    const val MIN_WEIGHT = 20
    const val MAX_WEIGHT = 200
    const val MAX_INTAKE = 10000
    private const val GLASS_ML = 250

    fun calculate(
        weightKg: Int,
        activity: String,   // "Low", "Moderate", "High"
        isHot: Boolean,
        drunkMl: Int
    ): HydrationResult {
        var target = weightKg * 35

        target += when (activity) {
            "Moderate" -> 350
            "High" -> 700
            else -> 0
        }
        if (isHot) target += 500

        val remaining = (target - drunkMl).coerceAtLeast(0)
        val glasses = (remaining + GLASS_ML - 1) / GLASS_ML   // round up

        val percent = drunkMl * 100 / target
        val status = when {
            percent >= 100 -> "Goal reached"
            percent >= 50 -> "Good progress"
            else -> "Drink more soon"
        }

        return HydrationResult(target, remaining, glasses, status)
    }
}