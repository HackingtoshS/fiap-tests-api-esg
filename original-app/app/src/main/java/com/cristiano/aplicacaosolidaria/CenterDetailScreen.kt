// CenterDetailScreen.kt

package com.cristiano.aplicacaosolidaria

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 1. Modelo de dados para a tela de detalhes
data class CenterDetails(
    val id: String,
    val name: String,
    val rating: Float,
    val reviewCount: Int,
    val address: String,
    val hours: String,
    val phone: String,
    val description: String
)

// 2. Dados de exemplo (simulando um "banco de dados" em memória)
// Usando dados reais pesquisados para o "Lar São Francisco"
val dummyCenterDetailsData = mapOf(
    "lar-sao-francisco" to CenterDetails(
        id = "lar-sao-francisco",
        name = "Lar São Francisco",
        rating = 4.8f,
        reviewCount = 127,
        address = "Rua Conde de Bonfim, 1033 - Tijuca, Rio de Janeiro - RJ",
        phone = "(21) 2571-6242",
        hours = "Segunda a Sexta: 08:00 - 18:00\nSábado: 08:00 - 14:00",
        description = "A Associação Lar São Francisco de Assis na Providência de Deus é uma entidade filantrópica cristã com mais de 70 obras. Nossa missão é acolher, cuidar e servir àqueles que mais necessitam, oferecendo serviços de saúde e assistência com dignidade e respeito."
    ),
    // Adicionando dados fictícios para outros centros para a navegação funcionar
    "centro-esperanca" to CenterDetails(
        id = "centro-esperanca",
        name = "Centro Esperança",
        rating = 4.5f,
        reviewCount = 98,
        address = "Rua das Flores, 123 - Centro, São Paulo - SP",
        phone = "(11) 98765-4321",
        hours = "Segunda a Sábado: 09:00 - 17:00",
        description = "O Centro Esperança atua ajudando famílias em situação de vulnerabilidade social. Nosso foco principal é a distribuição de alimentos, roupas e itens de primeira necessidade."
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CenterDetailScreen(
    centerId: String,
    onNavigateBack: () -> Unit
) {
    // Busca os dados do centro com base no "ID" recebido
    val center = dummyCenterDetailsData[centerId] ?: dummyCenterDetailsData.values.first()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do Centro") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Ação de compartilhar */ }) {
                        Icon(Icons.Filled.Share, contentDescription = "Compartilhar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Seção do Cabeçalho
            Text(text = center.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Star, contentDescription = "Avaliação", tint = Color(0xFFFFC107))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "${center.rating}", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "(${center.reviewCount} avaliações)", color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Seção de Informações
            DetailInfoRow(icon = Icons.Default.LocationOn, text = center.address)
            Spacer(modifier = Modifier.height(8.dp))
            DetailInfoRow(icon = Icons.Default.Schedule, text = center.hours)
            Spacer(modifier = Modifier.height(8.dp))
            DetailInfoRow(icon = Icons.Default.Call, text = center.phone)
            Spacer(modifier = Modifier.height(24.dp))

            // Seção de Botões de Ação
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = { /* Ação Como Chegar */ }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Directions, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
                    Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
                    Text("Como Chegar")
                }
                OutlinedButton(onClick = { /* Ação Ligar */ }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Call, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
                    Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
                    Text("Ligar")
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            // Seção "Sobre"
            Text("Sobre o Centro", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = center.description, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(32.dp))

            // Botão Principal de Doação
            Button(
                onClick = { /* Navegar para uma tela de fluxo de doação */ },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA07A), contentColor = Color.Black)
            ) {
                Icon(Icons.Filled.Favorite, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Fazer Doação", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun DetailInfoRow(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.Top) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.padding(top = 2.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable
fun CenterDetailScreenPreview() {
    CenterDetailScreen(centerId = "lar-sao-francisco", onNavigateBack = {})
}