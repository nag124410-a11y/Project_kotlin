package com.example.projectkotlin.data

import android.content.Context


class AppPreferences(context: Context) {

    private val prefs = context.getSharedPreferences("unipath_prefs", Context.MODE_PRIVATE)

    var onboardingSeen: Boolean
        get() = prefs.getBoolean(KEY_ONBOARDING_SEEN, false)
        set(value) = prefs.edit().putBoolean(KEY_ONBOARDING_SEEN, value).apply()

    private companion object {
        const val KEY_ONBOARDING_SEEN = "onboarding_seen"
    }
}