package com.kelompok.smartnutrition.food

data class FoodItem(
    val name: String,
    val category: String,
    val servingSize: String,
    val calories: Double?,      // null jika data tidak tersedia
    val protein: Double?,       // null jika data tidak tersedia
    val isEstimate: Boolean,    // true = nilai perkiraan, bukan data pasti
    val note: String
)

object FoodRepository {

    // SATU-SATUNYA fungsi yang diganti saat backend siap.
    // Nanti: panggil API /foods dan /food recommendation,
    // lalu ubah respons menjadi List<FoodItem>.
    fun getRecommendations(status: String): List<FoodItem> {
        return sampleFoods()   // <- nanti diganti panggilan API
    }

    // ===== SEMENTARA: hapus fungsi ini saat API sudah dipakai =====
    // Angka di bawah HANYA contoh tampilan, BUKAN data gizi resmi.
    // Data asli diambil dari tabel foods di database (mis. TKPI Kemenkes).
    private fun sampleFoods() = listOf(
        FoodItem("Contoh makanan A", "Protein hewani", "1 porsi", 100.0, 10.0, false, "Contoh data database"),
        FoodItem("Contoh makanan B", "Karbohidrat", "1 porsi", 150.0, 3.0, false, "Contoh data database"),
        FoodItem("Contoh makanan C", "Sayuran", "1 porsi", null, null, true, "Tidak ada di database, diperkirakan dari makanan sejenis")
    )
}