package com.example.ucppam2.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucppam2.modeldata.DetailKatalog
import com.example.ucppam2.viewmodel.EntryViewModel
import com.example.ucppam2.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryScreen(
    navigateBack: () -> Unit,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { TernakTopBar(title = "Tambah Hewan", onBack = navigateBack) }
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "DATA HEWAN",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    FormKatalog(
                        detailKatalog = viewModel.uiStateKatalog.detailKatalog,
                        onValueChange = viewModel::updateUiState
                    )
                }
            }

            viewModel.pesanError?.let { KotakError(it) }

            Button(
                onClick = { scope.launch { if (viewModel.addKatalog()) navigateBack() } },
                enabled = viewModel.uiStateKatalog.isEntryValid,
                shape = RoundedCornerShape(50),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) { Text("Simpan", fontWeight = FontWeight.ExtraBold) }
        }
    }
}

/* Form yang dipakai bersama oleh EntryScreen dan EditScreen */
@Composable
fun FormKatalog(
    detailKatalog: DetailKatalog,
    onValueChange: (DetailKatalog) -> Unit
) {
    val bentuk = RoundedCornerShape(12.dp)

    OutlinedTextField(
        value = detailKatalog.nama,
        onValueChange = { onValueChange(detailKatalog.copy(nama = it)) },
        label = { Text("Nama") },
        singleLine = true,
        shape = bentuk,
        colors = warnaField(),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.jenis,
        onValueChange = { onValueChange(detailKatalog.copy(jenis = it)) },
        label = { Text("Jenis") },
        singleLine = true,
        shape = bentuk,
        colors = warnaField(),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.harga,
        onValueChange = { onValueChange(detailKatalog.copy(harga = it.filter { c -> c.isDigit() })) },
        label = { Text("Harga") },
        prefix = { Text("Rp ") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = bentuk,
        colors = warnaField(),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.deskripsi,
        onValueChange = { onValueChange(detailKatalog.copy(deskripsi = it)) },
        label = { Text("Deskripsi") },
        minLines = 3,
        shape = bentuk,
        colors = warnaField(),
        modifier = Modifier.fillMaxWidth()
    )
}
