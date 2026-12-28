# Домашнее задание № 3 // Pledge

По [макету в Figma](https://www.figma.com/proto/82NMte01mC2WktiyWQGHH6/%D0%94%D0%977?node-id=8222-820&scaling=scale-down&starting-point-node-id=8222%3A820&show-proto-sidebar=1) я сверстал на Jetpack Compose два экрана. На главном экране есть фильтр по категориям и поиск по названию или автору. Можно нажать на карточку, чтобы открыть описание и посмотреть, сколько денег уже собрали. Стрелка вверху возвращает на то же место в списке.

Оба экрана берут данные из трёх объектов `Project` в [Project.kt](src/main/java/com/akio/hw3/Project.kt). Например, студия Northform собрала на Luma 2 680 из 4 000 TON. Приложение само считает процент сбора (67%). Прогноз (82%) я задал отдельно.

Нажмите на сердечко, чтобы добавить проект в избранное. Приложение хранит список на телефоне в `SharedPreferences`, поэтому он сохраняется после перезапуска.

Приложение работает без интернета. Если подтвердить поддержку, проект появится во вкладке «Участие». Деньги не спишутся.

## Как запустить

Для сборки нужен Android SDK 37. Откройте корневую папку репозитория в Android Studio, выберите модуль `hw3` и нажмите Run.

## Экраны

<img src="../docs/pledge-list.png" alt="Каталог проектов" width="260"> <img src="../docs/pledge-detail.png" alt="Страница Luma" width="260">

[Код списка](src/main/java/com/akio/hw3/ProjectsScreen.kt) · [Страница проекта](src/main/java/com/akio/hw3/ProjectScreen.kt) · [Тесты](src/androidTest/java/com/akio/hw3/PledgeTest.kt)
