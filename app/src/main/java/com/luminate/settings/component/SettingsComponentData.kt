package com.luminate.settings.component

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class SettingsComponentData(
    val name: String,
    val color: Color,
    val icon : Int,
    val switch: Boolean,
    val top: Boolean,
    val bottom: Boolean,
    val spaceAfter: Dp = 0.dp
)
