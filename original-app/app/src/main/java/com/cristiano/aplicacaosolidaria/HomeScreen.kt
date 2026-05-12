// HomeScreen.kt

package com.cristiano.aplicacaosolidaria

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onNavigateToCenters: () -> Unit,
    onNavigateToDonation: () -> Unit,
    onNavigateToTransport: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF4F4F4))
    ) {
        Header()
        QuickActions(
            onNavigateToCenters = onNavigateToCenters,
            onNavigateToDonation = onNavigateToDonation,
            onNavigateToTransport = onNavigateToTransport
        )
        CommunityImpact()
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun Header() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
            .background(Color(0xFF4A80F0))
            .padding(horizontal = 16.dp, vertical = 32.dp)
    ) {
        Column {
            Text(text = "Olá! 👋", color = Color.White, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Bem-vindo ao Solidar.io", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Juntos fazemos a diferença", color = Color.White, fontSize = 16.sp)
        }
    }
}

@Composable
fun QuickActions(
    onNavigateToCenters: () -> Unit,
    onNavigateToDonation: () -> Unit,
    onNavigateToTransport: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Ações Rápidas", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            ActionCard(title = "Fazer\nDoação", subtitle = "Encontre centros próximos", icon = Icons.Default.Favorite, iconBackgroundColor = Color(0xFFFFA07A), onClick = onNavigateToDonation)
            ActionCard(title = "Ver\nCentros", subtitle = "Locais de doação", icon = Icons.Default.LocationOn, iconBackgroundColor = Color(0xFF81C784), onClick = onNavigateToCenters)
            ActionCard(title = "Transportar", subtitle = "Ajude no transporte", icon = Icons.Default.LocalShipping, iconBackgroundColor = Color(0xFFBA68C8), onClick = onNavigateToTransport)
        }
    }
}

@Composable
fun ActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBackgroundColor: Color,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .size(width = 110.dp, height = 150.dp)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.size(48.dp).clip(CircleShape).background(iconBackgroundColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = title, tint = Color.White)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = title, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = subtitle, textAlign = TextAlign.Center, fontSize = 11.sp, color = Color.Gray)
        }
    }
}

@Composable
fun CommunityImpact() {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(text = "Impacto da Comunidade", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            ImpactCard(icon = Icons.Default.Inventory2, statistic = "1,234", label = "Doações Realizadas")
            ImpactCard(icon = Icons.Default.Groups, statistic = "5,678", label = "Pessoas Ajudadas")
            ImpactCard(icon = Icons.Default.TrendingUp, statistic = "+23%", label = "Crescimento")
        }
    }
}

@Composable
fun RowScope.ImpactCard(icon: ImageVector, statistic: String, label: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(imageVector = icon, contentDescription = label, tint = Color.Gray, modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = statistic, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
            Text(text = label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(onNavigateToCenters = {}, onNavigateToDonation = {}, onNavigateToTransport = {})
}