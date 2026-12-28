package com.akio.hw3

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

val Plum = Color(0xFF2E1B3C)
val Purple = Color(0xFF673C98)
val Lavender = Color(0xFFF0EAFB)
val Lime = Color(0xFFE2FF92)
val Grey = Color(0xFF625C69)

fun formatAmount(amount: Int): String = String.format(Locale.forLanguageTag("ru-RU"), "%,d", amount)

@Composable
fun ProjectCover(project: Project, large: Boolean) {
    Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))) {
        Image(
            painter = painterResource(project.cover),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().aspectRatio(if (large) 2f else 3.25f),
            contentScale = ContentScale.Crop
        )
        Column(Modifier.padding(16.dp)) {
            Text(project.name, color = Color.White, fontSize = if (large) 34.sp else 26.sp,
                fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(if (large) 22.dp else 6.dp))
            Text(project.type, color = Color.White, fontSize = 13.sp, lineHeight = 17.sp)
        }
    }
}

@Composable
fun FavoriteButton(favorite: Boolean, onClick: () -> Unit, color: Color = Plum) {
    IconButton(onClick = onClick) {
        Icon(
            painterResource(if (favorite) R.drawable.favorite else R.drawable.heart),
            contentDescription = if (favorite) "Убрать из избранного" else "В избранное",
            modifier = Modifier.size(21.dp),
            tint = color
        )
    }
}

@Composable
fun AuthorRow(project: Project) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(project.author, color = Grey, fontSize = 13.sp, modifier = Modifier.weight(1f, fill = false))
        Icon(painterResource(R.drawable.star), null, Modifier.size(15.dp), tint = Purple)
        Text(project.rating, color = Grey, fontSize = 13.sp)
        Text(project.portfolio, color = Grey, fontSize = 13.sp)
    }
}

@Composable
fun FundingBar(progress: Int) {
    Row(Modifier.fillMaxWidth().height(8.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        repeat(20) { index ->
            val fill = ((progress - index * 5) / 5f).coerceIn(0f, 1f)
            Box(Modifier.weight(1f).fillMaxHeight().background(Color(0xFFE5E1EA))) {
                Box(Modifier.fillMaxWidth(fill).fillMaxHeight().background(Purple))
            }
        }
    }
}

@Composable
fun ForecastLogo() {
    Image(
        painterResource(R.drawable.pledge), null,
        Modifier.size(26.dp).background(Plum, RoundedCornerShape(7.dp)).padding(3.dp)
    )
}
