package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.theme.BorderColor
import com.example.projectkotlin.ui.theme.GrayColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.TextColor

private val LogoutRed = Color(0xFFD32F2F)

@Composable
fun ProfileScreen(
    name: String,
    email: String,
    universityId: String,
    department: String,
    year: String,
    onEditAccountClick: () -> Unit,
    onBooksClick: () -> Unit,
    onEventsClick: () -> Unit,
    onReportsClick: () -> Unit,
    onLogout: () -> Unit
) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Text("حسابي", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = TextColor)

            Spacer(Modifier.height(24.dp))

            // الصورة والاسم
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .background(PrimaryBlue, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = name.trim().firstOrNull()?.toString() ?: "",
                        color = Color.White,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(name, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextColor)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = email,
                    fontSize = 14.sp,
                    color = GrayColor,
                    style = TextStyle(textDirection = TextDirection.Ltr)
                )
            }

            Spacer(Modifier.height(24.dp))

            // بيانات الطالب
            CardColumn {
                InfoRow("الرقم الجامعي", universityId, valueLtr = true)
                HorizontalDivider(color = BorderColor)
                InfoRow("القسم", department)
                HorizontalDivider(color = BorderColor)
                InfoRow("الفرقة", year)
            }

            Spacer(Modifier.height(16.dp))

            // الروابط
            CardColumn {
                MenuRow("تعديل الحساب", onEditAccountClick)
                HorizontalDivider(color = BorderColor)
                MenuRow("كتبي المحجوزة", onBooksClick)
                HorizontalDivider(color = BorderColor)
                MenuRow("فعالياتي", onEventsClick)
                HorizontalDivider(color = BorderColor)
                MenuRow("بلاغاتي", onReportsClick)
            }

            Spacer(Modifier.height(24.dp))

            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, LogoutRed.copy(alpha = 0.5f)),
            ) {
                Text("تسجيل الخروج", color = LogoutRed, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
}

@Composable
private fun CardColumn(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, BorderColor, RoundedCornerShape(16.dp))
    ) {
        content()
    }
}

@Composable
private fun InfoRow(label: String, value: String, valueLtr: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // الليبل يمين والقيمة شمال
        Text(label, color = GrayColor, fontSize = 14.sp, modifier = Modifier.weight(1f))
        Text(
            text = value,
            color = TextColor,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            style = if (valueLtr) TextStyle(textDirection = TextDirection.Ltr) else TextStyle.Default
        )
    }
}

@Composable
private fun MenuRow(title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = TextColor, fontSize = 16.sp, modifier = Modifier.weight(1f))
        // KeyboardArrowRight بيتقلب تلقائياً في RTL فيبقى "<"
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = GrayColor
        )
    }
}
