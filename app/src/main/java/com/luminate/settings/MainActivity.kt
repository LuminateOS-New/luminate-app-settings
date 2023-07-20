package com.luminate.settings

import android.annotation.SuppressLint
import android.content.Context.WIFI_SERVICE
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.icu.text.ListFormatter.Width
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.IntegerRes
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.luminate.settings.ui.theme.SettingsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            SettingsTheme {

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
                        //title bar
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(text = "Settings", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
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
                            item {
                                addListEntrys()
                            }
                        }


                    }
                }
            }
        }
    }
}

@Composable
fun addListEntrys(){
    AccountComponent(name = "Account name", picture = R.drawable.profile)
    Spacer(modifier = Modifier.height(23.dp))
    SettingsComponent(name = "WiFi", color = Color(0xFF1965F5), icon = R.drawable.network, switch = true, true, false,  )
    SettingsComponent(name = "Bluetooth", color = Color(0xFF1965F5), icon = R.drawable.bluetooth, switch = true, false, true, )
    Spacer(modifier = Modifier.height(23.dp))
    SettingsComponent(name = "Connected Devices", color = Color(0xFFF5CE19), icon = R.drawable.earphones, switch = false, true, false, )
    SettingsComponent(name = "Airplane Mode", color = Color(0xFFF5CE19), icon = R.drawable.plane, switch = true, false, true, )
    Spacer(modifier = Modifier.height(23.dp))
    SettingsComponent(name = "Display", color = Color(0xFF6EF556), icon = R.drawable.smartphone, switch = false, true, false, )
    SettingsComponent(name = "Wallpaper & Style", color = Color(0xFF6EF556), icon = R.drawable.paintbucket, switch = false, false, false, )
    SettingsComponent(name = "Home Screen", color = Color(0xFFB519F5), icon = R.drawable.homeicon, switch = false, false, false, )
    SettingsComponent(name = "Lock Screen", color = Color(0xFFB519F5), icon = R.drawable.lock, switch = false, false, true, )
    Spacer(modifier = Modifier.height(23.dp))
    SettingsComponent(name = "Notifications", color = Color(0xFFF44918), icon = R.drawable.notifications, switch = false, true, false, )
    SettingsComponent(name = "Sound", color = Color(0xFF5B18F4), icon = R.drawable.sound, switch = false, false, true, )
    Spacer(modifier = Modifier.height(23.dp))
    SettingsComponent(name = "Security and Privacy", color = Color(0xFF18B4F4), icon = R.drawable.shield, switch = false, true, false, )
    SettingsComponent(name = "Face & Fingerprint", color = Color(0xFF18B4F4), icon = R.drawable.fingerscan, switch = false, false, false, )
    SettingsComponent(name = "Emergency Features", color = Color(0xFFF44918), icon = R.drawable.warning, switch = false, false, true, )
    Spacer(modifier = Modifier.height(23.dp))
    SettingsComponent(name = "User Wellbeing", color = Color(0xFF18F5CE), icon = R.drawable.heart, switch = false, true, false, )
    SettingsComponent(name = "Device Care", color = Color(0xFF18F5CE), icon = R.drawable.chartcircle, switch = false, false, false, )
    SettingsComponent(name = "Apps", color = Color(0xFF18B4F4), icon = R.drawable.elements, switch = false, false, true, )
    Spacer(modifier = Modifier.height(23.dp))
    SettingsComponent(name = "Software Update", color = Color(0xFF5B18F4), icon = R.drawable.arrowcircledown, switch = false, true, false, )
    SettingsComponent(name = "About Device", color = Color(0xFF5A5A5A), icon = R.drawable.more, switch = false, false, true, )
    Spacer(modifier = Modifier.height(40.dp))
}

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


@Composable
fun SettingsComponent(name: String, color: Color, icon: Int, switch: Boolean, top: Boolean, bottom: Boolean){
    var topAmount = 10;
    var bottomAmount = 10;
    if (!top){topAmount = 0}
    if (!bottom){bottomAmount = 0}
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
                Icon(painter = painterResource(icon), tint = Color.White, contentDescription = null, modifier = Modifier
                    .size(25.dp, 25.dp)
                    .background(color = color)
                    .padding(4.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = name, style = MaterialTheme.typography.labelMedium.copy(platformStyle = PlatformTextStyle(includeFontPadding = false)), color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.weight(1f))
            if (!switch){
                Icon(painter = painterResource(R.drawable.arrow), tint = MaterialTheme.colorScheme.tertiary, contentDescription = null, modifier = Modifier
                    .size(20.dp, 20.dp)
                )
            }else{
                CustomSwitchButton(2.dp, 38.dp, 21.dp, false, name)
            }
        }
    }
}

@SuppressLint("RememberReturnType")
@Composable
fun CustomSwitchButton(
    switchPadding: Dp,
    buttonWidth: Dp,
    buttonHeight: Dp,
    value: Boolean,
    switchid: String
) {

    val switchSize by remember {
        mutableStateOf(buttonHeight-switchPadding*2)
    }

    val interactionSource = remember {
        MutableInteractionSource()
    }

    var switchClicked by remember {
        mutableStateOf(value)
    }

    var padding by remember {
        mutableStateOf(0.dp)
    }

    padding = if (switchClicked) buttonWidth-switchSize-switchPadding*2 else 0.dp

    val animateSize by animateDpAsState(
        targetValue = if (switchClicked) padding else 0.dp,
        tween(
            durationMillis = 100,
            delayMillis = 0,
            easing = LinearOutSlowInEasing
        )
    )

    Box(
        modifier = Modifier
            .width(buttonWidth)
            .height(buttonHeight)
            .clip(CircleShape)
            .background(if (switchClicked) Color(0xFF16E02A) else MaterialTheme.colorScheme.surface)
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) {

                switchClicked = !switchClicked
            }
    ){
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(switchPadding)) {

            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(animateSize)
                    .background(Color.Transparent)

            )

            Box(modifier = Modifier
                .size(switchSize)
                .clip(CircleShape)
                .shadow(
                    elevation = 1.dp,
                    shape = RoundedCornerShape(10.dp),
                    ambientColor = Color.Black,
                    spotColor = Color.Black
                )
                .background(Color.White)

            )

        }
    }

}


@Preview(showBackground = false)
@Composable
fun GreetingPreview() {
    SettingsTheme {

    }
}

@Preview(showBackground = false)
@Composable
fun AccountViewPreview() {
    SettingsTheme {
        AccountComponent(name = "Miles Esther", picture = R.drawable.bluetooth)
    }
}