package com.mehmetcemerkan.bpr251_odev2_250053439.veri

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface KitapDao {

    @Query("SELECT * FROM kitaplar ORDER BY ad ASC")
    fun tumKitaplariGetir(): Flow<List<KitapKaydi>>

    @Query("SELECT COUNT(*) FROM kitaplar")
    suspend fun kitapSayisiGetir(): Int

    @Query("SELECT * FROM kitaplar WHERE openLibraryAnahtari = :anahtar LIMIT 1")
    suspend fun openLibraryAnahtariIleBul(anahtar: String): KitapKaydi?

    @Insert
    suspend fun kitapEkle(kitap: KitapKaydi): Long

    @Update
    suspend fun kitapGuncelle(kitap: KitapKaydi)

    @Delete
    suspend fun kitapSil(kitap: KitapKaydi)
}
