package com.akio.hw3

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProjectsScreen(
    favorites: List<String>,
    supported: List<String>,
    onOpen: (String) -> Unit,
    onFavorite: (String) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("Все") }
    var tab by rememberSaveable { mutableStateOf("Главная") }
    var message by remember { mutableStateOf("") }
    val search = query.trim()
    val filtered = projects.filter { project ->
        val inTab = when (tab) {
            "Избранное" -> project.name in favorites
            "Участие" -> project.name in supported
            else -> true
        }
        val inCategory = category == "Все" || category == project.category
        val matches = project.name.contains(search, ignoreCase = true) ||
            project.author.contains(search, ignoreCase = true)
        inTab && inCategory && matches
    }

    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().background(Plum).padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painterResource(R.drawable.pledge), null, Modifier.size(34.dp))
            Text("Pledge", Modifier.weight(1f).padding(start = 8.dp), color = Color.White,
                fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
            Row(
                Modifier.clip(RoundedCornerShape(12.dp)).background(Color(0xFF503661))
                    .clickable { message = "В учебной версии подключить кошелёк нельзя." }.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.wallet), null, Modifier.size(20.dp), tint = Lime)
                Text("Кошелёк", Modifier.padding(start = 8.dp), color = Color.White, fontSize = 14.sp)
            }
        }

        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            Text(if (tab == "Главная") "Проекты для поддержки" else tab,
                Modifier.padding(top = 12.dp, bottom = 20.dp), fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Row(
                Modifier.fillMaxWidth().background(Color(0xFFE9E4EE), RoundedCornerShape(14.dp)).padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(painterResource(R.drawable.search), null, Modifier.size(20.dp), tint = Grey)
                BasicTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.weight(1f).padding(start = 12.dp),
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = Plum),
                    decorationBox = { field ->
                        if (query.isEmpty()) Text("Проект или автор", fontSize = 14.sp, color = Grey)
                        field()
                    }
                )
            }
            Row(Modifier.padding(top = 20.dp, bottom = 28.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (item in listOf("Все", "Дизайн", "Игры", "Музыка")) {
                    val active = category == item
                    Box(
                        Modifier.weight(1f).clip(CircleShape).background(if (active) Plum else Lavender)
                            .clickable { category = item }.padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(item, color = if (active) Color.White else Plum, fontSize = 13.sp)
                    }
                }
            }
            if (filtered.isEmpty()) Text("Здесь пока нет проектов", color = Grey)
            for (project in filtered) {
                ProjectCard(project, project.name in favorites,
                    onClick = { onOpen(project.name) },
                    onFavorite = { onFavorite(project.name) })
                Spacer(Modifier.height(32.dp))
            }
        }

        HorizontalDivider(color = Color(0xFFE9E4EE))
        Row(Modifier.padding(vertical = 8.dp)) {
            val tabs = listOf(
                "Главная" to R.drawable.home,
                "Участие" to R.drawable.layers,
                "Избранное" to R.drawable.heart,
                "Профиль" to R.drawable.profile
            )
            for ((name, icon) in tabs) {
                val active = tab == name
                Column(
                    Modifier.weight(1f).clickable {
                        if (name == "Профиль") {
                            message = "Вы вошли как гость. В избранном сейчас ${favorites.size}."
                        } else {
                            tab = name
                            query = ""
                            category = "Все"
                        }
                    },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(painterResource(icon), null,
                        Modifier.background(if (active) Lavender else Color.Transparent, CircleShape)
                            .padding(horizontal = 16.dp, vertical = 5.dp).size(21.dp),
                        tint = if (active) Purple else Grey)
                    Text(name, fontSize = 11.sp, color = if (active) Purple else Grey)
                }
            }
        }
    }

    if (message.isNotEmpty()) {
        AlertDialog(
            onDismissRequest = { message = "" },
            text = { Text(message) },
            confirmButton = { TextButton(onClick = { message = "" }) { Text("Закрыть") } }
        )
    }
}

@Composable
private fun ProjectCard(project: Project, favorite: Boolean, onClick: () -> Unit, onFavorite: () -> Unit) {
    Column(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Box {
            ProjectCover(project, large = false)
            Box(Modifier.align(Alignment.TopEnd).padding(8.dp).background(Color.White, CircleShape).size(38.dp)) {
                FavoriteButton(favorite, onFavorite)
            }
        }
        Text(project.title, Modifier.padding(top = 12.dp, bottom = 4.dp),
            fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        AuthorRow(project)
        Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f).padding(end = 14.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("${formatAmount(project.collected)} / ${formatAmount(project.goal)} TON",
                        Modifier.weight(1f), fontSize = 13.sp)
                    Text("Сбор ${project.progress}%", color = Purple, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
                Spacer(Modifier.height(8.dp))
                FundingBar(project.progress)
            }
            Row(
                Modifier.background(Lavender, RoundedCornerShape(14.dp)).padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ForecastLogo()
                Column(Modifier.padding(horizontal = 8.dp)) {
                    Text("Прогноз", fontSize = 11.sp, lineHeight = 14.sp)
                    Text("${project.forecast}%", fontSize = 16.sp, lineHeight = 20.sp,
                        fontWeight = FontWeight.SemiBold, color = Purple)
                }
                Icon(painterResource(R.drawable.chevron), null, Modifier.size(14.dp).rotate(90f), tint = Purple)
            }
        }
    }
}
