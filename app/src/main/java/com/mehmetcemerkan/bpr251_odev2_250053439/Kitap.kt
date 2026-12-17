package com.mehmetcemerkan.bpr251_odev2_250053439

data class Kitap(
    val id: Int,
    val ad: String,
    val yazar: String,
    val tur: String,
    val sayfaSayisi: Int,
    val okunanSayfa: Int = 0,
    val puan: Int? = null
) {
    val okunduMu: Boolean
        get() = okunanSayfa == sayfaSayisi
}
