// DonationScreen.kt

package com.cristiano.aplicacaosolidaria

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


data class DetailedDonationCenter(
    val id: String, // <<< CORREÇÃO AQUI
    val name: String,
    val address: String,
    val hours: String,
    val distance: String,
    val acceptedItems: List<String>,
    val rating: Float? = null,
    val isUrgent: Boolean = false
)

val detailedDummyCenters = listOf(
    DetailedDonationCenter("centro-esperanca", "Centro Esperança", "Rua das Flores, 123 - Centro", "08:00 - 18:00", "0.8 km", listOf("Roupas", "Alimentos", "Brinquedos"), isUrgent = true),
    DetailedDonationCenter("lar-sao-francisco", "Lar São Francisco", "Av. Paulista, 456 - Bela Vista", "09:00 - 17:00", "1.2 km", listOf("Roupas", "Calçados", "Livros"), rating = 4.6f),
    // ... adicione IDs para os outros se necessário
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonationScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDetail: (String) -> Unit // <<< CORREÇÃO AQUI
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Todos") }
    val filters = listOf("Todos", "Próximos", "Urgente", "Aberto")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = { IconButton(onClick = onNavigateBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar") } }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues).padding(horizontal = 16.dp)) {
            Text(text = "Centros de Doação", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Text(text = "Encontre locais próximos para suas doações", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Buscar centros...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Busca") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                filters.forEach { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        label = { Text(filter) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(detailedDummyCenters) { center ->
                    DetailedCenterCard(
                        center = center,
                        onClick = { onNavigateToDetail(center.id) } // <<< CORREÇÃO AQUI
                    )
                }
            }
        }
    }
}

@Composable
fun DetailedCenterCard(center: DetailedDonationCenter, onClick: () -> Unit) { // <<< CORREÇÃO AQUI
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick), // <<< CORREÇÃO AQUI
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = center.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                }
                Column(horizontalAlignment = Alignment.End) {
                    if (center.isUrgent) {
                        Card(shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = Color.Red)) {
                            Text("Urgente", color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontSize = 12.sp)
                        }
                    } else if (center.rating != null) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Star, contentDescription = "Avaliação", tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = center.rating.toString(), fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = center.distance, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            InfoRow(icon = Icons.Default.LocationOn, text = center.address)
            InfoRow(icon = Icons.Default.Schedule, text = center.hours)
            Spacer(modifier = Modifier.height(12.dp))
            Text("Aceita:", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                center.acceptedItems.forEach { item ->
                    Card(shape = RoundedCornerShape(8.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                        Text(text = item, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun InfoRow(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
    }
}

@Preview(showBackground = true)
@Composable
fun DonationScreenPreview() {
    DonationScreen(onNavigateBack = {}, onNavigateToDetail = {}) // <<< CORREÇÃO AQUI
}