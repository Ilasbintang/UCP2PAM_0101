package com.example.ucppam2.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

/* Komponen tampilan yang dipakai bersama oleh semua layar */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TernakTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    val warna = MaterialTheme.colorScheme
    Column {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    title,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp
                )
            },
            navigationIcon = {
                if (onBack != null) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            },
            actions = actions,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = warna.background,
                titleContentColor = warna.primary,
                navigationIconContentColor = warna.primary,
                actionIconContentColor = warna.primary
            )
        )
        Box(
            Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(warna.outlineVariant)
        )
    }
}

/* Kotak bersudut dengan huruf pertama nama hewan */
@Composable
fun AvatarHuruf(nama: String, ukuran: Dp = 48.dp, terang: Boolean = false) {
    val warna = MaterialTheme.colorScheme
    val latar = if (terang) {
        Brush.linearGradient(listOf(Color.White.copy(alpha = 0.22f), Color.White.copy(alpha = 0.22f)))
    } else {
        Brush.linearGradient(listOf(warna.primary, warna.tertiary))
    }
    Box(
        modifier = Modifier
            .size(ukuran)
            .clip(RoundedCornerShape(ukuran / 3))
            .background(latar),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = nama.firstOrNull()?.uppercase() ?: "?",
            color = if (terang) Color.White else warna.onPrimary,
            fontWeight = FontWeight.Black,
            fontSize = (ukuran.value / 2.2f).sp
        )
    }
}

@Composable
fun ChipJenis(teks: String, terang: Boolean = false) {
    val warna = if (terang) Color.White else MaterialTheme.colorScheme.tertiary
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (terang) Color.White.copy(alpha = 0.16f) else Color.Transparent,
        border = BorderStroke(1.dp, warna.copy(alpha = 0.6f))
    ) {
        Text(
            text = teks,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelMedium,
            color = warna
        )
    }
}

@Composable
fun KotakError(pesan: String, modifier: Modifier = Modifier) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.errorContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = pesan,
            modifier = Modifier.padding(12.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onErrorContainer
        )
    }
}

@Composable
fun warnaField() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = MaterialTheme.colorScheme.surface,
    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
    focusedBorderColor = MaterialTheme.colorScheme.primary,
    unfocusedBorderColor = MaterialTheme.colorScheme.outline
)

fun formatRupiah(harga: Int): String =
    "Rp " + NumberFormat.getNumberInstance(Locale("id", "ID")).format(harga)
