package com.example.animeapp.presentation.ui.screens;

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.animeapp.domain.model.Anime

@Composable
fun MyListScreen(
        savedAnime: List<Anime>,
        onAnimeClick: (Anime) -> Unit
) {
        if (savedAnime.isEmpty()) {
                Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                ){
                        Text("Список пуст", style = MaterialTheme.typography.bodyMedium)
                }
        } else {
                LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                        items(savedAnime) { anime ->
                                Row(
                                        modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { onAnimeClick(anime) }
                                                .padding(vertical = 8.dp)
                                ) {
                                        Text(
                                                text = anime.title,
                                                style = MaterialTheme.typography.titleMedium
                                        )
                                }
                        }
                }
        }
}