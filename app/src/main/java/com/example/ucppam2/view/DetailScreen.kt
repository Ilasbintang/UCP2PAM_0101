package com.example.ucppam2.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucppam2.ui.theme.Indigo
import com.example.ucppam2.ui.theme.IndigoGelap
import com.example.ucppam2.viewmodel.DetailViewModel
import com.example.ucppam2.viewmodel.PenyediaViewModel
import com.example.ucppam2.viewmodel.StatusUiDetail
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navigateBack: () -> Unit,
    navigateToEdit: () -> Unit,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    var tampilDialog by remember { mutableStateOf(false) }

    // Muat ulang setiap kali layar tampil (agar data terbaru setelah edit)
    LaunchedEffect(Unit) { viewModel.loadDetail() }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { TernakTopBar(title = "Detail Hewan", onBack = navigateBack) }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (val status = viewModel.statusUiDetail) {
                is StatusUiDetail.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))

                is StatusUiDetail.Error -> Column(
                    Modifier.align(Alignment.Center).padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    KotakError(status.pesan)
                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = { scope.launch { viewModel.loadDetail() } },
                        shape = RoundedCornerShape(50)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Coba Lagi")
                    }
                }

                is StatusUiDetail.Success -> Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                ) {
                    val item = status.katalog
                    val garis = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)

                    // Header gradien: avatar, nama, jenis
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                            .background(Brush.linearGradient(listOf(IndigoGelap, Indigo)))
                            .padding(horizontal = 24.dp, vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AvatarHuruf(item.nama, 80.dp, terang = true)
                        Spacer(Modifier.height(12.dp))
                        Text(
                            item.nama,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(8.dp))
                        ChipJenis(item.jenis, terang = true)
                    }

                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Kartu harga
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer
                            )
                        ) {
                            Row(
                                Modifier.fillMaxWidth().padding(20.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "HARGA",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Text(
                                    formatRupiah(item.harga),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }

                        // Kartu deskripsi
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            border = garis,
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            Column(Modifier.fillMaxWidth().padding(20.dp)) {
                                Text(
                                    "DESKRIPSI",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    item.deskripsi.ifBlank { "Tidak ada deskripsi" },
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }

                        viewModel.pesanError?.let { errorMsg -> KotakError(errorMsg) }

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Button(
                                onClick = navigateToEdit,
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.weight(1f).height(52.dp)
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Edit")
                            }
                            OutlinedButton(
                                onClick = { tampilDialog = true },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MaterialTheme.colorScheme.error
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
                                modifier = Modifier.weight(1f).height(52.dp)
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Hapus")
                            }
                        }
                    }
                }
            }
        }
    }

    if (tampilDialog) {
        AlertDialog(
            onDismissRequest = { tampilDialog = false },
            shape = RoundedCornerShape(20.dp),
            title = { Text("Hapus data?") },
            text = { Text("Data yang dihapus tidak dapat dikembalikan.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        tampilDialog = false
                        scope.launch { if (viewModel.hapusKatalog()) navigateBack() }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { tampilDialog = false }) { Text("Batal") }
            }
        )
    }
}
