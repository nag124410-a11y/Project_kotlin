package com.example.projectkotlin.ui.model

import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.ui.graphics.vector.ImageVector

data class LostItem(
    val id: String,
    val title: String,
    val location: String,
    val date: String,
    val status: String,
    val icon: ImageVector
)

data class ReportForm(
    val isLost: Boolean,
    val itemName: String,
    val category: String,
    val place: String,
    val dateMillis: Long,
    val description: String,
    val imageUri: Uri?
)

// بيانات تجريبية
val sampleFoundItems = listOf(
    LostItem("1", "محفظة جلد سوداء", "المكتبة · الدور الثاني", "4 سبتمبر", "محفوظة عند الأمن", Icons.Default.AccountBalanceWallet),
    LostItem("2", "حقيبة ظهر كحلية", "المكتبة · منطقة المطعم", "6 سبتمبر", "محفوظة عند الأمن", Icons.Default.ShoppingBag),
    LostItem("3", "مفاتيح بميدالية", "اتحاد الطلاب · الدور الثاني", "7 سبتمبر", "عند مكتب الاتحاد", Icons.Default.VpnKey)
)
