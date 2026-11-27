# QA Automation — Login & Registration Tests

Java / Gradle / JUnit 5 / Selenide. Browser UI tests for authentication flows.

## Stack

| Component | Version |
|---|---|
| Java | 21 |
| Gradle | 9.6.0 |
| JUnit | 5.14.4 |
| Selenide | 7.19.0 |
| Allure | 2.29.1 |

## Project structure

```
src/test/java/
├── tests/          — test classes (LoginTest, RegistrationTest, LogoutTest, HomeTest)
├── pages/          — Page Objects (LoginPage, RegistrationPage, HomePage)
├── testdata/       — test data constants
├── utils/          — utilities (RandomUtils)
└── config/         — configuration reader

docs/               — test plans (login, registration, logout)
knowledge/          — architecture, conventions, run instructions
tools/              — helper scripts (versions, compile, run, git)
config/             — credentials.example.yaml, env.sh
```

## Quick start

```bash
# Compile tests
./gradlew testClasses

# Run all tests
./gradlew test

# Run a single test class
./gradlew test --tests 'tests.LogoutTest'

# Run one test
./gradlew test --tests 'tests.LoginTest.successfulLoginTest'
```

## Test coverage

| Class | Tests | Description |
|---|---|---|
| `LoginTest` | 8 | Happy path + negative login scenarios |
| `RegistrationTest` | 9 | Happy path + negative registration scenarios |
| `LogoutTest` | 3 | Logout after login, failed login, registration |
| `HomeTest` | 1 | Home page layout after login |
| **Total** | **21** | |

## Documentation

- Architecture overview — `knowledge/architecture/overview.md`
- Running tests — `knowledge/testing/run-tests.md`
- Code conventions — `knowledge/pageobjects/style.md`
- Review checklist — `knowledge/testing/review-checklist.md`
- Debugging tips — `knowledge/testing/debugging.md`

## CI

Tests run on GitHub Actions. Configuration — `.github/workflows/tests.yml`.
