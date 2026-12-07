package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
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
import com.example.projectkotlin.ui.components.PrimaryButton
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.theme.GrayColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.SoftBlue
import com.example.projectkotlin.ui.theme.TextColor
import com.example.projectkotlin.ui.validation.Validators

@Composable
fun ForgotPasswordScreen(
    onBackClick: () -> Unit,
    onSendCode: (String) -> Unit
) {
    var email by rememberSaveable { mutableStateOf("") }
    var submitted by rememberSaveable { mutableStateOf(false) }
    val emailError = Validators.universityEmail(email)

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

        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .size(64.dp)
                .background(SoftBlue, RoundedCornerShape(18.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "استعادة كلمة المرور",
                tint = PrimaryBlue,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Text("نسيت كلمة المرور؟", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = TextColor)
        Spacer(Modifier.height(8.dp))
        Text(
            text = "أدخل بريدك الجامعي وسنرسل لك كودًا لإعادة تعيين كلمة المرور.",
            fontSize = 16.sp,
            color = GrayColor,
            lineHeight = 24.sp
        )

        Spacer(Modifier.height(12.dp))
        Text("الخطوة 1 من 2", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue)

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

        Spacer(Modifier.height(28.dp))

        PrimaryButton(
            text = "إرسال الكود",
            onClick = {
                submitted = true
                if (emailError == null) onSendCode(email.trim())
            }
        )

        Spacer(Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            TextButton(onClick = onBackClick) {
                Text("العودة لتسجيل الدخول", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}
