package com.luminate.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.luminate.settings.ui.component.AccountComponent
import com.luminate.settings.ui.theme.SettingsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            SettingsTheme {
                SettingsUI(settingsComponentDatas = mainSettingComponents)
            }
        }
    }
}

@Preview(showBackground = false)
@Composable
fun AccountViewPreview() {
    SettingsTheme {
        AccountComponent(name = "Miles Esther", picture = R.drawable.bluetooth)
    }
}