package com.akio.hw3

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProjectScreen(
    project: Project,
    favorite: Boolean,
    supported: Boolean,
    onFavorite: () -> Unit,
    onSupport: () -> Unit,
    onBack: () -> Unit
) {
    var showSupport by remember { mutableStateOf(false) }
    var showForecast by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().background(Plum).padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(painterResource(R.drawable.back), "Назад", tint = Color.White)
            }
            Text(project.name, Modifier.weight(1f).padding(start = 4.dp),
                color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Medium)
            FavoriteButton(favorite, onFavorite, Color.White)
        }

        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(12.dp))
            ProjectCover(project, large = true)
            Text(project.title, Modifier.padding(top = 10.dp, bottom = 20.dp),
                fontSize = 23.sp, lineHeight = 28.sp, fontWeight = FontWeight.SemiBold)
            AuthorRow(project)
            Row(
                Modifier.fillMaxWidth().padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("${formatAmount(project.collected)} TON", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                Text("Сбор ${project.progress}%", color = Purple, fontWeight = FontWeight.Medium)
            }
            FundingBar(project.progress)
            Text("Цель сбора ${formatAmount(project.goal)} TON",
                Modifier.padding(vertical = 8.dp), color = Grey, fontSize = 13.sp)

            Column(Modifier.fillMaxWidth().background(Lavender, RoundedCornerShape(16.dp)).padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ForecastLogo()
                    Text("Прогноз Pledge", Modifier.padding(start = 8.dp), fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
                Row(Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("${project.forecast}%", fontSize = 32.sp, fontWeight = FontWeight.SemiBold, color = Purple)
                    Text("Шанс выполнить\nобещания", Modifier.padding(start = 22.dp), fontSize = 13.sp, lineHeight = 17.sp)
                }
                Text(project.forecastReason, color = Grey, fontSize = 13.sp, lineHeight = 18.sp)
                Row(
                    Modifier.fillMaxWidth().clickable { showForecast = !showForecast }.padding(top = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(if (showForecast) "Скрыть" else "Что влияет на прогноз?",
                        Modifier.weight(1f), color = Purple, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Icon(painterResource(R.drawable.chevron), null, Modifier.size(16.dp), tint = Purple)
                }
                if (showForecast) {
                    Text("Важны опыт автора и то, что уже готово. На прогноз также влияют сроки поставки.",
                        Modifier.padding(top = 8.dp), color = Grey, fontSize = 13.sp, lineHeight = 18.sp)
                }
            }

            Section("О проекте", project.description)
            Section("Что вы получите", project.reward)
            Section("Сколько спишется", "Нисколько. Это учебная версия.")
        }

        Button(
            onClick = { showSupport = true },
            enabled = !supported,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp).heightIn(min = 52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Plum, contentColor = Lime)
        ) {
            Text(if (supported) "Вы поддержали проект" else "Поддержать проект", fontSize = 15.sp)
        }
    }

    if (showSupport) {
        AlertDialog(
            onDismissRequest = { showSupport = false },
            title = { Text("Поддержать «${project.name}»?") },
            text = { Text("Проект появится в разделе «Участие». Деньги не спишутся.") },
            confirmButton = {
                TextButton(onClick = {
                    onSupport()
                    showSupport = false
                }) { Text("Поддержать") }
            },
            dismissButton = { TextButton(onClick = { showSupport = false }) { Text("Отмена") } }
        )
    }
}

@Composable
private fun Section(title: String, description: String) {
    Text(title, Modifier.padding(top = 16.dp, bottom = 4.dp), fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
    Text(description, color = Grey, fontSize = 14.sp, lineHeight = 20.sp)
}
