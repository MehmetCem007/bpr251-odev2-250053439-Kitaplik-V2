package com.mehmetcemerkan.bpr251_odev2_250053439.bilesenler

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PuanSecici(
    seciliPuan: Int?,
    etkin: Boolean,
    onPuanSecildi: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 1..5) {
            val secili = seciliPuan != null && i <= seciliPuan
            IconButton(
                onClick = { onPuanSecildi(i) },
                enabled = etkin
            ) {
                Text(
                    text = if (secili) "★" else "☆",
                    fontSize = 24.sp,
                    color = if (etkin) {
                        if (secili) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outline
                    } else {
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.38f)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PuanSeciciEtkinPreview() {
    MaterialTheme {
        PuanSecici(
            seciliPuan = 4,
            etkin = true,
            onPuanSecildi = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PuanSeciciPasifPreview() {
    MaterialTheme {
        PuanSecici(
            seciliPuan = null,
            etkin = false,
            onPuanSecildi = {}
        )
    }
}
