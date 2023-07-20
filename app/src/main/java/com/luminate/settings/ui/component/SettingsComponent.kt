package com.luminate.settings.ui.component

import androidx.compose.ui.graphics.Color

data class SettingsComponent(
    val name: String,
    val color: Color,
    val icon : Int,
    val switch: Boolean,
    val top: Boolean,
    val bottom: Boolean
)