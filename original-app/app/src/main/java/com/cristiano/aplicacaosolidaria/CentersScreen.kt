// CentersScreen.kt

package com.cristiano.aplicacaosolidaria

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// <<< CORREÇÃO AQUI: Adicionando um ID
data class DonationCenter(val id: String, val name: String, val address: String)

val dummyCenters = listOf(
    DonationCenter("centro-esperanca", "Centro Esperança", "Rua das Flores, 123 - Centro"),
    DonationCenter("lar-sao-francisco", "Lar São Francisco", "Av. Paulista, 456 - Bela Vista"),
    // ... adicione IDs para os outros se necessário
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CentersScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDetail: (String) -> Unit // <<< CORREÇÃO AQUI
) {
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Centros de Doação") },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF4A80F0), titleContentColor = Color.White, navigationIconContentColor = Color.White)
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues).padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Buscar centro...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Busca") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(dummyCenters.filter { it.name.contains(searchQuery, ignoreCase = true) }) { center ->
                    CenterListItem(
                        center = center,
                        onClick = { onNavigateToDetail(center.id) } // <<< CORREÇÃO AQUI
                    )
                }
            }
        }
    }
}

@Composable
fun CenterListItem(center: DonationCenter, onClick: () -> Unit) { // <<< CORREÇÃO AQUI
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick), // <<< CORREÇÃO AQUI
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = center.name, fontWeight = FontWeight.Bold)
            Text(text = center.address, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CentersScreenPreview() {
    CentersScreen(onNavigateBack = {}, onNavigateToDetail = {}) // <<< CORREÇÃO AQUI
}