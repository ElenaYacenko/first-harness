# План: Тесты авторизации (LoginTest)

## Цели

Раскрыть покрытие сценариев авторизации: happy path + все негативные кейсы из `TestData`.

## Структура

| Файл | Роль |
|---|---|
| `src/test/java/pages/LoginPage.java` | Page Object — методы `submitExpectingError()` и `verifyErrorMessage()` |
| `src/test/java/tests/LoginTest.java` | Тесты — 8 сценариев |
| `testdata/TestData.java` | Константы данных и сообщений |

## Чек-лист

### Что было сделано

- [x] Добавить `submitExpectingError()` в `LoginPage` с явной синхронизацией `errorMessage.shouldBe(visible)`
- [x] Добавить `verifyErrorMessage(String)` в `LoginPage`
- [x] Добавить `wrongPasswordTest()` — неверный пароль
- [x] Добавить `wrongUsernameTest()` — несуществующий логин
- [x] Добавить `emptyCredentialsTest()` — пустые логин и пароль
- [x] Добавить `emptyUsernameTest()` — пустой логин
- [x] Добавить `emptyPasswordTest()` — пустой пароль
- [x] Добавить `shortUsernameTest()` — короткий логин
- [x] Добавить `shortPasswordTest()` — короткий пароль
- [x] `./gradlew testClasses` — компиляция прошла
- [x] `./gradlew test --tests 'tests.LoginTest'` — все 8 тестов прошли
- [x] Обновить `knowledge/testing/assertions.md` — раздел Form submission
- [x] Создать `knowledge/testing/review-checklist.md` — чек-лист ревью

### Что требуется (если нужно расширить)

- [ ] Добавить тест с неверным паролем и последующим logout (сценарий error → retry)
- [ ] Добавить параметризованный тест `@ParameterizedTest` вместо 6 дублирующих методов
- [ ] Добавить скриншоты при падении через Allure Selenide (уже подключён в `BaseTest`)
- [ ] Добавить тест на валидацию ввода (special characters, SQL injection)
- [ ] Добавить тест на повторный ввод после ошибки (error → correct credentials)

## Детали тестов

### Happy path
| Метод | DisplayName | Данные | Severity | Tag |
|---|---|---|---|---|
| `successfulLoginTest()` | Логин валидной парой | `USERNAME` + `PASSWORD` | CRITICAL | smoke |

### Негативные кейсы
| Метод | DisplayName | Данные | Сообщение | Severity | Tag |
|---|---|---|---|---|---|
| `wrongPasswordTest()` | Неверный пароль | `USERNAME` + `WRONG_PASSWORD` | Wrong login or password | NORMAL | regress |
| `wrongUsernameTest()` | Неверный логин | `NO_SUCH_USERNAME` + `PASSWORD` | Wrong login or password | NORMAL | regress |
| `emptyCredentialsTest()` | Пустые поля | `""` + `""` | Login and password are required | NORMAL | regress |
| `emptyUsernameTest()` | Пустой логин | `""` + `PASSWORD` | Login is required | NORMAL | regress |
| `emptyPasswordTest()` | Пустой пароль | `USERNAME` + `""` | Password is required | NORMAL | regress |
| `shortUsernameTest()` | Короткий логин | `SHORT_USERNAME` + `PASSWORD` | Login must be at least 3 chars | NORMAL | regress |
| `shortPasswordTest()` | Короткий пароль | `USERNAME` + `SHORT_PASSWORD` | Password must be at least 6 chars | NORMAL | regress |

## Результаты запуска

| Параметр | Значение |
|---|---|
| Статус | PASS |
| Команда | `./gradlew test --tests 'tests.LoginTest'` |
| Выполнено | 8 |
| Пройдено | 8 |
| Провалено | 0 |
| Пропущено | 0 |
| Время | 35.2s |

## Шаги для воспроизведения

```bash
# 1. Компиляция
./gradlew testClasses

# 2. Запуск всех LoginTest
./gradlew test --tests 'tests.LoginTest'

# 3. Запуск одного теста
./gradlew test --tests 'tests.LoginTest.wrongPasswordTest'

# 4. Проверка результатов
# build/test-results/test/ — JUnit XML
# build/reports/tests/test/ — HTML отчёт
```

## Архитектурные решения

1. **`submitExpectingError()`** — явная синхронизация через `errorMessage.shouldBe(visible)` перед возвратом `LoginPage`
2. **`verifyErrorMessage(String)`** — проверка текста ошибки через `errorMessage.shouldHave(text(...))`
3. **Запрет на `submit()` + `verifyErrorMessage()`** — `submit()` создаёт `HomePage` до навигации, assertion может упасть на stale element
4. **Severity/Tag** — CRITICAL/smoke для happy path, NORMAL/regress для негативных кейсов
5. **Имена тестов** — короткие (`wrongPasswordTest`), без дублирования в DisplayName/Description
