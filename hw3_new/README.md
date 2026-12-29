# PledgeTeam

Учебное Android-приложение о краудфандинге. В каталоге можно найти проект по названию или автору, посмотреть прогресс сбора и сохранить понравившуюся кампанию в избранное. Учебный взнос в TON меняет баланс кошелька и появляется во вкладке «Участие».

## Как запустить

Откройте в Android Studio папку с [settings.gradle.kts](settings.gradle.kts) и запустите модуль `app`. Для сборки нужен Android SDK 37. Приложение работает на Android 7.0 (API 24) и новее.

## Как устроен проект

Экраны написаны на Kotlin с Jetpack Compose и Material 3. За переходы отвечает Navigation Compose. Модель каталога загружает [catalog.json](app/src/main/assets/catalog.json) в корутине и передаёт состояние экранам через StateFlow. Избранное и учебные взносы хранятся на устройстве в SharedPreferences.

## Тесты

Для запуска тестов каталога выполните команду в PowerShell из папки проекта.

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

Флаг `-PuiTests` добавляет проверки интерфейса на Robolectric.

```powershell
.\gradlew.bat -PuiTests :app:testDebugUnitTest
```
