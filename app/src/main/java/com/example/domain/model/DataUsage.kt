package com.example.domain.model

data class DataUsage(
    val period: String = "This Month",
    val totalUsedGB: Double = 2.45,
    val downloadGB: Double = 1.35,
    val uploadGB: Double = 1.10,
    val dailyPoints: List<DailyUsagePoint> = listOf(
        DailyUsagePoint("11/05", 0.15f),
        DailyUsagePoint("12/05", 0.35f),
        DailyUsagePoint("13/05", 0.70f),
        DailyUsagePoint("14/05", 0.45f),
        DailyUsagePoint("15/05", 0.90f),
        DailyUsagePoint("16/05", 0.60f),
        DailyUsagePoint("17/05", 0.85f),
        DailyUsagePoint("18/05", 0.40f)
    )
) {
    val totalFormatted: String get() = String.format("%.2f GB", totalUsedGB)
    val downloadFormatted: String get() = String.format("%.2f GB", downloadGB)
    val uploadFormatted: String get() = String.format("%.2f GB", uploadGB)
}

data class DailyUsagePoint(
    val label: String,
    val valueRatio: Float // 0.0 to 1.0
)
