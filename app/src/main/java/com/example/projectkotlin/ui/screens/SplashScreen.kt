package com.example.projectkotlin.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.projectkotlin.R
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val finished by rememberUpdatedState(onFinished)

    LaunchedEffect(Unit) {
        delay(2000.milliseconds)
        finished()
    }

    Image(
        painter = painterResource(id = R.drawable.unipath_splash),
        contentDescription = "UniPath",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}
