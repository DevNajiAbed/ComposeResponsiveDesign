package com.naji.responsivedesign

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.naji.responsivedesign.ui.theme.ResponsiveDesignTheme
import com.naji.responsivedesign.util.DeviceConfiguration

@Composable
fun SmartWatchScreen(
    modifier: Modifier = Modifier
) {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    when (val deviceConfiguration = DeviceConfiguration.fromWindowSizeClass(windowSizeClass)) {
        DeviceConfiguration.MOBILE_PORTRAIT,
        DeviceConfiguration.TABLET_PORTRAIT -> {
            Column(
                modifier = modifier
                    .padding(horizontal = 8.dp)
                    .padding(top = 16.dp, bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SmartWatchImage(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                )
                SmartWatchDetails(
                    modifier = Modifier
                        .weight(1f),
                    deviceConfiguration = deviceConfiguration
                )
            }
        }

        DeviceConfiguration.MOBILE_LANDSCAPE,
        DeviceConfiguration.TABLET_LANDSCAPE,
        DeviceConfiguration.DESKTOP -> {
            Row(
                modifier = Modifier
                    .padding(end = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SmartWatchImage(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )
                SmartWatchDetails(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .consumeWindowInsets(WindowInsets.statusBars)
                        .navigationBarsPadding()
                        .padding(top = 24.dp, bottom = 24.dp),
                    deviceConfiguration = deviceConfiguration
                )
            }
        }
    }
}

@Composable
fun SmartWatchDetails(
    modifier: Modifier = Modifier,
    deviceConfiguration: DeviceConfiguration
) {
    Column(
        modifier = modifier
            .padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Chronos Active X",
                color = Color.Black,
                fontSize = when (deviceConfiguration) {
                    DeviceConfiguration.MOBILE_PORTRAIT, DeviceConfiguration.MOBILE_LANDSCAPE -> 32.sp
                    DeviceConfiguration.TABLET_PORTRAIT, DeviceConfiguration.TABLET_LANDSCAPE -> 60.sp
                    else -> 80.sp
                },
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Stay ahead with real-time health monitoring, built-in GPS, and seamless notification sync. The durable, water-resistant design ensures you're ready for any adventure.",
                fontSize = when (deviceConfiguration) {
                    DeviceConfiguration.MOBILE_PORTRAIT, DeviceConfiguration.MOBILE_LANDSCAPE -> 24.sp
                    DeviceConfiguration.TABLET_PORTRAIT, DeviceConfiguration.TABLET_LANDSCAPE -> 48.sp
                    else -> 68.sp
                },
                color = Color.Black.copy(0.5f),
                textAlign = TextAlign.Start,
                lineHeight = when (deviceConfiguration) {
                    DeviceConfiguration.MOBILE_PORTRAIT,
                    DeviceConfiguration.MOBILE_LANDSCAPE -> TextUnit.Unspecified
                    DeviceConfiguration.TABLET_PORTRAIT,
                    DeviceConfiguration.TABLET_LANDSCAPE -> 50.sp
                    DeviceConfiguration.DESKTOP -> 70.sp
                }
            )
        }
        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth(),
            contentPadding = PaddingValues(vertical = 24.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF287CEA)
            )
        ) {
            Text(
                text = "Buy Now - $299",
                fontSize = when (deviceConfiguration) {
                    DeviceConfiguration.MOBILE_PORTRAIT, DeviceConfiguration.MOBILE_LANDSCAPE -> 24.sp
                    DeviceConfiguration.TABLET_PORTRAIT, DeviceConfiguration.TABLET_LANDSCAPE -> 48.sp
                    else -> 68.sp
                }
            )
        }
    }
}

@Composable
private fun SmartWatchImage(
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(R.drawable.smart_watch),
        contentDescription = "Smart Watch",
        modifier = modifier,
        contentScale = ContentScale.Crop
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewSmartWatchScreenInPortrait() {
    ResponsiveDesignTheme {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            SmartWatchScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Preview(showSystemUi = true, device = "spec:parent=pixel_5,orientation=landscape")
@Composable
private fun PreviewSmartWatchScreenInLandscape() {
    ResponsiveDesignTheme {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            SmartWatchScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Preview(showSystemUi = true, device = "spec:parent=pixel_tablet,orientation=portrait")
@Composable
private fun PreviewSmartWatchScreenInTabletPortrait() {
    ResponsiveDesignTheme {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            SmartWatchScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Preview(showSystemUi = true, device = "id:pixel_tablet")
@Composable
private fun PreviewSmartWatchScreenInTabletLandscape() {
    ResponsiveDesignTheme {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            SmartWatchScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Preview(showSystemUi = true, device = "id:desktop_large")
@Composable
private fun PreviewSmartWatchScreenInLargeDesktop() {
    ResponsiveDesignTheme {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
            SmartWatchScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}
