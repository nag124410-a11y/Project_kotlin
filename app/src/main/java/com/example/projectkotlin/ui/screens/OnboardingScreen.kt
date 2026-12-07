package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.components.PrimaryButton
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.theme.BorderColor
import com.example.projectkotlin.ui.theme.GrayColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.SoftBlue
import com.example.projectkotlin.ui.theme.TextColor

private val titles = listOf(
    "استكشف كل شيء",
    "نظّم يومك الدراسي",
    "كل خدمات الجامعة في جيبك"
)

private val descriptions = listOf(
    "محاضراتك وواجباتك ودرجاتك ومكتبتك، كلها في مكان واحد.",
    "تابع جدولك ومواعيد التسليم والفعاليات بسهولة.",
    "ابلغ عن المفقودات واحجز كتبك وتابع بلاغاتك."
)

@Composable
fun OnboardingScreen(onFinished: () -> Unit) {
    var currentPage by rememberSaveable { mutableIntStateOf(0) }
    val isLast = currentPage == titles.lastIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // "تخطي"
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Text(
                text = "تخطي",
                color = GrayColor,
                fontSize = 16.sp,
                modifier = Modifier
                    .clickable { onFinished() }
                    .padding(8.dp)
            )
        }

        Spacer(Modifier.height(16.dp))

        //  الأيقونات
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(SoftBlue, RoundedCornerShape(24.dp))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                    FeatureIcon(Icons.Default.BarChart, "الدرجات")
                    FeatureIcon(Icons.Default.CalendarMonth, "الجدول")
                }
                Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                    FeatureIcon(Icons.AutoMirrored.Filled.Assignment, "الواجبات")
                    FeatureIcon(Icons.AutoMirrored.Filled.MenuBook, "المكتبة")
                }
            }
        }

        Spacer(Modifier.height(32.dp))

        Text(
            text = titles[currentPage],
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = descriptions[currentPage],
            fontSize = 16.sp,
            color = GrayColor,
            textAlign = TextAlign.Center,
            lineHeight = 26.sp
        )

        Spacer(Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            repeat(titles.size) { index ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(width = if (index == currentPage) 24.dp else 8.dp, height = 8.dp)
                        .background(
                            color = if (index == currentPage) PrimaryBlue else BorderColor,
                            shape = CircleShape
                        )
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        PrimaryButton(
            text = if (isLast) "ابدأ الآن" else "التالي",
            onClick = { if (isLast) onFinished() else currentPage++ }
        )
    }
}

@Composable
private fun FeatureIcon(icon: ImageVector, label: String) {
    Box(
        modifier = Modifier
            .size(72.dp)
            .background(Color.White, RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = PrimaryBlue,
            modifier = Modifier.size(32.dp)
        )
    }
}
