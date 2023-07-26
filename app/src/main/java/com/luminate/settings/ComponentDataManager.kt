package com.luminate.settings

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.luminate.settings.component.SettingsComponentData

// todo: There is probably a better way to do this, but i decided to make something for now.
val mainSettingComponents: List<SettingsComponentData> = listOf(
    SettingsComponentData(
        name = "WiFi",
        color = Color(0xFF1965F5),
        icon = R.drawable.network,
        switch = true,
        true,
        false,
    ),
    SettingsComponentData(
        name = "Bluetooth",
        color = Color(0xFF1965F5),
        icon = R.drawable.bluetooth,
        switch = true,
        false,
        true,
        spaceAfter = 23.dp
    ),

    SettingsComponentData(
        name = "Connected Devices",
        color = Color(0xFFF5CE19),
        icon = R.drawable.earphones,
        switch = false,
        true,
        false
    ),

    SettingsComponentData(
        name = "Airplane Mode",
        color = Color(0xFFF5CE19),
        icon = R.drawable.plane,
        switch = true,
        false,
        true,
        spaceAfter = 23.dp,
    ),

    SettingsComponentData(
        name = "Display",
        color = Color(0xFF6EF556),
        icon = R.drawable.smartphone,
        switch = false,
        true,
        false,
    ),

    SettingsComponentData(
        name = "Wallpaper & Style",
        color = Color(0xFF6EF556),
        icon = R.drawable.paintbucket,
        switch = false,
        false,
        false,
    ),

    SettingsComponentData(
        name = "Home Screen",
        color = Color(0xFFB519F5),
        icon = R.drawable.homeicon,
        switch = false,
        false,
        false,
    ),

    SettingsComponentData(
        name = "Lock Screen",
        color = Color(0xFFB519F5),
        icon = R.drawable.lock,
        switch = false,
        false,
        true,
        spaceAfter = 23.dp,
    ),

    SettingsComponentData(
        name = "Notifications",
        color = Color(0xFFF44918),
        icon = R.drawable.notifications,
        switch = false,
        true,
        false,
    ),

    SettingsComponentData(
        name = "Sound",
        color = Color(0xFF5B18F4),
        icon = R.drawable.sound,
        switch = false,
        false,
        true,
        spaceAfter = 23.dp,
    ),

    SettingsComponentData(
        name = "Security and Privacy",
        color = Color(0xFF18B4F4),
        icon = R.drawable.shield,
        switch = false,
        true,
        false,
    ),

    SettingsComponentData(
        name = "Face & Fingerprint",
        color = Color(0xFF18B4F4),
        icon = R.drawable.fingerscan,
        switch = false,
        false,
        false,
    ),

    SettingsComponentData(
        name = "Emergency Features",
        color = Color(0xFFF44918),
        icon = R.drawable.warning,
        switch = false,
        false,
        true,
        spaceAfter = 23.dp,
    ),

    SettingsComponentData(
        name = "User Wellbeing",
        color = Color(0xFF18F5CE),
        icon = R.drawable.heart,
        switch = false,
        true,
        false,
    ),

    SettingsComponentData(
        name = "Device Care",
        color = Color(0xFF18F5CE),
        icon = R.drawable.chartcircle,
        switch = false,
        false,
        false,
    ),

    SettingsComponentData(
        name = "Apps",
        color = Color(0xFF18B4F4),
        icon = R.drawable.elements,
        switch = false,
        false,
        true,
        spaceAfter = 23.dp,
    ),

    SettingsComponentData(
        name = "Software Update",
        color = Color(0xFF5B18F4),
        icon = R.drawable.arrowcircledown,
        switch = false,
        true,
        false,
    ),

    SettingsComponentData(
        name = "About Device",
        color = Color(0xFF5A5A5A),
        icon = R.drawable.more,
        switch = false,
        false,
        true,
        spaceAfter = 40.dp,
    )
)