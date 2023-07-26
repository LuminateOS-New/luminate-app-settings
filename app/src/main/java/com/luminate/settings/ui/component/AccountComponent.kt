package com.luminate.settings.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.unit.dp
import com.luminate.settings.R

@Composable
fun AccountComponent(name: String, picture: Int){
    Card(
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary)
    ) {
        Box( modifier = Modifier
            .padding(13.dp)
        ){
            Row(verticalAlignment = Alignment.CenterVertically){
                //profile pic
                Card(
                    shape = RoundedCornerShape(100.dp)
                ) {
                    Image(painter = painterResource(id = picture), contentDescription = null, modifier = Modifier.
                    size(52.dp, 52.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                //name and luminate acc text
                Column(
                    verticalArrangement = Arrangement.Center,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = name,  style = MaterialTheme.typography.headlineMedium.copy(platformStyle = PlatformTextStyle(includeFontPadding = false)), color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(6.dp))
                        Image(painter = painterResource(id = R.drawable.luminateicon), contentDescription = null, modifier = Modifier.
                        size(14.dp, 14.dp))
                    }
                    Text(text = "Luminate Account", style = MaterialTheme.typography.labelSmall.copy(platformStyle = PlatformTextStyle(includeFontPadding = false)), color = MaterialTheme.colorScheme.tertiary)
                }
                Spacer(modifier = Modifier.weight(1f))
                Icon(painter = painterResource(R.drawable.arrow), tint = MaterialTheme.colorScheme.tertiary, contentDescription = null, modifier = Modifier
                    .size(20.dp, 20.dp)
                )
            }
        }
    }
}