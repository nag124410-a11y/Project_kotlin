@file:Suppress("DEPRECATION")

package com.example.projectkotlin.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectkotlin.ui.theme.BorderColor
import com.example.projectkotlin.ui.theme.ErrorRed
import com.example.projectkotlin.ui.theme.FieldDisabledBg
import com.example.projectkotlin.ui.theme.GrayColor
import com.example.projectkotlin.ui.theme.PrimaryBlue
import com.example.projectkotlin.ui.theme.TextColor

@Composable
fun FieldLabel(text: String) {
    Text(
        text = text,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        color = TextColor,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    readOnly: Boolean = false,
    forceLtr: Boolean = false, // للإيميل والرقم الجامعي
    singleLine: Boolean = true,
    minLines: Int = 1,
    errorMessage: String? = null
) {
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val containerColor = if (readOnly) FieldDisabledBg else Color.White
    val contentColor = if (readOnly) GrayColor else TextColor

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        readOnly = readOnly,
        isError = errorMessage != null,
        supportingText = if (errorMessage != null) {
            { Text(text = errorMessage, fontSize = 12.sp) }
        } else null,
        singleLine = singleLine,
        minLines = if (singleLine) 1 else minLines,
        textStyle = if (forceLtr) {
            LocalTextStyle.current.copy(textDirection = TextDirection.Ltr)
        } else {
            LocalTextStyle.current
        },
        placeholder = { Text(text = hint, color = GrayColor) },
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = containerColor,
            unfocusedContainerColor = containerColor,
            focusedTextColor = contentColor,
            unfocusedTextColor = contentColor,
            focusedBorderColor = if (readOnly) BorderColor else PrimaryBlue,
            unfocusedBorderColor = BorderColor,
            focusedPlaceholderColor = GrayColor,
            unfocusedPlaceholderColor = GrayColor,
            cursorColor = PrimaryBlue,
            errorBorderColor = ErrorRed,
            errorContainerColor = Color.White,
            errorTextColor = TextColor,
            errorPlaceholderColor = GrayColor,
            errorSupportingTextColor = ErrorRed,
            errorCursorColor = ErrorRed
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = if (isPassword) KeyboardType.Password else keyboardType
        ),
        visualTransformation = if (isPassword && !passwordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = "إظهار أو إخفاء كلمة المرور",
                        tint = PrimaryBlue
                    )
                }
            }
        } else null
    )
}
