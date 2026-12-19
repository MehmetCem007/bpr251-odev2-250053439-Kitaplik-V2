package com.mehmetcemerkan.bpr251_odev2_250053439.ag

sealed interface AramaDurumu {
    data object Bekliyor : AramaDurumu
    data object Yukleniyor : AramaDurumu
    data class Basarili(val sonuclar: List<KitapSonucu>) : AramaDurumu
    data class Hata(val mesaj: String) : AramaDurumu
}
