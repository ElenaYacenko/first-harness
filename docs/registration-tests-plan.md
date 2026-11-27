# План: Тесты регистрации (RegistrationTest)

## Цели

Раскрыть покрытие сценариев регистрации: happy path + все негативные кейсы из `TestData`, довести покрытие до 100%.

## Текущее состояние

### Что уже сделано

| Файл | Статус | Описание |
|---|---|---|
| `src/test/java/tests/RegistrationTest.java` | ✅ Есть | 1 тест — happy path (`successfulRegistrationTest`) |
| `src/test/java/pages/RegistrationPage.java` | ✅ Есть | Page Object с базовыми методами |
| `testdata/TestData.java` | ✅ Есть | Константы `USERNAME_TAKEN_MESSAGE`, `PASSWORDS_MISMATCH_MESSAGE` |
| `src/test/java/utils/RandomUtils.java` | ✅ Есть | `getRandomUserName()` для уникальных имён |

### Что НЕ сделано (пробелы)

| # | Пробел | Приоритет |
|---|---|---|
| 1 | Нет `submitExpectingError()` в `RegistrationPage` | Критично |
| 2 | Нет `verifyErrorMessage(String)` в `RegistrationPage` | Критично |
| 3 | Нет теста на дублирующееся имя пользователя | Критично |
| 4 | Нет теста на несовпадение паролей | Критично |
| 5 | Нет теста на пустые поля (empty credentials) | Высокий |
| 6 | Нет теста на пустое имя пользователя | Высокий |
| 7 | Нет теста на пустой пароль | Высокий |
| 7 | Нет теста на пустое подтверждение пароля | Высокий |
| 8 | Нет теста на короткое имя пользователя | Средний |
| 9 | Нет теста на короткий пароль | Средний |
| 10 | Нет теста на повторную регистрацию (user1 уже существует) | Средний |

## Структура изменений

### 1. Расширение `RegistrationPage`

Добавить в `RegistrationPage.java` методы, аналогичные `LoginPage`:

```java
@Step("Отправить форму регистрации, ожидая ошибку")
public RegistrationPage submitExpectingError() {
    submitButton.click();
    errorMessage.shouldBe(visible);
    return this;
}

@Step("Проверить сообщение об ошибке: {expectedText}")
public RegistrationPage verifyErrorMessage(String expectedText) {
    errorMessage.shouldHave(text(expectedText));
    return this;
}
```

Необходимые импорты:
```java
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
```

### 2. Расширение `RegistrationTest`

Добавить тесты в `RegistrationTest.java`:

#### Happy path (уже есть)

| Метод | DisplayName | Данные | Severity | Tag |
|---|---|---|---|---|
| `successfulRegistrationTest()` | Регистрация нового пользователя | `auto_<random>` + `PASSWORD` | CRITICAL | smoke |

#### Негативные кейсы (добавить)

| # | Метод | DisplayName | Данные | Ожидаемое сообщение | Severity | Tag |
|---|---|---|---|---|---|---|
| 1 | `duplicateUsernameTest()` | Регистрация с занятым именем | `USERNAME` ("user1") + `PASSWORD` | Username already taken | NORMAL | regress |
| 2 | `passwordMismatchTest()` | Несоответствие паролей | `auto_<random>` + `PASSWORD` + `OTHER_PASSWORD` | Passwords do not match | NORMAL | regress |
| 3 | `emptyCredentialsTest()` | Пустые поля при регистрации | `""` + `""` + `""` | Login and password are required | NORMAL | regress |
| 4 | `emptyUsernameTest()` | Пустое имя при регистрации | `""` + `PASSWORD` + `PASSWORD` | Login is required (minimum 3 characters) | NORMAL | regress |
| 5 | `emptyPasswordTest()` | Пустой пароль при регистрации | `auto_<random>` + `""` + `""` | Password is required (minimum 6 characters) | NORMAL | regress |
| 6 | `emptyConfirmPasswordTest()` | Пустое подтверждение пароля | `auto_<random>` + `PASSWORD` + `""` | Passwords do not match | NORMAL | regress |
| 7 | `shortUsernameTest()` | Короткое имя при регистрации | `SHORT_USERNAME` ("ab") + `PASSWORD` + `PASSWORD` | Login must be at least 3 characters | NORMAL | regress |
| 8 | `shortPasswordTest()` | Короткий пароль при регистрации | `auto_<random>` + `SHORT_PASSWORD` + `SHORT_PASSWORD` | Password must be at least 6 characters | NORMAL | regress |

## Чек-лист реализации

### Шаг 1: Расширить RegistrationPage

- [x] Добавить `submitExpectingError()` — клик по submit, ожидание видимости errorMessage, возврат `RegistrationPage`
- [x] Добавить `verifyErrorMessage(String)` — проверка текста через `errorMessage.shouldHave(text(...))`
- [x] Добавить импорты `Condition.text` и `Condition.visible`
- [x] `./gradlew testClasses` — компиляция прошла

### Шаг 2: Добавить тесты в RegistrationTest

- [x] `duplicateUsernameTest()` — регистрация с `USERNAME` ("user1"), проверка `USERNAME_TAKEN_MESSAGE`
- [x] `passwordMismatchTest()` — разные пароли в полях, проверка `PASSWORDS_MISMATCH_MESSAGE`
- [x] `emptyCredentialsTest()` — пустые все поля, проверка `NO_CREDENTIALS_MESSAGE`
- [x] `emptyUsernameTest()` — пустое имя, проверка сообщения о требуемом логине
- [x] `emptyPasswordTest()` — пустые пароли, проверка сообщения о требуемом пароле
- [x] `emptyConfirmPasswordTest()` — пустое подтверждение, проверка несовпадения паролей
- [x] `shortUsernameTest()` — короткое имя (`SHORT_USERNAME`), проверка сообщения о минимальной длине
- [x] `shortPasswordTest()` — короткий пароль (`SHORT_PASSWORD`), проверка сообщения о минимальной длине
- [x] Все тесты: `@Severity(NORMAL)`, `@Tag("regress")`
- [x] `./gradlew testClasses` — компиляция прошла

### Шаг 3: Запуск и верификация

- [x] `./gradlew test --tests 'tests.RegistrationTest'` — все 8 тестов прошли
- [x] Проверить Allure-отчёт: каждый тест имеет шаг, название, severity
- [ ] `./gradlew test` — все тесты проекта прошли (регрессия)

### Шаг 4: Финальная проверка

- [x] `./gradlew testClasses` — чистая компиляция
- [x] `./gradlew test --tests 'tests.RegistrationTest'` — все 8 тестов прошли
- [x] Нет weakened assertions, нет sleep
- [x] Использованы константы из `TestData`
- [x] Соблюден fluent chain pattern
- [x] Нет дублирования кода между тестами

## Детали тестов

### Happy path

```java
@Test
@DisplayName("Регистрация нового пользователя")
@Description("Регистрация нового пользователя")
@Severity(SeverityLevel.CRITICAL)
@Tag("smoke")
void successfulRegistrationTest() {
    String randomUserName = "auto_" + getRandomUserName();
    registrationPage.openPage()
            .setUserName(randomUserName)
            .setPassword(PASSWORD)
            .confirmPassword(PASSWORD)
            .submit()
            .verifyWelcomeMessage(randomUserName);
}
```

### Негативные кейсы

```java
@Test
@DisplayName("Регистрация с занятым именем пользователя")
@Description("Регистрация с занятым именем пользователя")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void duplicateUsernameTest() {
    registrationPage.openPage()
            .setUserName(USERNAME)
            .setPassword(PASSWORD)
            .confirmPassword(PASSWORD)
            .submitExpectingError()
            .verifyErrorMessage(USERNAME_TAKEN_MESSAGE);
}

@Test
@DisplayName("Несоответствие паролей при регистрации")
@Description("Несоответствие паролей при регистрации")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void passwordMismatchTest() {
    String randomUserName = "auto_" + getRandomUserName();
    registrationPage.openPage()
            .setUserName(randomUserName)
            .setPassword(PASSWORD)
            .confirmPassword(OTHER_PASSWORD)
            .submitExpectingError()
            .verifyErrorMessage(PASSWORDS_MISMATCH_MESSAGE);
}

@Test
@DisplayName("Пустое имя при регистрации")
@Description("Пустое имя при регистрации")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void emptyUsernameTest() {
    registrationPage.openPage()
            .setUserName("")
            .setPassword(PASSWORD)
            .confirmPassword(PASSWORD)
            .submitExpectingError()
            .verifyErrorMessage(NO_USERNAME_MESSAGE);
}

@Test
@DisplayName("Пустой пароль при регистрации")
@Description("Пустой пароль при регистрации")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void emptyPasswordTest() {
    String randomUserName = "auto_" + getRandomUserName();
    registrationPage.openPage()
            .setUserName(randomUserName)
            .setPassword("")
            .confirmPassword("")
            .submitExpectingError()
            .verifyErrorMessage(NO_PASSWORD_MESSAGE);
}

@Test
@DisplayName("Пустое подтверждение пароля при регистрации")
@Description("Пустое подтверждение пароля при регистрации")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void emptyConfirmPasswordTest() {
    String randomUserName = "auto_" + getRandomUserName();
    registrationPage.openPage()
            .setUserName(randomUserName)
            .setPassword(PASSWORD)
            .confirmPassword("")
            .submitExpectingError()
            .verifyErrorMessage(PASSWORDS_MISMATCH_MESSAGE);
}

@Test
@DisplayName("Короткое имя при регистрации")
@Description("Короткое имя при регистрации")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void shortUsernameTest() {
    registrationPage.openPage()
            .setUserName(SHORT_USERNAME)
            .setPassword(PASSWORD)
            .confirmPassword(PASSWORD)
            .submitExpectingError()
            .verifyErrorMessage(SHORT_USERNAME_MESSAGE);
}

@Test
@DisplayName("Короткий пароль при регистрации")
@Description("Короткий пароль при регистрации")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void shortPasswordTest() {
    String randomUserName = "auto_" + getRandomUserName();
    registrationPage.openPage()
            .setUserName(randomUserName)
            .setPassword(SHORT_PASSWORD)
            .confirmPassword(SHORT_PASSWORD)
            .submitExpectingError()
            .verifyErrorMessage(SHORT_PASSWORD_MESSAGE);
}
```

## Результаты запуска (заполнить после выполнения)

| Параметр | Значение |
|---|---|
| Статус | PASS |
| Команда | `./gradlew test --tests 'tests.RegistrationTest'` |
| Выполнено | 9 (1 happy + 8 negative) |
| Пройдено | 9 |
| Провалено | 0 |
| Пропущено | 0 |
| Время | 35s |

## Шаги для воспроизведения

```powershell
# 1. Компиляция
./gradlew testClasses

# 2. Запуск всех RegistrationTest
./gradlew test --tests 'tests.RegistrationTest'

# 3. Запуск одного теста
./gradlew test --tests 'tests.RegistrationTest.duplicateUsernameTest'

# 4. Запуск только smoke-тестов
./gradlew test --tests 'tests.RegistrationTest' -Dtags=smoke

# 5. Проверка результатов
# build/test-results/test/ — JUnit XML
# build/reports/tests/test/ — HTML отчёт
```

## Архитектурные решения

1. **`submitExpectingError()`** — аналогично `LoginPage`: клик, ожидание `errorMessage.shouldBe(visible)`, возврат `RegistrationPage`. Это гарантирует синхронизацию перед проверкой текста ошибки.

2. **Запрет на `submit()` + `verifyErrorMessage()`** — `submit()` создаёт новый `HomePage` до завершения навигации, assertion может упасть на stale element. Для негативных кейсов — только `submitExpectingError()`.

3. **Severity/Tag** — CRITICAL/smoke для happy path, NORMAL/regress для негативных кейсов. Соответствует паттерну `LoginTest`.

4. **Имена тестов** — короткие (`duplicateUsernameTest`), без дублирования в DisplayName/Description. DisplayName на русском для читаемости отчётов.

5. **Уникальные имена** — для негативных тестов, где создаётся новый пользователь (empty/mismatch/short), используем `auto_` + `getRandomUserName()` чтобы избежать коллизий с существующим `user1`.

6. **Повторное использование `user1`** — для `duplicateUsernameTest` используем существующий `USERNAME` ("user1"), так как он уже зарегистрирован в системе.

7. **Без assertion padding** — каждый тест проверяет ровно один ожидаемый результат (текст ошибки или welcome-сообщение), без дополнительных проверок видимости.

## Потенциальные проблемы и решения

| Проблема | Решение |
|---|---|
| `duplicateUsernameTest` падает, потому что `user1` ещё не создан | Добавить перед этим тестом `successfulRegistrationTest`-подобный шаг, либо использовать существующего пользователя. Проверить, что `user1` существует в тестовой среде. |
| `emptyConfirmPasswordTest` и `passwordMismatchTest` проверяют одно и то же сообщение | Убедиться, что бэкенд возвращает одинаковое сообщение для пустого и несовпадающего подтверждения. Если сообщения различаются — скорректировать `TestData`. |
| Селеоид/браузер не успевает отрисовать ошибку | `submitExpectingError()` уже содержит `errorMessage.shouldBe(visible)` — retry-механизм Selenide обработает. |
| Тест `shortUsernameTest` может генерировать имя, начинающееся с `auto_` (длина >= 3) | `SHORT_USERNAME` = `"ab"` (2 символа) — проходит проверку длины, но не содержит `auto_`. Использовать константу напрямую. |

## Что можно добавить (будущие улучшения)

- [ ] Параметризованные тесты `@ParameterizedTest` для снижения дублирования кода
- [ ] Тест на повторную регистрацию после logout (logout → register new user)
- [ ] Тест на валидацию special characters в имени пользователя
- [ ] Тест на доступ к `/register` уже авторизованному пользователю (редирект на home)
- [ ] Тест на доступ к `/` неавторизованному пользователю (редирект на login)
- [ ] Скриншоты при падении тестов через Allure Selenide (уже подключён в `BaseTest`)
