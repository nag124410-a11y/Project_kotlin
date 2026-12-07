package com.example.projectkotlin.ui.screens

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.projectkotlin.ui.components.ClickableField
import com.example.projectkotlin.ui.components.CustomTextField
import com.example.projectkotlin.ui.components.FieldLabel
import com.example.projectkotlin.ui.components.ImageUploadBox
import com.example.projectkotlin.ui.components.PrimaryButton
import com.example.projectkotlin.ui.components.ScreenHeader
import com.example.projectkotlin.ui.components.SegmentedTabs
import com.example.projectkotlin.ui.model.ReportForm
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private val categories = listOf(
    "محافظ", "مفاتيح", "حقائب", "إلكترونيات",
    "كتب ومستندات", "بطاقات وهويات", "ملابس", "أخرى"
)

private fun formatDate(millis: Long): String =
    SimpleDateFormat("dd / MM / yyyy", Locale.US)
        .apply { timeZone = TimeZone.getTimeZone("UTC") } // الـ DatePicker بيرجّع UTC
        .format(Date(millis))

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportItemScreen(
    initialIsLost: Boolean = true,
    onBackClick: () -> Unit,
    onSubmit: (ReportForm) -> Unit
) {
    var tab by rememberSaveable { mutableIntStateOf(if (initialIsLost) 0 else 1) }
    var itemName by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("") }
    var place by rememberSaveable { mutableStateOf("") }
    var dateMillis by rememberSaveable { mutableStateOf<Long?>(null) }
    var description by rememberSaveable { mutableStateOf("") }
    var imageUri by rememberSaveable { mutableStateOf<Uri?>(null) }

    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var categoryExpanded by rememberSaveable { mutableStateOf(false) }

    val isLost = tab == 0
    val canSubmit = itemName.isNotBlank() && category.isNotEmpty() &&
            place.isNotBlank() && dateMillis != null

    if (showDatePicker) {
        val pickerState = rememberDatePickerState(
            initialSelectedDateMillis = dateMillis,
            selectableDates = object : SelectableDates {

                override fun isSelectableDate(utcTimeMillis: Long) =
                    utcTimeMillis <= System.currentTimeMillis()
            }
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    dateMillis = pickerState.selectedDateMillis
                    showDatePicker = false
                }) { Text("تأكيد") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("إلغاء") }
            }
        ) {
            DatePicker(state = pickerState)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        ScreenHeader(title = "تسجيل بلاغ", onBackClick = onBackClick)

        Spacer(Modifier.height(16.dp))

        SegmentedTabs(
            tabs = listOf("غرض مفقود", "غرض موجود"),
            selectedIndex = tab,
            onSelect = { tab = it },
            selectedContainer = PrimaryBlue,
            selectedContent = Color.White
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("اسم الغرض")
        CustomTextField(
            value = itemName,
            onValueChange = { itemName = it },
            hint = "مثال: محفظة سوداء، مفاتيح"
        )

        Spacer(Modifier.height(16.dp))

        FieldLabel("التصنيف")
        Box {
            ClickableField(
                text = category,
                hint = "اختر تصنيفاً",
                trailingIcon = Icons.Default.KeyboardArrowDown,
                onClick = { categoryExpanded = true }
            )
            DropdownMenu(
                expanded = categoryExpanded,
                onDismissRequest = { categoryExpanded = false }
            ) {
                categories.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            category = option
                            categoryExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        FieldLabel("المكان")
        CustomTextField(
            value = place,
            onValueChange = { place = it },
            hint = if (isLost) "أين فقدته؟" else "أين وجدته؟"
        )

        Spacer(Modifier.height(16.dp))

        FieldLabel("التاريخ")
        ClickableField(
            text = dateMillis?.let { formatDate(it) } ?: "",
            hint = "يوم / شهر / سنة",
            trailingIcon = Icons.Default.CalendarMonth,
            onClick = { showDatePicker = true }
        )

        Spacer(Modifier.height(16.dp))

        FieldLabel("وصف إضافي")
        CustomTextField(
            value = description,
            onValueChange = { description = it },
            hint = "أي علامات مميزة أو ألوان؟",
            singleLine = false,
            minLines = 3
        )

        Spacer(Modifier.height(16.dp))

        ImageUploadBox(
            label = "إضافة صورة (اختياري)",
            imageUri = imageUri,
            onImagePicked = { imageUri = it }
        )

        Spacer(Modifier.height(28.dp))

        PrimaryButton(
            text = "إرسال البلاغ",
            enabled = canSubmit,
            onClick = {
                onSubmit(
                    ReportForm(
                        isLost = isLost,
                        itemName = itemName.trim(),
                        category = category,
                        place = place.trim(),
                        dateMillis = dateMillis!!,
                        description = description.trim(),
                        imageUri = imageUri
                    )
                )
            }
        )

        Spacer(Modifier.height(20.dp))
    }
}
