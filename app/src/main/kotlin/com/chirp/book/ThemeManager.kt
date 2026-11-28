package com.chirp.book

import android.content.Context
import androidx.annotation.StyleRes
import androidx.appcompat.app.AppCompatDelegate

enum class AppTheme(@StyleRes val styleRes: Int) {
    FOREST(R.style.Theme_App_Forest),
    CHERRY_BLOSSOM(R.style.Theme_App_CherryBlossom),
    LAVENDER(R.style.Theme_App_Lavender),
    SUNSET(R.style.Theme_App_Sunset),
    MIDNIGHT(R.style.Theme_App_Midnight)
}

enum class ThemeMode(val nightMode: Int) {
    SYSTEM(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM),
    LIGHT(AppCompatDelegate.MODE_NIGHT_NO),
    DARK(AppCompatDelegate.MODE_NIGHT_YES)
}

object ThemeManager {
    private const val PREFS = "theme_prefs"
    private const val KEY_THEME = "app_theme"
    private const val KEY_MODE = "theme_mode"

    private fun prefs(context: Context) =
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun getTheme(context: Context): AppTheme {
        val saved = prefs(context).getString(KEY_THEME, null)
        return AppTheme.values().firstOrNull { it.name == saved } ?: AppTheme.FOREST
    }

    fun getMode(context: Context): ThemeMode {
        val saved = prefs(context).getString(KEY_MODE, null)
        return ThemeMode.values().firstOrNull { it.name == saved } ?: ThemeMode.SYSTEM
    }

    fun setTheme(context: Context, theme: AppTheme) {
        prefs(context).edit().putString(KEY_THEME, theme.name).apply()
    }

    fun setMode(context: Context, mode: ThemeMode) {
        prefs(context).edit().putString(KEY_MODE, mode.name).apply()
        applyMode(context)
    }

    fun applyMode(context: Context) {
        AppCompatDelegate.setDefaultNightMode(getMode(context).nightMode)
    }
}
