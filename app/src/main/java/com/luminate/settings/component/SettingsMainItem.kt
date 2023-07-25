package com.luminate.settings.component

import androidx.compose.ui.graphics.Color

data class SettingsMainItem(
    val name: String,
    val color: Color,
    val icon : Int,
    val switch: Boolean,
    val top: Boolean,
    val bottom: Boolean
)
