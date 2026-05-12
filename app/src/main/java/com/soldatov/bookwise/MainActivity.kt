package com.soldatov.bookwise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BookWiseApp() }
    }
}

data class Book(
    val title: String,
    val author: String,
    val genre: String,
    val progress: Int,
    val mood: String,
    val minutes: Int,
    val rating: Double
)

private val books = listOf(
    Book("Атлант расправил плечи", "Айн Рэнд", "Бизнес", 62, "сильная героиня", 420, 4.8),
    Book("1984", "Джордж Оруэлл", "Антиутопия", 45, "мрачная классика", 260, 4.7),
    Book("Мастер и Маргарита", "М. Булгаков", "Классика", 82, "мистика", 510, 4.9),
    Book("Sapiens", "Юваль Ной Харари", "Нон-фикшн", 25, "история людей", 190, 4.6),
    Book("К себе нежно", "Ольга Примаченко", "Психология", 70, "спокойствие", 230, 4.5),
    Book("Дюна", "Фрэнк Герберт", "Фантастика", 12, "большой мир", 120, 4.8)
)

@Composable
fun BookWiseApp() {
    var selected by remember { mutableStateOf(books.first()) }
    MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF6D4AFF), secondary = Color(0xFFFFB703))) {
        Surface(color = Color(0xFFF7F5FF)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item { Header() }
                item { ProfileCard() }
                item { SectionTitle("Последнее открывала") }
                item { LastOpened(book = selected) }
                item { SectionTitle("Подборка под вкус") }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(books) { book -> BookChip(book, selected == book) { selected = book } }
                    }
                }
                item { SectionTitle("Аналитика чтения") }
                item { AnalyticsPanel() }
                item { SectionTitle("Все рекомендации") }
                items(books) { book -> BookRow(book) { selected = book } }
            }
        }
    }
}

@Composable
private fun Header() {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            Text("BookWise", fontSize = 32.sp, fontWeight = FontWeight.Black, color = Color(0xFF251858))
            Text("выбор книг и личная аналитика", color = Color(0xFF746A9B))
        }
        Text("☰", fontSize = 28.sp)
    }
}

@Composable
private fun ProfileCard() {
    Card(shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(containerColor = Color.Transparent)) {
        Box(
            Modifier.fillMaxWidth().background(
                Brush.linearGradient(listOf(Color(0xFF6D4AFF), Color(0xFFB86BFF))), RoundedCornerShape(28.dp)
            ).padding(22.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Личный кабинет", color = Color.White.copy(.75f), fontSize = 14.sp)
                Text("Анна, сегодня идеально зайдёт фантастика или психология", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Pill("Любит: классика")
                    Pill("Цель: 20 мин/день")
                }
            }
        }
    }
}

@Composable private fun Pill(text: String) { Text(text, color = Color.White, modifier = Modifier.background(Color.White.copy(.18f), RoundedCornerShape(50)).padding(horizontal = 12.dp, vertical = 7.dp)) }

@Composable
private fun LastOpened(book: Book) {
    Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(book.title, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF251858))
            Text("${book.author} • ${book.genre} • ${book.mood}", color = Color(0xFF746A9B))
            LinearProgressIndicator(progress = { book.progress / 100f }, modifier = Modifier.fillMaxWidth().height(9.dp), color = Color(0xFF6D4AFF), trackColor = Color(0xFFE7E0FF))
            Text("Прочитано ${book.progress}% • ${book.minutes} минут в книге • рейтинг ${book.rating}", color = Color(0xFF4B3D78))
        }
    }
}

@Composable
private fun BookChip(book: Book, active: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier.width(178.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = if (active) Color(0xFF251858) else Color.White)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(book.genre, color = if (active) Color(0xFFFFD166) else Color(0xFF6D4AFF), fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text(book.title, color = if (active) Color.White else Color(0xFF251858), fontWeight = FontWeight.Bold)
            Text("★ ${book.rating}", color = if (active) Color.White.copy(.75f) else Color(0xFF746A9B))
        }
    }
}

@Composable
private fun AnalyticsPanel() {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        StatCard("Любимый жанр", "Классика", "38%", Modifier.weight(1f))
        StatCard("Серия", "9 дней", "+3", Modifier.weight(1f))
        StatCard("Темп", "42 мин", "день", Modifier.weight(1f))
    }
}

@Composable
private fun StatCard(title: String, value: String, sub: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, color = Color(0xFF746A9B), fontSize = 12.sp)
            Text(value, color = Color(0xFF251858), fontWeight = FontWeight.Black, fontSize = 18.sp)
            Text(sub, color = Color(0xFF6D4AFF), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun BookRow(book: Book, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(book.title, fontWeight = FontWeight.Bold, color = Color(0xFF251858))
                Text("${book.author} • ${book.genre}", color = Color(0xFF746A9B))
            }
            Text("${book.progress}%", color = Color(0xFF6D4AFF), fontWeight = FontWeight.Black)
        }
    }
}

@Composable private fun SectionTitle(text: String) { Text(text, fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color(0xFF251858)) }

@Preview(showBackground = true)
@Composable
fun AppPreview() = BookWiseApp()
