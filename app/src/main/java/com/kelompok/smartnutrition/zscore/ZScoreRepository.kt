package com.kelompok.smartnutrition.zscore

data class ZScoreItem(
    val title: String,
    val zScore: Double,
    val status: String,
    val explanation: String
)

data class ZScoreResult(
    val childName: String,
    val measurementDate: String,
    val waz: ZScoreItem,
    val haz: ZScoreItem,
    val whz: ZScoreItem
)

object ZScoreRepository {

    // SATU-SATUNYA fungsi yang diganti saat backend siap.
    fun getResult(measurementId: Int): ZScoreResult {
        return sampleResult()   // <- nanti diganti panggilan API
    }

    // ===== SEMENTARA: hapus fungsi ini saat API sudah dipakai =====
    private fun sampleResult() = ZScoreResult(
        childName = "Budi (Laki-laki, 24 bulan)",
        measurementDate = "2026-12-05",
        waz = ZScoreItem("BB/U", -2.35, "Berat badan kurang", "Contoh penjelasan"),
        haz = ZScoreItem("TB/U", -1.20, "Normal", "Contoh penjelasan"),
        whz = ZScoreItem("BB/TB", 0.40, "Gizi baik", "Contoh penjelasan")
    )
}