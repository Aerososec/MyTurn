# Мой ход · MyTurn

Офлайн-помощник для игрока в D&D за обычным столом. Игрок бросает настоящие кубики, а приложение будет подсказывать, что прибавить к броску и откуда берутся числа.

**Статус проекта** — работает предварительный расчёт атаки плута второго уровня с рапирой. Перед боем можно сверить модификатор Ловкости с листом персонажа и изменить его кнопками «−» и «+» от −5 до +5. При новом запуске открывается исходный пример.

## Как проверить расчёт

При Ловкости +3 и владении оружием +2 карточка показывает `d20 + 5` и `1d8 + 3`. Нажми «−» один раз. Получится `d20 + 4` и `1d8 + 2`. На узком экране открой «Откуда эти числа?». На широком разбор виден справа. Владение влияет только на попадание.

## Устройство проекта

Android и Desktop JVM используют общий интерфейс на Compose Multiplatform. Каждый клиент запускается самостоятельно.

| Модуль | Назначение |
| --- | --- |
| [shared](shared/src/commonMain) | Общий Kotlin-код, Compose UI и ресурсы |
| [androidApp](androidApp/src/main) | Android-приложение с минимальным API 26 |
| [desktopApp](desktopApp/src/main) | Оконное приложение для JVM |
| [webApp](webApp/src/webMain) | Дополнительные сборки JS и Wasm вне первой версии |

Карточка использует MVI и однонаправленный поток данных. [MyTurnApp](shared/src/commonMain/kotlin/app/myturn/companion/MyTurnApp.kt) связывает кнопки «−» и «+» с действиями [AttackIntent](shared/src/commonMain/kotlin/app/myturn/companion/presentation/attack/AttackIntent.kt). В [AttackViewModel](shared/src/commonMain/kotlin/app/myturn/companion/presentation/attack/AttackViewModel.kt) метод `onIntent` передаёт текущее состояние и действие в чистую функцию `reduce`. Она проверяет границы модификатора и при изменении персонажа пересчитывает обе формулы через [AttackCalculator](shared/src/commonMain/kotlin/app/myturn/companion/domain/AttackCalculator.kt). Экран получает обновлённый `AttackUiState` через `StateFlow`.

## Сборка и запуск

Открой корень проекта в Android Studio. Для сборки нужны JDK 21 и Android SDK Platform 37.1. Укажи расположение SDK через Android Studio или переменную окружения `ANDROID_HOME`. Версии зависимостей находятся в [каталоге версий](gradle/libs.versions.toml). В проекте есть Gradle Wrapper.

Команды для PowerShell из корня проекта.

| Действие | Команда |
| --- | --- |
| Собрать отладочный APK | `.\gradlew.bat :androidApp:assembleDebug` |
| Запустить Desktop | `.\gradlew.bat :desktopApp:run` |
| Запустить общие тесты на JVM и Android Host | `.\gradlew.bat :shared:jvmTest :shared:testAndroidHostTest` |
| Проверить компиляцию Desktop без запуска окна | `.\gradlew.bat :desktopApp:classes` |
| Проверить компиляцию Web | `.\gradlew.bat :webApp:compileKotlinJs :webApp:compileKotlinWasmJs` |

Для запуска Android выбери конфигурацию `androidApp` и эмулятор или подключённое устройство. В macOS и Linux используй `./gradlew` вместо `.\gradlew.bat`.

Обычно APK находится в `androidApp/build/outputs/apk/debug/`. Если проект открыт внутри OneDrive, [скрипт сборки](build.gradle.kts) переносит результаты в `<Gradle User Home>/local-builds/MyTurn-<id>/androidApp/outputs/apk/debug/`.
