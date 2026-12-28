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
        forecastReason = "У студии есть опыт и работающий образец. Срок поставки деталей пока не подтверждён.",
        description = "Luma меняет яркость в течение дня. Взносы пойдут на детали для первой партии ламп.",
        reward = "Ранний доступ к новостям проекта. Взнос не включает покупку светильника."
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
        forecastReason = "Команда уже провела пробные партии. Типография пока не назвала дату печати.",
        description = "Игроки вместе прокладывают маршрут через перевал. На собранные деньги студия напечатает карты и игровое поле.",
        reward = "Правила игры и набор карт для печати дома."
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
        forecastReason = "Группа закончила запись альбома. Стоимость тиража зависит от числа заказов.",
        description = "Группа «Эхо» собирает деньги на выпуск первой пластинки и печать конвертов.",
        reward = "Цифровая версия альбома за неделю до премьеры."
    )
)
