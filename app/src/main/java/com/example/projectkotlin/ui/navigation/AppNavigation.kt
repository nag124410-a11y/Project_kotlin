package com.example.projectkotlin.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.projectkotlin.ui.screens.CreateAccountScreen
import com.example.projectkotlin.ui.screens.ForgotPasswordScreen
import com.example.projectkotlin.ui.screens.LoginScreen
import com.example.projectkotlin.ui.screens.OnboardingScreen
import com.example.projectkotlin.ui.screens.ResetPasswordScreen
import com.example.projectkotlin.ui.screens.SplashScreen
import com.example.projectkotlin.ui.theme.BackgroundColor
import com.example.projectkotlin.ui.viewmodel.AuthViewModel

private enum class EntryStep {
    Splash, Onboarding, Login, CreateAccount, ForgotPassword, ResetPassword, Main
}


@Composable
fun AppNavigation(authViewModel: AuthViewModel) {
        Surface(modifier = Modifier.fillMaxSize(), color = BackgroundColor) {
            var step by rememberSaveable { mutableStateOf(EntryStep.Splash) }
            var resetEmail by rememberSaveable { mutableStateOf("") }


            LaunchedEffect(step) { authViewModel.clearError() }

            BackHandler(
                enabled = step == EntryStep.CreateAccount ||
                        step == EntryStep.ForgotPassword ||
                        step == EntryStep.ResetPassword
            ) {
                step = if (step == EntryStep.ResetPassword) EntryStep.ForgotPassword else EntryStep.Login
            }

            when (step) {
                EntryStep.Splash -> SplashScreen(
                    onFinished = {
                        step = when {
                            !authViewModel.onboardingSeen -> EntryStep.Onboarding
                            authViewModel.currentUser != null -> EntryStep.Main
                            else -> EntryStep.Login
                        }
                    }
                )

                EntryStep.Onboarding -> OnboardingScreen(
                    onFinished = {
                        authViewModel.markOnboardingSeen()
                        step = EntryStep.Login
                    }
                )

                EntryStep.Login -> LoginScreen(
                    onLoginClick = { email, password ->
                        authViewModel.login(email, password) { step = EntryStep.Main }
                    },
                    onCreateAccountClick = { step = EntryStep.CreateAccount },
                    onForgotPassword = { step = EntryStep.ForgotPassword },
                    errorMessage = authViewModel.errorMessage,
                    isLoading = authViewModel.isLoading
                )

                EntryStep.CreateAccount -> CreateAccountScreen(
                    onBackClick = { step = EntryStep.Login },
                    onCreateAccount = { name, email, universityId, password ->
                        authViewModel.register(name, email, universityId, password) {
                            step = EntryStep.Login
                        }
                    },
                    onLoginClick = { step = EntryStep.Login },
                    errorMessage = authViewModel.errorMessage,
                    isLoading = authViewModel.isLoading
                )

                EntryStep.ForgotPassword -> ForgotPasswordScreen(
                    onBackClick = { step = EntryStep.Login },
                    onSendCode = { email ->
                        resetEmail = email
                        step = EntryStep.ResetPassword
                    }
                )

                EntryStep.ResetPassword -> ResetPasswordScreen(
                    email = resetEmail,
                    onBackClick = { step = EntryStep.ForgotPassword },
                    onResendCode = {  },
                    onSubmit = { _, _ -> step = EntryStep.Login }
                )

                EntryStep.Main -> {
                    if (authViewModel.currentUser == null) {
                        LaunchedEffect(Unit) { step = EntryStep.Login }
                    } else {
                        AppRoot(
                            authViewModel = authViewModel,
                            onLogout = {
                                authViewModel.logout()
                                step = EntryStep.Login
                            }
                        )
                    }
                }
            }
        }
}
