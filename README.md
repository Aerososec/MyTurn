# Мой ход · MyTurn

Офлайн-помощник для игрока в D&D за обычным столом. Игрок бросает настоящие кубики, а приложение будет подсказывать, что прибавить к броску и откуда берутся числа.

**Статус проекта** — подготовлена общая стартовая страница «Мой ход». Следующий шаг — карточка атаки плута с рапирой, расчётом попадания и урона. Игровые правила и тесты ещё в разработке.

## Устройство проекта

Android и Desktop JVM используют общий интерфейс на Compose Multiplatform. Каждый клиент запускается самостоятельно.

| Модуль | Назначение |
| --- | --- |
| [shared](shared/src/commonMain) | Общий Kotlin-код, Compose UI и ресурсы |
| [androidApp](androidApp/src/main) | Android-приложение с минимальным API 26 |
| [desktopApp](desktopApp/src/main) | Оконное приложение для JVM |
| [webApp](webApp/src/webMain) | Дополнительные сборки JS и Wasm вне первой версии |

## Сборка и запуск

Открой корень проекта в Android Studio. Для сборки нужны JDK 21 и Android SDK Platform 37.1. Укажи расположение SDK через Android Studio или переменную окружения `ANDROID_HOME`. Версии зависимостей находятся в [каталоге версий](gradle/libs.versions.toml). В проекте есть Gradle Wrapper.

Команды для PowerShell из корня проекта.

| Действие | Команда |
| --- | --- |
| Собрать отладочный APK | `.\gradlew.bat :androidApp:assembleDebug` |
| Запустить Desktop | `.\gradlew.bat :desktopApp:run` |
| Проверить компиляцию Desktop без запуска окна | `.\gradlew.bat :desktopApp:classes` |
| Проверить компиляцию Web | `.\gradlew.bat :webApp:compileKotlinJs :webApp:compileKotlinWasmJs` |

Для запуска Android выбери конфигурацию `androidApp` и эмулятор или подключённое устройство. В macOS и Linux используй `./gradlew` вместо `.\gradlew.bat`.

Обычно APK находится в `androidApp/build/outputs/apk/debug/`. Если проект открыт внутри OneDrive, [скрипт сборки](build.gradle.kts) переносит результаты в `<Gradle User Home>/local-builds/MyTurn-<id>/androidApp/outputs/apk/debug/`.
