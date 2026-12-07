package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.components.ScreenHeader
import com.example.projectkotlin.ui.components.SegmentedTabs
import com.example.projectkotlin.ui.components.StatusChip
import com.example.projectkotlin.ui.model.LostItem
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.theme.BorderColor
import com.example.projectkotlin.ui.theme.GrayColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.SoftBlue
import com.example.projectkotlin.ui.theme.TextColor

@Composable
fun LostAndFoundScreen(
    foundItems: List<LostItem>,
    myReports: List<LostItem>,
    onBackClick: () -> Unit,
    onReportLostClick: () -> Unit,
    onReportFoundClick: () -> Unit,
    onClaimClick: (LostItem) -> Unit
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val list = if (selectedTab == 0) foundItems else myReports

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        ScreenHeader(title = "المفقودات", onBackClick = onBackClick)

        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ActionCard(
                icon = Icons.Default.Search,
                label = "بلّغ عن غرض مفقود",
                onClick = onReportLostClick,
                modifier = Modifier.weight(1f)
            )
            ActionCard(
                icon = Icons.Default.Check,
                label = "وجدت غرضاً",
                onClick = onReportFoundClick,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(16.dp))

        SegmentedTabs(
            tabs = listOf("الموجودات", "بلاغاتي"),
            selectedIndex = selectedTab,
            onSelect = { selectedTab = it }
        )

        Spacer(Modifier.height(16.dp))

        if (list.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (selectedTab == 0) "لا توجد أغراض موجودة حالياً" else "لم تسجّل أي بلاغات بعد",
                    color = GrayColor,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(list, key = { it.id }) { item ->
                    ItemCard(
                        item = item,
                        showClaim = selectedTab == 0,
                        onClaimClick = { onClaimClick(item) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ActionCard(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier
            .background(Color.White, shape)
            .border(1.dp, BorderColor, shape)
            .clip(shape)
            .clickable(onClick = onClick)
            .padding(vertical = 16.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(24.dp))
        Spacer(Modifier.height(8.dp))
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ItemCard(
    item: LostItem,
    showClaim: Boolean,
    onClaimClick: () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, shape)
            .border(1.dp, BorderColor, shape)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(SoftBlue, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = item.icon, contentDescription = null, tint = PrimaryBlue)
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(item.title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextColor)
            Spacer(Modifier.height(2.dp))
            Text(item.location, fontSize = 13.sp, color = GrayColor)
            Spacer(Modifier.height(6.dp))
            StatusChip(item.status)
        }

        if (showClaim) {
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = onClaimClick,
                modifier = Modifier.height(36.dp),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
            ) {
                Text("هذا لي", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}
