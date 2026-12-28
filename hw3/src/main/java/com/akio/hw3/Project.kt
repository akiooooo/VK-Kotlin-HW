package com.akio.hw3

data class Project(
    val name: String,
    val category: String,
    val type: String,
    val cover: Int,
    val title: String,
    val author: String,
    val rating: String,
    val portfolio: String,
    val collected: Int,
    val goal: Int,
    val forecast: Int,
    val forecastReason: String,
    val description: String,
    val reward: String
) {
    val progress: Int
        get() = collected * 100 / goal
}

val projects = listOf(
    Project(
        name = "Luma",
        category = "Дизайн",
        type = "Адаптивный\nсветильник",
        cover = R.drawable.luma,
        title = "Свет, который адаптируется",
        author = "Студия Northform",
        rating = "4,8",
        portfolio = "26 проектов",
        collected = 2680,
        goal = 4000,
        forecast = 82,
        forecastReason = "У студии есть опыт и работающий образец. Пока неизвестно, когда придут детали.",
        description = "Luma меняет яркость в течение дня. Взносы пойдут на детали для первой партии ламп.",
        reward = "Вы узнаете новости проекта раньше остальных. Светильник нужно покупать отдельно."
    ),
    Project(
        name = "Перевал",
        category = "Игры",
        type = "Настольная игра",
        cover = R.drawable.mountains,
        title = "Экспедиция в горы",
        author = "Студия «Тропа»",
        rating = "4,6",
        portfolio = "8 проектов",
        collected = 930,
        goal = 1500,
        forecast = 74,
        forecastReason = "Команда уже сыграла несколько пробных партий. Типография пока не назвала дату печати.",
        description = "Игроки вместе прокладывают маршрут через перевал. На собранные деньги студия напечатает карты и игровое поле.",
        reward = "Правила игры и карты, которые можно распечатать дома."
    ),
    Project(
        name = "Эхо",
        category = "Музыка",
        type = "Альбом на виниле",
        cover = R.drawable.vinyl,
        title = "Первый тираж на виниле",
        author = "Группа «Эхо»",
        rating = "4,9",
        portfolio = "3 проекта",
        collected = 360,
        goal = 800,
        forecast = 58,
        forecastReason = "Группа уже записала альбом. Цена тиража зависит от числа заказов.",
        description = "Группа «Эхо» собирает деньги, чтобы выпустить первую пластинку и напечатать конверты.",
        reward = "Цифровая версия альбома за неделю до премьеры."
    )
)
