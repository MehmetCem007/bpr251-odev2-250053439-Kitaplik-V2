package com.mehmetcemerkan.bpr251_odev2_250053439.bilesenler

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mehmetcemerkan.bpr251_odev2_250053439.R
import com.mehmetcemerkan.bpr251_odev2_250053439.veri.KitapKaydi

@Composable
fun KitapKarti(
    kitap: KitapKaydi,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = kitap.ad,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = kitap.tur,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = kitap.yazar,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            val durumMetni = when {
                kitap.okunanSayfa == 0 -> stringResource(R.string.henuz_baslanmadi)
                kitap.okunanSayfa == kitap.sayfaSayisi -> {
                    val okundu = stringResource(R.string.okundu_durumu)
                    val yildizlar = kitap.puan?.let { p -> " " + "★".repeat(p) } ?: ""
                    "$okundu$yildizlar"
                }
                else -> {
                    val yuzde = if (kitap.sayfaSayisi > 0) (kitap.okunanSayfa * 100) / kitap.sayfaSayisi else 0
                    stringResource(R.string.sayfa_durumu, kitap.okunanSayfa, kitap.sayfaSayisi, yuzde)
                }
            }

            Text(
                text = durumMetni,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KitapKartiPreview() {
    MaterialTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            KitapKarti(
                kitap = KitapKaydi(1, "1984", "George Orwell", "Bilim Kurgu", 350, 120, null),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(8.dp))
            KitapKarti(
                kitap = KitapKaydi(2, "Küçük Prens", "Antoine de Saint-Exupéry", "Roman", 96, 96, 5),
                onClick = {}
            )
        }
    }
}
