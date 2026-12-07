package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.components.CustomTextField
import com.example.projectkotlin.ui.components.FieldLabel
import com.example.projectkotlin.ui.components.ErrorBanner
import com.example.projectkotlin.ui.components.PrimaryButton
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.theme.GrayColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.TextColor
import com.example.projectkotlin.ui.validation.Validators

@Composable
fun EditProfileScreen(
    fullName: String,
    email: String,
    onBackClick: () -> Unit,
    onSave: (name: String, currentPassword: String, newPassword: String) -> Unit,
    errorMessage: String? = null,
    isLoading: Boolean = false
) {
    var editedName by rememberSaveable(fullName) { mutableStateOf(fullName) }
    var currentPassword by rememberSaveable { mutableStateOf("") }
    var newPassword by rememberSaveable { mutableStateOf("") }

    var submitted by rememberSaveable { mutableStateOf(false) }

    val nameError = Validators.fullName(editedName)
    val currentError = Validators.currentPasswordForChange(currentPassword, newPassword)
    val newError = Validators.optionalNewPassword(currentPassword, newPassword)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "رجوع",
                    tint = TextColor,
                    modifier = Modifier.size(28.dp)
                )
            }
            Text(
                text = "تعديل الحساب",
                color = TextColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(20.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .background(PrimaryBlue, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = editedName.trim().firstOrNull()?.toString() ?: "",
                    color = Color.White,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            TextButton(onClick = { }) {
                Text("تغيير الصورة", color = PrimaryBlue, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(16.dp))

        FieldLabel("الاسم الكامل")
        CustomTextField(
            value = editedName,
            onValueChange = { editedName = it },
            hint = "الاسم الكامل",
            errorMessage = if (submitted) nameError else null
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("البريد الجامعي")
        CustomTextField(
            value = email,
            onValueChange = {},
            hint = "",
            readOnly = true,
            forceLtr = true
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("كلمة المرور الحالية")
        CustomTextField(
            value = currentPassword,
            onValueChange = { currentPassword = it },
            hint = "أدخل كلمة المرور الحالية",
            isPassword = true,
            errorMessage = if (submitted) currentError else null
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("كلمة المرور الجديدة")
        CustomTextField(
            value = newPassword,
            onValueChange = { newPassword = it },
            hint = "8 أحرف على الأقل",
            isPassword = true,
            errorMessage = if (submitted) newError else null
        )

        Spacer(Modifier.height(10.dp))

        Text(
            text = "اترك حقول كلمة المرور فارغة إذا لم ترغب في تغييرها.",
            color = GrayColor,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(28.dp))

        if (errorMessage != null) {
            ErrorBanner(errorMessage)
            Spacer(Modifier.height(12.dp))
        }

        PrimaryButton(
            text = "حفظ التغييرات",
            loading = isLoading,
            onClick = {
                submitted = true
                if (nameError == null && currentError == null && newError == null) {
                    onSave(editedName.trim(), currentPassword, newPassword)
                }
            }
        )

        Spacer(Modifier.height(20.dp))
    }
}
