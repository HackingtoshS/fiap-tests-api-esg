// MyDonationsScreen.kt

package com.cristiano.aplicacaosolidaria

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Schedule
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
data class DonatedItem(val name: String, val icon: ImageVector)
data class DonationRecord(
    val id: String,
    val title: String,
    val date: String,
    val status: String,
    val items: List<DonatedItem>,
    val deliveryForecast: String,
    val isHistory: Boolean = false
)

// Dados de exemplo
val dummyDonationRecords = listOf(
    DonationRecord("1", "Doação Anônima", "19/01/2024", "Entregue", listOf(DonatedItem("Alimentos não perecíveis", Icons.Default.Inventory2), DonatedItem("Produtos de limpeza", Icons.Default.Inventory2)), "Hoje, 16:00", isHistory = true),
    DonationRecord("2", "Casa da Solidariedade", "21/01/2024", "Aguardando coleta", listOf(DonatedItem("Livros infantis", Icons.Default.Inventory2), DonatedItem("Brinquedos", Icons.Default.Inventory2)), "Amanhã, 14:00"),
    DonationRecord("3", "Doação para Centro Esperança", "22/01/2024", "Em trânsito", listOf(DonatedItem("Roupas de inverno", Icons.Default.Inventory2)), "Depois de amanhã, 11:00")
)

@Composable
fun MyDonationsScreen() {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Ativas" to dummyDonationRecords.count { !it.isHistory }, "Histórico" to dummyDonationRecords.count { it.isHistory })

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Minhas Doações", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Acompanhe suas contribuições", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))

        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, tab ->
                Tab(selected = selectedTabIndex == index, onClick = { selectedTabIndex = index }, text = { Text("${tab.first} (${tab.second})") })
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            val itemsToShow = if (selectedTabIndex == 0) dummyDonationRecords.filter { !it.isHistory } else dummyDonationRecords.filter { it.isHistory }
            items(itemsToShow) { record ->
                DonationRecordCard(record = record)
            }
        }
    }
}

@Composable
fun DonationRecordCard(record: DonationRecord) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = record.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                if (record.status != "Entregue") {
                    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBE6))) {
                        Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Schedule, contentDescription = null, tint = Color(0xFFFBC02D), modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(record.status, fontSize = 12.sp, color = Color(0xFFF9A825))
                        }
                    }
                }
            }
            Text(record.date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            Divider(modifier = Modifier.padding(vertical = 12.dp))
            Text("Itens doados:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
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
                Text("Previsão de entrega: ${record.deliveryForecast}", modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyDonationsScreenPreview() {
    MyDonationsScreen()
}