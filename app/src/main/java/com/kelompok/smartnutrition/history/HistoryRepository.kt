package com.kelompok.smartnutrition.history

data class HistoryItem(
    val date: String,
    val ageMonths: Int,
    val weightKg: Double,
    val heightCm: Double,
    val waz: Double,
    val haz: Double,
    val whz: Double,
    val status: String
)

object HistoryRepository {

    // SATU-SATUNYA fungsi yang diganti saat backend siap.
    fun getHistory(childId: Int): List<HistoryItem> {
        return sampleHistory()   // <- nanti diganti panggilan API
    }

    // ===== SEMENTARA: hapus fungsi ini saat API sudah dipakai =====
    // Angka hanya contoh tampilan, BUKAN hasil hitung WHO.
    private fun sampleHistory() = listOf(
        HistoryItem("2026-06-05", 18, 9.8, 80.0, -1.5, -1.2, -0.5, "Contoh"),
        HistoryItem("2026-08-05", 20, 10.3, 82.5, -1.3, -1.1, -0.3, "Contoh"),
        HistoryItem("2026-10-05", 22, 10.9, 84.8, -1.1, -1.0, -0.1, "Contoh"),
        HistoryItem("2026-12-05", 24, 11.5, 87.0, -0.9, -0.9, 0.2, "Contoh")
    )
}