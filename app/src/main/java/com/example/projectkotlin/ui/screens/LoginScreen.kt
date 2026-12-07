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
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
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
fun LoginScreen(
    onLoginClick: (email: String, password: String) -> Unit,
    onCreateAccountClick: () -> Unit,
    onForgotPassword: () -> Unit,
    errorMessage: String? = null,
    isLoading: Boolean = false
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var submitted by rememberSaveable { mutableStateOf(false) }


    val emailError = Validators.universityEmail(email)
    val passwordError = Validators.loginPassword(password)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        Spacer(Modifier.height(40.dp))


        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(PrimaryBlue, RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.School,
                    contentDescription = "UniPath",
                    tint = Color.White,
                    modifier = Modifier.size(36.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
            Text("UniPath", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = PrimaryBlue)
            Spacer(Modifier.height(4.dp))
            Text("حياتك الجامعية، أبسط.", fontSize = 14.sp, color = GrayColor)
        }

        Spacer(Modifier.height(40.dp))

        Text("أهلاً بعودتك", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = TextColor)
        Spacer(Modifier.height(6.dp))
        Text("سجّل دخولك للمتابعة", fontSize = 16.sp, color = GrayColor)

        Spacer(Modifier.height(28.dp))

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

        FieldLabel("كلمة المرور")
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            hint = "أدخل كلمة المرور",
            isPassword = true,
            errorMessage = if (submitted) passwordError else null
        )

        TextButton(onClick = onForgotPassword) {
            Text("نسيت كلمة المرور؟", color = PrimaryBlue, fontSize = 15.sp)
        }

        Spacer(Modifier.height(24.dp))

        if (errorMessage != null) {
            ErrorBanner(errorMessage)
            Spacer(Modifier.height(12.dp))
        }

        PrimaryButton(
            text = "تسجيل الدخول",
            loading = isLoading,
            onClick = {
                submitted = true
                if (emailError == null && passwordError == null) {
                    onLoginClick(email.trim(), password)
                }
            }
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("ليس لديك حساب؟", color = GrayColor, fontSize = 15.sp)
            TextButton(onClick = onCreateAccountClick) {
                Text("إنشاء حساب", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}
