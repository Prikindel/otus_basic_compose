# Compose State — план вебинара

**Формат:** 90–120 минут  
**Старт проекта:** `:app`, карточки `PeopleCard` (ревизия до State)  
**Финиш:** `app/src/main/java/ru/prike/otuscomposebasic/final` (UDF ViewModel + Navigation 3 + Hilt)

Предыдущий урок уже закрыл декларативность, компоненты и Modifier. Этот вебинар — только про состояние и то, как его довести до «взрослого» экрана.

---

## Цель занятия

После вебинара студент умеет:

1. Объяснить, почему обычный `var` не обновляет UI, и починить это через `remember` + `mutableStateOf`.
2. Выбрать между `remember` и `rememberSaveable`.
3. Вытолкнуть состояние вверх (state hoisting) и отдать его ViewModel в формате State + Action.
4. Заменить `if (showDetail)` на Navigation 3 и ручной `Factory` на Hilt.

---

## Маршрут

| Блок | Время | Слайды | Что происходит |
|---|---|---|---|
| Орг. часть | 5 мин | 1–4 | Запись, правила, тема |
| Маршрут и цели | 5 мин | 5–6 | Зачем отдельный урок про State |
| State и рекомпозиция | 15 мин | 7–14 | Определение → сломанный счётчик → `remember` → `rememberSaveable` |
| Hoisting + ViewModel | 15 мин | 15–17 + новые | Stateless UI, UDF (`CounterState` / `CounterAction`) |
| Navigation 3 и Hilt | 15 мин | новые | Back stack как состояние, DI вместо `Factory`/`object` |
| Мини-упражнения | 10 мин | 20–22 | `remember` vs `Saveable`, `var`, `by` |
| LIVE | 25–35 мин | LIVE + «Что собираем» | Идём по `lecture/PATH.md` |
| Рефлексия | 10 мин | 24–28 | Цели, опрос |

---

## Что говорим по блокам

### 1. State

- State — значение, от которого зависит UI. Изменилось — Compose рекомпозирует подписчиков.
- В View-мире: `notifyDataSetChanged()`, `View.VISIBLE`. В Compose это делает рантайм.
- `Greeting()` vs `Greeting(name)` — данные должны приходить снаружи.

### 2. Почему `var count = 0` не работает

Живой разбор слайда: клик меняет переменную, но Compose не знает, что надо перерисовать.

Дальше три инструмента:

- `mutableStateOf` — observable-состояние
- `remember` — не потерять его при рекомпозиции
- `rememberSaveable` — пережить процесс / поворот (Bundle / SavedStateHandle)

### 3. Hoisting

Не хранить State глубоко в листьях. Экран принимает `count` и лямбды. Так появляется один источник правды и тестируемый UI без ViewModel в превью.

### 4. ViewModel как на ревизии `state`

Тот же контракт, что в коммите `a68f971`:

- `CounterState` + `CounterAction` + один `action()`
- `DetailState` + `DetailAction` на втором экране
- общий `CounterRepository` — источник данных между экранами

`object InMemoryCounterRepository` на уроке заменяем на `@Singleton` через Hilt: идея та же, без глобального объекта.

### 5. Navigation 3

`var showDetail by remember { mutableStateOf(false) }` — навигация тоже была состоянием, но без стека, back и сохранения.

Navigation 3: `rememberNavBackStack` + `NavDisplay` + `NavKey`. Это тот же принцип «UI = f(state)», только state — back stack.

### 6. Hilt

- `@HiltAndroidApp`, `@AndroidEntryPoint`, `@HiltViewModel`
- `@Binds` репозитория
- `hiltViewModel()` в entry Navigation 3
- ViewModel больше не знает, как создать репозиторий (`Factory` уезжает)

---

## LIVE: что собираем

Два экрана:

1. **Счётчик** — `+` / `-` / `Reset`, кнопка на детали.
2. **Детали** — загрузка, правка числа, `Save`, `Back`.

Данные одни: после `Save` на деталях счётчик на первом экране обновляется (`Renew` / чтение из репозитория).

Пошаговый сценарий кодирования — в [PATH.md](PATH.md). Эталон — `app/src/main/java/ru/prike/otuscomposebasic/final`.

---

## Мини-упражнения (чат)

1. Разница `remember { mutableStateOf(...) }` и `rememberSaveable { mutableStateOf(...) }`?
2. Зачем `var` в `var count by remember { mutableStateOf(0) }`?
3. Зачем `by`?

Коротко вслух: `remember` переживает рекомпозицию, `Saveable` — смерть процесса; `var` нужен, чтобы менять значение; `by` разворачивает `MutableState` в `Int`.

---

## Чего на этом уроке нет

- Полный курс Navigation 3 (сцены, adaptive, несколько back stack).
- Полный курс Hilt (мультимодульность, Assisted Inject).
- Тесты ViewModel — можно как домашнее: «покройте `CounterViewModel` без Compose».
