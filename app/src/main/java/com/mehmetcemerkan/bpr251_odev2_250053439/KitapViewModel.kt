package com.mehmetcemerkan.bpr251_odev2_250053439

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class KitapViewModel : ViewModel() {

    val kitaplar = mutableStateListOf<Kitap>()
    var seciliTur by mutableStateOf("Tümü")
        private set

    private var sonrakiId = 9

    init {
        // En az 8 kitap, en az 3 tür; 3 başlanmamış, 3 yarım, 2 bitmiş ve puanlı
        kitaplar.addAll(
            listOf(
                Kitap(1, "Nutuk", "Mustafa Kemal Atatürk", "Tarih", 600, 0, null),
                Kitap(2, "Suç ve Ceza", "Dostoyevski", "Roman", 705, 0, null),
                Kitap(3, "1984", "George Orwell", "Bilim Kurgu", 350, 120, null),
                Kitap(4, "Devlet", "Platon", "Felsefe", 400, 250, null),
                Kitap(5, "Küçük Prens", "Antoine de Saint-Exupéry", "Roman", 96, 96, 5),
                Kitap(6, "Dönüşüm", "Franz Kafka", "Roman", 100, 100, 4),
                Kitap(7, "Fahrenheit 451", "Ray Bradbury", "Bilim Kurgu", 208, 100, null),
                Kitap(8, "Savaş ve Barış", "Lev Tolstoy", "Roman", 1225, 0, null)
            )
        )
    }

    fun turSec(tur: String) {
        seciliTur = tur
    }

    fun kitapBul(id: Int): Kitap? {
        return kitaplar.find { it.id == id }
    }

    fun kitapEkle(ad: String, yazar: String, tur: String, sayfaSayisi: Int): Int {
        val yeniId = sonrakiId++
        val yeniKitap = Kitap(
            id = yeniId,
            ad = ad,
            yazar = yazar,
            tur = tur,
            sayfaSayisi = sayfaSayisi,
            okunanSayfa = 0,
            puan = null
        )
        kitaplar.add(yeniKitap)
        return yeniId
    }

    fun okunanSayfaGuncelle(id: Int, yeniOkunan: Int) {
        val sira = kitaplar.indexOfFirst { it.id == id }
        if (sira != -1) {
            val eski = kitaplar[sira]
            val okunduMuYeni = yeniOkunan == eski.sayfaSayisi
            val yeniPuan = if (okunduMuYeni) eski.puan else null
            kitaplar[sira] = eski.copy(
                okunanSayfa = yeniOkunan,
                puan = yeniPuan
            )
        }
    }

    fun puanVer(id: Int, puan: Int) {
        val sira = kitaplar.indexOfFirst { it.id == id }
        if (sira != -1) {
            val eski = kitaplar[sira]
            if (eski.okunanSayfa == eski.sayfaSayisi) {
                kitaplar[sira] = eski.copy(puan = puan)
            }
        }
    }

    fun kitapSil(id: Int) {
        kitaplar.removeAll { it.id == id }
    }
}
