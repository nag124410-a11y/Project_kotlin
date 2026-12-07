package com.example.projectkotlin.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.theme.HintColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.SoftBlue
import com.example.projectkotlin.ui.theme.WhiteColor


enum class BottomTab(val label: String, val icon: ImageVector) {
    Home("الرئيسية", Icons.Default.Home),
    Schedule("الجدول", Icons.Default.CalendarMonth),
    Library("المكتبة", Icons.AutoMirrored.Filled.MenuBook),
    Events("الفعاليات", Icons.Default.Star),
    Profile("حسابي", Icons.Default.Person)
}

@Composable
fun AppBottomBar(selected: BottomTab, onSelect: (BottomTab) -> Unit) {
    NavigationBar(containerColor = WhiteColor) {
        BottomTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab == selected,
                onClick = { onSelect(tab) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = PrimaryBlue,
                    selectedTextColor = PrimaryBlue,
                    unselectedIconColor = HintColor,
                    unselectedTextColor = HintColor,
                    indicatorColor = SoftBlue
                )
            )
        }
    }
}
