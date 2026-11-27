# UI Test Review Checklist

## Architecture
- [ ] Existing Page Object used, no duplicate PO added
- [ ] Locators not moved into test body
- [ ] Fluent methods return current or next page (match existing return types)

## Synchronization
- [ ] `submit()` used for successful flows (returns new page)
- [ ] `submitExpectingError()` used for failure flows with explicit `errorMessage.shouldBe(visible)`
- [ ] No `submit()` + `verifyErrorMessage()` chain
- [ ] No explicit `Thread.sleep()`
- [ ] No redundant `shouldBe(visible)` before `shouldHave(text(...))`

## Data
- [ ] Constants from `TestData`, not hardcoded
- [ ] Expected error text from `TestData`

## Test method
- [ ] Short, clear name: `wrongPasswordTest()`, not `failedLoginWithWrongCredentialsTest()`
- [ ] `@DisplayName` — short, no duplication of `@Description`
- [ ] `@Description` — condition + expected result, not a copy of DisplayName
- [ ] `@Severity` — `CRITICAL` for happy path, `NORMAL` for negative cases
- [ ] `@Tag` — `smoke` for happy path, `regress` for negative cases

## Assertions
- [ ] Checks live in `verify*` PO methods
- [ ] Test calls `verify*` as a chain step
- [ ] Exactly one check per scenario — no assertion padding
- [ ] No weakened assertions

## Build
- [ ] `./gradlew testClasses` passes
- [ ] Test runs standalone: `./gradlew test --tests 'tests.*'`
