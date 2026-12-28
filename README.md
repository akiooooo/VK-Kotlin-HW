# VK Education // Kotlin // Домашние задания

- [hw1](hw1/src/main/java/com/akio/app01/MainActivity.kt) - Сетка чисел: Кнопка Add Item добавляет следующее число. В книжной ориентации три столбца, в альбомной четыре.
- [hw2](hw2/src/main/java/com/akio/hw2/) - Фотогалерея: Снимки из [Picsum](https://picsum.photos/) загружаются по 20 штук. Нажмите на фото, чтобы узнать его номер.
- [hw3](hw3/src/main/java/com/akio/hw3/) - Pledge: Список проектов и карточка по [макету в Figma](https://www.figma.com/proto/82NMte01mC2WktiyWQGHH6/%D0%94%D0%977?node-id=8222-820&scaling=scale-down&starting-point-node-id=8222%3A820&show-proto-sidebar=1). Данные лежат в [Project.kt](hw3/src/main/java/com/akio/hw3/Project.kt). Избранное сохраняется на телефоне. Реальных платежей нет.

## Запуск

1. Откройте корень репозитория в Android Studio. Выберите модуль `hw1`, `hw2` или `hw3` и нажмите Run.

2. Для сборки нужен Android SDK 37. Приложения работают на Android 7.0 и новее. Для загрузки фото нужен интернет.

3. Собрать все три APK можно командой `./gradlew assembleDebug`. В Windows используйте `.\gradlew.bat assembleDebug`.
