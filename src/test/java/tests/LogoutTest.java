package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static testdata.TestData.*;
import static utils.RandomUtils.getRandomUserName;

public class LogoutTest extends BaseTest {  // тестовый класс
    // Выход из сессии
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

    // Выход после неудачной попытки входа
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

    // Выход после регистрации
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
}
