# План: Тесты выхода из системы (LogoutTest)

## Цели

Раскрыть покрытие сценариев выхода: happy path + recovery flow + registration handoff.

## Структура

| Файл | Роль |
|---|---|
| `src/test/java/pages/HomePage.java` | Page Object — метод `clickLogout()` возвращает `LoginPage` |
| `src/test/java/pages/LoginPage.java` | Page Object — метод `verifyFormIsOpen()` |
| `src/test/java/pages/RegistrationPage.java` | Page Object — метод `submit()` возвращает `HomePage` |
| `src/test/java/tests/LogoutTest.java` | Тесты — 3 сценария |
| `testdata/TestData.java` | Константы данных |

## Чек-лист

### Что было сделано

- [x] Исправить `@Description` существующего теста — теперь соответствует конвенции "condition + expected result"
- [x] Добавить `logoutAfterFailedLoginTest()` — неверный логин → ошибка → повторный вход → logout
- [x] Добавить `logoutAfterRegistrationTest()` — регистрация нового пользователя → logout
- [x] Добавить import `RandomUtils.getRandomUserName()`
- [x] `./gradlew clean test` — все 21 тест проекта прошли

### Что НЕ требуется

- Изменение Page Objects — все необходимые методы уже есть
- Новые константы в `TestData` — все данные уже определены
- Тест на logout без авторизации — кнопка logout видна только на home page
- Тест на re-login после logout — редундант, logout уже проверяет сброс сессии

## Детали тестов

### Happy path

| Метод | DisplayName | Данные | Severity | Tag |
|---|---|---|---|---|
| `successfulLogoutTest()` | Выход из сессии | `USERNAME` + `PASSWORD` | CRITICAL | smoke |

### Regress

| Метод | DisplayName | Данные | Severity | Tag |
|---|---|---|---|---|
| `logoutAfterFailedLoginTest()` | Выход после неудачной попытки входа | `NO_SUCH_USERNAME` + `PASSWORD` → `USERNAME` + `PASSWORD` | NORMAL | regress |
| `logoutAfterRegistrationTest()` | Выход после регистрации | `auto_<random>` + `PASSWORD` | NORMAL | regress |

## Результаты запуска

| Параметр | Значение |
|---|---|
| Статус | PASS |
| Команда | `./gradlew clean test` |
| Выполнено | 21 |
| Пройдено | 21 |
| Провалено | 0 |
| Пропущено | 0 |

### Детальные результаты LogoutTest

| Тест | Время | Статус |
|---|---|---|
| `successfulLogoutTest()` | 7.0s | PASS |
| `logoutAfterRegistrationTest()` | 6.8s | PASS |
| `logoutAfterFailedLoginTest()` | 8.9s | PASS |

### Полная регрессия проекта

| Тестовый класс | Всего | Пройдено | Провалено | Пропущено |
|---|---|---|---|---|
| `HomeTest` | 1 | 1 | 0 | 0 |
| `LoginTest` | 8 | 8 | 0 | 0 |
| `LogoutTest` | 3 | 3 | 0 | 0 |
| `RegistrationTest` | 9 | 9 | 0 | 0 |
| **Итого** | **21** | **21** | **0** | **0** |

## Код тестов

### Happy path

```java
@Test
@DisplayName("Выход из сессии")
@Description("Успешный вход с последующим выходом -- пользователь перенаправлен на страницу логина")
@Severity(SeverityLevel.CRITICAL)
@Tag("smoke")
void successfulLogoutTest() {
    loginPage.openPage()
            .setUserName(USERNAME)
            .setPassword(PASSWORD)
            .submit()
            .verifyWelcomeMessage(USERNAME)
            .clickLogout()
            .verifyFormIsOpen();
}
```

### Regress — выход после неудачного входа

```java
@Test
@DisplayName("Выход после неудачной попытки входа")
@Description("Неверные учётные данные с последующим выходом -- форма логина доступна")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void logoutAfterFailedLoginTest() {
    loginPage.openPage()
            .setUserName(NO_SUCH_USERNAME)
            .setPassword(PASSWORD)
            .submitExpectingError()
            .verifyErrorMessage(WRONG_CREDENTIALS_MESSAGE)
            .setUserName(USERNAME)
            .setPassword(PASSWORD)
            .submit()
            .verifyWelcomeMessage(USERNAME)
            .clickLogout()
            .verifyFormIsOpen();
}
```

### Regress — выход после регистрации

```java
@Test
@DisplayName("Выход после регистрации")
@Description("Успешная регистрация с последующим выходом -- форма логина доступна")
@Severity(SeverityLevel.NORMAL)
@Tag("regress")
void logoutAfterRegistrationTest() {
    String randomUserName = "auto_" + getRandomUserName();
    registrationPage.openPage()
            .setUserName(randomUserName)
            .setPassword(PASSWORD)
            .confirmPassword(PASSWORD)
            .submit()
            .verifyWelcomeMessage(randomUserName)
            .clickLogout()
            .verifyFormIsOpen();
}
```

## Шаги для воспроизведения

```powershell
# 1. Компиляция
.\gradlew.bat compileTestJava

# 2. Запуск LogoutTest
.\gradlew.bat test --tests "tests.LogoutTest"

# 3. Запуск одного теста
.\gradlew.bat test --tests "tests.LogoutTest.logoutAfterFailedLoginTest"

# 4. Полная регрессия
.\gradlew.bat clean test

# 5. Проверка результатов
# build/test-results/test/ — JUnit XML
# build/reports/tests/test/ — HTML отчёт
```

## Архитектурные решения

1. **`logoutAfterFailedLoginTest`** — тест покрывает recovery flow: пользователь вводит неверные данные, видит ошибку, исправляет и входит. После успешного входа — logout. Это не просто logout, а проверка полного цикла восстановления.

2. **`logoutAfterRegistrationTest`** — использует `RandomUtils.getRandomUserName()` для уникального имени пользователя, аналогично `RegistrationTest`. Проверяет handoff registration → home → logout.

3. **Severity/Tag** — CRITICAL/smoke для happy path, NORMAL/regress для новых сценариев. Соответствует паттерну `LoginTest` и `RegistrationTest`.

4. **Без Page Object изменений** — все необходимые методы (`clickLogout()`, `submitExpectingError()`, `verifyFormIsOpen()`) уже существуют в соответствующих Page Object.

5. **Без assertion padding** — каждый тест проверяет ровно один логический сценарий с ожидаемыми промежуточными результатами (ошибка, приветствие, форма логина), без дополнительных проверок.

## Итоговая структура LogoutTest

| Метод | DisplayName | Severity | Tag |
|---|---|---|---|
| `successfulLogoutTest()` | Выход из сессии | CRITICAL | smoke |
| `logoutAfterFailedLoginTest()` | Выход после неудачной попытки входа | NORMAL | regress |
| `logoutAfterRegistrationTest()` | Выход после регистрации | NORMAL | regress |

**Покрытие:** happy path + recovery flow + registration handoff.
