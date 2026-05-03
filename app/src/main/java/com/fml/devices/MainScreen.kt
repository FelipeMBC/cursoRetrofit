package com.fml.devices

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fml.devices.ui.theme.DevicesTheme
import com.fml.devices.ui.theme.Typography

@Composable
fun MainView(modifier: Modifier, devices: List<Device>){
    Column(modifier) {
        Text(
            text = "Comprar",
            modifier = modifier.background(Color.White).padding(10.dp).fillMaxWidth(),
            style = Typography.displayMedium,
            textAlign = TextAlign.Center
        )


        LazyColumn {
            items(devices.size) { index ->
                DeviceItemView(devices[index])

            }

        }
    }

}

@Preview(showBackground = true, showSystemUi = true )
@Composable
fun MainPreview() {
    DevicesTheme {
        MainView(Modifier.padding(top = 24.dp), listOf(
            Device(1,"Nexus",Specs("Blue", "64 GB", "para siempre","y por siempre", 33.3)),
            Device(2,"Galaxy",Specs("Blue", "64 GB", "para siempre", "ya te dije po", 33.3))))

    }
}