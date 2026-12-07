package com.example.projectkotlin.ui.screens

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.components.CustomTextField
import com.example.projectkotlin.ui.components.FieldLabel
import com.example.projectkotlin.ui.components.ImageUploadBox
import com.example.projectkotlin.ui.components.PrimaryButton
import com.example.projectkotlin.ui.components.ScreenHeader
import com.example.projectkotlin.ui.components.StatusChip
import com.example.projectkotlin.ui.model.LostItem
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.theme.BorderColor
import com.example.projectkotlin.ui.theme.GrayColor
import com.example.projectkotlin.ui.theme.TextColor

@Composable
fun ClaimItemScreen(
    item: LostItem,
    onBackClick: () -> Unit,
    onSubmit: (description: String, proofImage: Uri?) -> Unit
) {
    var description by rememberSaveable { mutableStateOf("") }
    var imageUri by rememberSaveable { mutableStateOf<Uri?>(null) }


    val canSubmit = description.trim().length >= 10

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        ScreenHeader(title = "طلب استلام غرض", onBackClick = onBackClick)

        Spacer(Modifier.height(16.dp))


        val shape = RoundedCornerShape(16.dp)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, shape)
                .border(1.dp, BorderColor, shape)
                .padding(16.dp)
        ) {
            Text(item.title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextColor)
            Spacer(Modifier.height(4.dp))
            Text(
                text = "وُجدت في ${item.location} · ${item.date}",
                fontSize = 13.sp,
                color = GrayColor
            )
            Spacer(Modifier.height(8.dp))
            StatusChip(item.status)
        }

        Spacer(Modifier.height(24.dp))

        Text("أثبت أن الغرض لك", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TextColor)
        Spacer(Modifier.height(6.dp))
        Text(
            text = "اكتب تفاصيل لا يعرفها إلا صاحب الغرض، مثل محتويات المحفظة أو علامة مميزة عليها.",
            fontSize = 14.sp,
            color = GrayColor,
            lineHeight = 22.sp
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("وصفك للغرض")
        CustomTextField(
            value = description,
            onValueChange = { description = it },
            hint = "مثال: بداخلها بطاقة جامعية وصورة شخصية، وبها خدش على الجانب الأيمن",
            singleLine = false,
            minLines = 4
        )

        Spacer(Modifier.height(16.dp))

        ImageUploadBox(
            label = "إضافة صورة إثبات (اختياري)",
            imageUri = imageUri,
            onImagePicked = { imageUri = it }
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "سيراجع فريق شؤون الطلاب طلبك ويصلك إشعار بالنتيجة.",
            fontSize = 13.sp,
            color = GrayColor
        )

        Spacer(Modifier.height(28.dp))

        PrimaryButton(
            text = "إرسال الطلب",
            enabled = canSubmit,
            onClick = { onSubmit(description.trim(), imageUri) }
        )

        Spacer(Modifier.height(20.dp))
    }
}
