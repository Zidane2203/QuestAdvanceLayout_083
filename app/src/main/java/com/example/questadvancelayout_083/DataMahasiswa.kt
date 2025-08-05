package com.example.questadvancelayout_083

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width

lateinit var contentAlignment: Alignment

@Composable
fun DataMahasiswaScreen(modifier: Modifier.Companion) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = modifier.height(24.dp))

        Text(
            text = "Data Mahasiswa",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color = Color.Magenta
        )

        Spacer(modifier = modifier.height(24.dp))

        Text(
            text = "Teknologi Informasi",
            fontSize = 20.sp,
            color = Color.Black
        )
        Spacer(modifier = modifier.height(24.dp))

        MahasiswaItem(
            imageId = R.drawable.frost,
            nama = "Yusuf Zidane Rukmanda",
            telp = "+628765432123"
        )
        Spacer(modifier = modifier.height(16.dp))
        MahasiswaItem(
            imageId = R.drawable.umy,
            nama = "Proselyte",
            telp = "+628765432456"
        )
        Spacer(modifier = modifier.height(24.dp))

        Text(
            text = "© 20190140083 YusufZidaneR22",
            fontSize = 12.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun MahasiswaItem(imageId: Int, nama: String, telp: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = imageId),
            contentDescription = nama,
            modifier = Modifier
                .height(80.dp)
                .width(80.dp),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.padding(start = 16.dp)
        ) {
            Text(
                text = nama,
                fontSize = 20.sp,
                fontFamily = FontFamily.Cursive
            )
            Text(
                text = "Tlp :",
                fontSize = 14.sp
            )
            Text(
                text = telp,
                fontSize = 14.sp,
                color = Color.Blue
            )
        }
    }
}
