package com.luminate.settings.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

class FontStyles {

    fun h1(color : Color): TextStyle {
        return TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 33.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            color = color
        )
    }

    fun h2(color : Color): TextStyle {
        return TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 19.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            color = color
        )
    }

    fun h3(color : Color): TextStyle {
        return TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            color = color
        )
    }

    fun h4(color : Color): TextStyle {
        return TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            color = color
        )
    }

    fun text(color : Color): TextStyle {
        return TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            color = color
        )
    }

    fun textField(color : Color): TextStyle {
        return TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal,
            fontSize = 13.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            color = color
        )
    }

    fun smallText(color : Color): TextStyle {
        return TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false),
            color = color
        )
    }

}