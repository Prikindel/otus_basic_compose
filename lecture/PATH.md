# Как прийти к финалу

Старт — карточки в `MainActivity`.  
Эталон — `app/src/main/java/ru/prike/otuscomposebasic/final`.  
На вебинаре пишем в `:app`. Если кто-то отстал — смотрит эталон в `.../final` (сейчас его запускает `MainActivity` через `AppNavHost`).

Архитектура ViewModel **та же**, что в коммите `state` (`a68f971`): `CounterState` / `CounterAction`, `DetailState` / `DetailAction`, общий репозиторий.

---

## Шаг 0. Старт

`MainActivity` показывает `PeopleCard`. Счётчика нет.

Говорим: UI уже есть, теперь ему нужно состояние.

---

## Шаг 1. Сломанный счётчик (~5 мин)

Новый `CounterScreen`:

```kotlin
var count = 0
Text("$count")
Button(onClick = { count++ }) { Text("+") }
```

Показать: клик ничего не меняет. Compose не подписан на обычный `var`.

---

## Шаг 2. `remember` + `mutableStateOf` (~5 мин)

```kotlin
var count by remember { mutableStateOf(0) }
```

Клик работает. Поворот экрана — сброс. Это переход к следующему слайду.

---

## Шаг 3. `rememberSaveable` (~3 мин)

```kotlin
var count by rememberSaveable { mutableStateOf(0) }
```

Поворот больше не сбрасывает. Оставляем как промежуточный костыль: бизнес-логики и второго экрана ещё нет.

---

## Шаг 4. Hoisting (~7 мин)

`CounterScreen` становится stateless — как в эталоне:

```kotlin
fun CounterScreen(
    count: Int,
    increment: () -> Unit,
    decrement: () -> Unit,
    reset: () -> Unit,
    navToNextScreen: () -> Unit = {}
)
```

Временный хост в `MainActivity`:

```kotlin
var count by rememberSaveable { mutableStateOf(0) }
CounterScreen(
    count = count,
    increment = { count++ },
    decrement = { count = (count - 1).coerceAtLeast(0) },
    reset = { count = 0 }
)
```

Превью экрана теперь не требует ViewModel.

---

## Шаг 5. ViewModel + UDF (~10 мин)

Перенести состояние из composable. Контракт — как на ревизии `state`:

1. `presenter/Contract.kt` — `CounterState`, `CounterAction`.
2. `data/CounterRepository` + `InMemoryCounterRepository` (пока можно `object`, как в том коммите).
3. `CounterViewModel` с `StateFlow`, `action()`, `Factory`.
4. В `MainActivity`: `viewModel(factory = CounterViewModel.Factory(InMemoryCounterRepository))`.

Экран по-прежнему получает `count` и лямбды, не сам ViewModel. Это hoisting + UDF.

---

## Шаг 6. Второй экран и «навигация как boolean» (~8 мин)

Как в коммите `state`, без Navigation:

```kotlin
var showDetail by remember { mutableStateOf(false) }

if (showDetail) {
    DetailScreen(onBack = {
        showDetail = false
        viewModel.action(CounterAction.Renew)
    })
} else {
    CounterScreen(..., navToNextScreen = { showDetail = true })
}
```

`DetailViewModel` читает/пишет **тот же** репозиторий. `object` здесь нужен, иначе два ViewModel не увидят одни данные.

Показать минусы: нет стека, системная «Назад» не работает, состояние навигации не настоящее.

---

Версии библиотек уже лежат в `gradle/libs.versions.toml`. В LIVE не ищем номера в интернете — только подключаем alias в `app/build.gradle.kts`.

---

## Шаг 7. Navigation 3 (~8 мин)

Ориентир по коду — `app/src/main/java/ru/prike/otuscomposebasic/final/navigation`.

1. `CounterRoute` / `DetailRoute` : `NavKey` + `@Serializable`.
2. `rememberNavBackStack(CounterRoute)`.
3. `NavDisplay` + `entryProvider`.
4. `entryDecorators`: `rememberSaveableStateHolderNavEntryDecorator`, `rememberViewModelStoreNavEntryDecorator`.

`if (showDetail)` удаляем. Back — `backStack.removeLastOrNull()`.

При возврате на счётчик снова `CounterAction.Renew`, чтобы подтянуть значение после `Save` на деталях.

См. `app/src/main/java/ru/prike/otuscomposebasic/final/navigation/AppNavHost.kt`.

---

## Шаг 8. Hilt (~8 мин)

1. Плагины `hilt` + `ksp`, зависимости (уже в `app/build.gradle.kts`).
2. `OtusComposeApp` + `@HiltAndroidApp`, имя в манифесте.
3. `@AndroidEntryPoint` на `MainActivity`.
4. `object` репозитория → класс с `@Inject` + `@Singleton`.
5. `DataModule` с `@Binds` на `CounterRepository`.
6. `@HiltViewModel` / `@Inject constructor` — `Factory` удаляем.
7. В entry: `hiltViewModel()`.

`@Singleton` на репозитории заменяет `object`: оба ViewModel получают один экземпляр.

---

## Проверка финала

- `+` / `-` / `Reset` меняют число.
- Поворот не сбрасывает счётчик (ViewModel).
- «To next screen» открывает детали, виден `Loading...`, затем число.
- `Save` на деталях → Back → счётчик показывает сохранённое.
- Системная «Назад» закрывает детали.

Запуск: обычная configuration **app**. Эталон подключается в `MainActivity` через `AppNavHost`.
