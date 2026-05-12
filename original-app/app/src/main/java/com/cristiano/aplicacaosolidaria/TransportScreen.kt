// TransportScreen.kt

package com.cristiano.aplicacaosolidaria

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Modelos de dados para esta tela
data class TransportItem(val name: String, val icon: ImageVector)
data class TransportRecord(
    val id: String,
    val title: String,
    val date: String,
    val status: String,
    val items: List<TransportItem>,
    val deliveryForecast: String,
    val isHistory: Boolean = false
)

// Dados de exemplo
val dummyTransportRecords = listOf(
    TransportRecord("1", "Lar São Francisco", "19/01/2024", "Em transporte", listOf(TransportItem("Alimentos não perecíveis", Icons.Default.Inventory2), TransportItem("Produtos de limpeza", Icons.Default.Inventory2)), "Previsão de entrega: Hoje, 16:00"),
    TransportRecord("2", "Casa da Solidariedade", "21/01/2024", "Aguardando coleta", listOf(TransportItem("Livros infantis", Icons.Default.Inventory2), TransportItem("Brinquedos", Icons.Default.Inventory2)), "Previsão de entrega: Amanhã, 14:00")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransportScreen(onNavigateBack: () -> Unit) {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Ativas", "Histórico")

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Transportes", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Gerencie coletas e entregas", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))

        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(selected = selectedTabIndex == index, onClick = { selectedTabIndex = index }, text = { Text(title) })
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(dummyTransportRecords) { record ->
                TransportRecordCard(record = record)
            }
        }
    }
}

@Composable
fun TransportRecordCard(record: TransportRecord) {
    val statusColor = if (record.status == "Aguardando coleta") Color(0xFFFBC02D) else MaterialTheme.colorScheme.primary
    val statusContainerColor = if (record.status == "Aguardando coleta") Color(0xFFFFFBE6) else MaterialTheme.colorScheme.primaryContainer

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = record.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = statusContainerColor)) {
                    Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(if (record.status == "Aguardando coleta") Icons.Default.Schedule else Icons.Default.LocalShipping, contentDescription = null, tint = statusColor, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(record.status, fontSize = 12.sp, color = statusColor)
                    }
                }
            }
            Text(record.date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Divider(modifier = Modifier.padding(vertical = 12.dp))
            Text("Itens:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            record.items.forEach { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(item.icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(item.name, style = MaterialTheme.typography.bodyMedium)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))) {
                Text(record.deliveryForecast, modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TransportScreenPreview() {
    TransportScreen(onNavigateBack = {})
}