package com.luminate.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.luminate.settings.component.SettingsComponentData
import com.luminate.settings.ui.component.AccountComponent
import com.luminate.settings.ui.component.SettingsComponent
import com.luminate.settings.ui.theme.FontStyles

@Composable
fun SettingsUI(
    settingsComponentDatas: List<SettingsComponentData>
) {
    // A surface container using the 'background' color from the theme
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .padding(
                    top = 38.dp,
                    start = 25.dp,
                    end = 25.dp
                )
        ) {
            // Title Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(text = "Settings", style = FontStyles().h1(MaterialTheme.colorScheme.primary))
                Card (
                    shape = RoundedCornerShape(90.dp)
                ) {
                    Icon(
                        painterResource(R.drawable.search), contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier
                            .size(33.dp, 33.dp)
                            .background(MaterialTheme.colorScheme.secondary)
                            .padding(7.dp)
                    )
                }

            }


            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
            ){
                // Account Component and spacing for it
                item {
                    Spacer(modifier = Modifier.height(23.dp))
                    AccountComponent(name = "Account name", picture = R.drawable.profile)
                    Spacer(modifier = Modifier.height(23.dp))
                }

                // Loop over list and create setting components
                items(1) { settingsComponentDatas.forEach{ componentData ->
                    SettingsComponent(componentData = componentData)

                    // Check for spacing
                    if(componentData.spaceAfter != 0.dp) {
                        Spacer(modifier = Modifier.height(componentData.spaceAfter))
                    }
                } }
            }

        }
    }
}