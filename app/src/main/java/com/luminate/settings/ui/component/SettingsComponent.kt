package com.luminate.settings.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.unit.dp
import com.luminate.settings.R
import com.luminate.settings.component.SettingsComponentData

@Composable
fun SettingsComponent(componentData: SettingsComponentData){
    var topAmount = 10;
    var bottomAmount = 10;
    if (!componentData.top) {topAmount = 0}
    if (!componentData.bottom) {bottomAmount = 0}

    Card (
        shape = RoundedCornerShape(
            topStart = topAmount.dp,
            topEnd = topAmount.dp,
            bottomStart = bottomAmount.dp,
            bottomEnd = bottomAmount.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary
        )
    ){
        Row (
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(10.dp)
        ) {
            Card (
                shape = RoundedCornerShape(4.dp)
            ){
                Icon(painter = painterResource(componentData.icon), tint = Color.White, contentDescription = null, modifier = Modifier
                    .size(25.dp, 25.dp)
                    .background(color = componentData.color)
                    .padding(4.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = componentData.name, style = MaterialTheme.typography.labelMedium.copy(platformStyle = PlatformTextStyle(includeFontPadding = false)), color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.weight(1f))
            if (!componentData.switch) {
                Icon(painter = painterResource(R.drawable.arrow), tint = MaterialTheme.colorScheme.tertiary, contentDescription = null, modifier = Modifier
                    .size(20.dp, 20.dp)
                )
            }
            else {
                CustomSwitchButton(2.dp, 38.dp, 21.dp, false, componentData.name)
            }
        }
    }
}
