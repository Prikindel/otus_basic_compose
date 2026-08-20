# otus compose basic

Android-приложение на Jetpack Compose: счётчик и экран деталей с общим репозиторием.

## Стек

- Kotlin 2.2, Jetpack Compose (Material 3)
- Состояние экранов: `ViewModel` + `StateFlow`, UDF (`State` / `Action`)
- Navigation 3 (`NavDisplay`, `rememberNavBackStack`)
- Hilt (KSP): `@HiltViewModel`, `@Singleton` репозиторий

Исходники финального решения: `app/src/main/java/ru/prike/otuscomposebasic/final` (пакет `ru.prike.otuscomposebasic.solution`).
