package com.fml.devices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fml.devices.ui.theme.DevicesTheme
import com.fml.devices.ui.theme.Typography

@Composable
fun DeviceItemView(device: Device){
    Row(verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(end = 16.dp, top = 7.dp, bottom = 8.dp)) {
        Icon(imageVector = Icons.Default.Phone,
            contentDescription = "Icono",
        modifier = Modifier.padding(start = 16.dp, end = 16.dp))
        Column {
            Text(text = device.name,
                style = Typography.headlineMedium
            )
            if (device.data?.color != null){
                Text(text = "Color del disp: ${device.data?.color}",
                    style = Typography.bodyMedium)
            }else{
                Text(text = "Color no disponible",
                    style = Typography.bodyMedium)
            }
            if (device.data?.capacity != null){
                Text(text = "Capacitadad ${device.data?.capacity}",
                    style = Typography.bodyMedium)
            }else{
                Text(text = "Capacitadad no disponible",
                    style = Typography.bodyMedium)
            }
            if (device.data?.description != null){
                Text(text = "Descripcion: ${device.data?.description}",
                    style = Typography.bodyMedium)
            }else{
                Text(text = "Descripcion no disponible",
                    style = Typography.bodyMedium)
            }
            if (device.data?.generation != null){
                Text(text = "Generacion: ${device.data?.generation}",
                    style = Typography.bodyMedium)
            }
            else{
                Text(text = "Generacion no disponible",
                    style = Typography.bodyMedium)
            }
            if (device.data?.price != null){
                Text(text = "Precio: ${device.data?.price}",
                    style = Typography.bodyMedium)
            }else{
                Text(text = "Agotado")
            }

            HorizontalDivider()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DeviceItemPreview(){
    DevicesTheme {
        DeviceItemView(device = Device(1,
            "Nexus",
            Specs("ANEGRAO", "64 GB", "2", "test", 33.3)))
    }
}

