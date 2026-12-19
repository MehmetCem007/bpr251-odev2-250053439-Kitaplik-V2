package com.mehmetcemerkan.bpr251_odev2_250053439.veri

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver

@Database(entities = [KitapKaydi::class], version = 1, exportSchema = false)
abstract class KitaplikVeritabani : RoomDatabase() {
    abstract fun kitapDao(): KitapDao
}

object KitaplikVeritabaniNesnesi {
    @Volatile
    private var INSTANCE: KitaplikVeritabani? = null

    fun veritabaniGetir(context: Context): KitaplikVeritabani {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                KitaplikVeritabani::class.java,
                "kitaplik_veritabani.db"
            )
            .setDriver(AndroidSQLiteDriver())
            .build()
            INSTANCE = instance
            instance
        }
    }
}
