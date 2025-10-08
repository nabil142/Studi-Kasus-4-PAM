package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.filkom.mycv2.UserViewModel

@Composable
fun DetailScreen(
    viewModel: UserViewModel,
    onDaftar: () -> Unit
) {
    val user = viewModel.user.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "DETAIL",
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Text(
            text = "NIM: ${user.nim}",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 10.dp)
        )
        Text(
            text = "Nama: ${user.nama}",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 10.dp)
        )
        Text(
            text = "Email: ${user.email}",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 10.dp)
        )
        Text(
            text = "Alamat: ${user.alamat}",
            fontSize = 14.sp,
            modifier = Modifier.padding(vertical = 10.dp)
        )

        Button(
            onClick = onDaftar,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("DAFTAR")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailPreview() {
    // Dummy ViewModel untuk preview (tidak error)
    val dummyViewModel = UserViewModel().apply {
        setUser("225150400111000", "Nabil Athaya", "nabil@gmail.com", "Malang")
    }
    DetailScreen(viewModel = dummyViewModel, onDaftar = {})
}
