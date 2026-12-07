package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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
fun CreateAccountScreen(
    onBackClick: () -> Unit,
    onCreateAccount: (name: String, email: String, universityId: String, password: String) -> Unit,
    onLoginClick: () -> Unit,
    errorMessage: String? = null,
    isLoading: Boolean = false
) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var universityId by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    var submitted by rememberSaveable { mutableStateOf(false) }

    val nameError = Validators.fullName(name)
    val emailError = Validators.universityEmail(email)
    val idError = Validators.universityId(universityId)
    val passwordError = Validators.newPassword(password)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {

        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "رجوع",
                tint = TextColor,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(Modifier.height(16.dp))

        Text("إنشاء حساب", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = TextColor)
        Spacer(Modifier.height(6.dp))
        Text("لنبدأ رحلتك الجامعية", fontSize = 16.sp, color = GrayColor)

        Spacer(Modifier.height(28.dp))

        FieldLabel("الاسم الكامل")
        CustomTextField(
            value = name,
            onValueChange = { name = it },
            hint = "اكتب اسمك الكامل",
            keyboardType = KeyboardType.Text,
            errorMessage = if (submitted) nameError else null
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("البريد الجامعي")
        CustomTextField(
            value = email,
            onValueChange = { email = it },
            hint = "example@university.edu.eg",
            keyboardType = KeyboardType.Email,
            forceLtr = true,
            errorMessage = if (submitted) emailError else null
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("الرقم الجامعي")
        CustomTextField(
            value = universityId,
            onValueChange = { universityId = it.filter(Char::isDigit) },
            hint = "أدخل رقمك الجامعي",
            keyboardType = KeyboardType.Number,
            forceLtr = true,
            errorMessage = if (submitted) idError else null
        )

        Spacer(Modifier.height(20.dp))

        FieldLabel("كلمة المرور")
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            hint = "8 أحرف على الأقل",
            isPassword = true,
            errorMessage = if (submitted) passwordError else null
        )

        Spacer(Modifier.height(32.dp))

        if (errorMessage != null) {
            ErrorBanner(errorMessage)
            Spacer(Modifier.height(12.dp))
        }

        PrimaryButton(
            text = "إنشاء حساب",
            loading = isLoading,
            onClick = {
                submitted = true
                if (listOf(nameError, emailError, idError, passwordError).all { it == null }) {
                    onCreateAccount(name.trim(), email.trim(), universityId.trim(), password)
                }
            }
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("لديك حساب بالفعل؟", color = GrayColor, fontSize = 15.sp)
            TextButton(onClick = onLoginClick) {
                Text("تسجيل الدخول", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }

        Spacer(Modifier.height(12.dp))
    }
}
