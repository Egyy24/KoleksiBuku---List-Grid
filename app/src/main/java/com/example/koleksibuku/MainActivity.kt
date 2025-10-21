package com.example.koleksibuku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.koleksibuku.ui.theme.KoleksiBukuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KoleksiBukuTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    KoleksiBuku()
                }
            }
        }
    }
}

data class Buku(
    val judul: String,
    val penulis: String,
    val gambar: Int
)
val daftarBuku = listOf(
    Buku("Laut Bercerita", "Leila S. Chudori", R.drawable.buku1),
    Buku("Almond", "Shon Won-Pyung", R.drawable.buku2),
    Buku("Sang Penebus", "Wally Lamb", R.drawable.buku3)
)

@Composable
fun KoleksiBuku() {
    var bukuGrid by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { bukuGrid = !bukuGrid },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(if (bukuGrid) "List" else "Grid")
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (bukuGrid) {
            GridBuku(daftarBuku)
        } else {
            ListBuku(daftarBuku)
        }
    }
}

//List
@Composable
fun ListBuku(bukuList: List<Buku>) {
    LazyColumn {
        items(bukuList) { buku ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = buku.gambar),
                        contentDescription = buku.judul
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(buku.judul)
                        Text(buku.penulis)
                    }
                }
            }
        }
    }
}

//Grid
@Composable
fun GridBuku(bukuList: List<Buku>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.padding(6.dp)
    ) {
        items(bukuList) { buku ->
            Surface(
                modifier = Modifier
                    .padding(6.dp)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = buku.gambar),
                        contentDescription = buku.judul
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(buku.judul, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}