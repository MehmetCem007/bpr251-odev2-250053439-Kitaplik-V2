package com.mehmetcemerkan.bpr251_odev2_250053439.veri

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kitaplar")
data class KitapKaydi(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val ad: String,
    val yazar: String,
    val tur: String,
    val sayfaSayisi: Int,
    val okunanSayfa: Int = 0,
    val puan: Int? = null,
    val openLibraryAnahtari: String? = null
) {
    val okunduMu: Boolean
        get() = sayfaSayisi > 0 && okunanSayfa == sayfaSayisi
}
