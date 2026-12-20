package com.mehmetcemerkan.bpr251_odev2_250053439.ag

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AramaYaniti(
    @SerialName("docs") val sonuclar: List<KitapSonucu> = emptyList()
)

@Serializable
data class KitapSonucu(
    @SerialName("key") val anahtar: String,
    @SerialName("title") val ad: String,
    @SerialName("author_name") val yazarlar: List<String>? = null,
    @SerialName("first_publish_year") val ilkYayinYili: Int? = null
) {
    val yazarMetni: String
        get() = yazarlar?.joinToString(", ") ?: "Yazar bilinmiyor"

    val yilMetni: String
        get() = ilkYayinYili?.toString() ?: "Yıl bilinmiyor"
}
