package com.example.learning.ui.screen

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

data class CardItem(
    @DrawableRes val imageResource: Int,
    val title: String,
    val description: String
)

// Замените android.R.drawable... на свои картинки из res/drawable (например, R.drawable.pic_1)
val sampleCards = listOf(
    CardItem(android.R.drawable.ic_menu_gallery, "Элемент 1", "Описание первого элемента списка"),
    CardItem(android.R.drawable.ic_menu_camera, "Элемент 2", "Описание второго элемента списка"),
    CardItem(android.R.drawable.ic_menu_compass, "Элемент 3", "Описание третьего элемента списка"),
    CardItem(android.R.drawable.ic_menu_mapmode, "Элемент 4", "Описание четвёртого элемента списка"),
    CardItem(android.R.drawable.ic_menu_myplaces, "Элемент 5", "Описание пятого элемента списка")
)

@Composable
fun ListScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(items = sampleCards) { item ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = item.imageResource),
                        contentDescription = item.title,
                        modifier = Modifier
                            .size(110.dp)
                            .clip(MaterialTheme.shapes.large),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}