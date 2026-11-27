package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static testdata.TestData.*;

public class LoginTest extends BaseTest {  // тестовый класс
    // Логин валидной парой
    @Test
    @DisplayName("Логин валидной парой")
    @Description("Логин валидной парой")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("smoke")
    void successfulLoginTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(PASSWORD)
                .submit()
                .verifyWelcomeMessage(USERNAME);
    }

    @Test
    @DisplayName("Неверный пароль")
    @Description("Ввод неверного пароля для существующего пользователя — отображается сообщение Wrong login or password")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void wrongPasswordTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(WRONG_PASSWORD)
                .submitExpectingError()
                .verifyErrorMessage(WRONG_CREDENTIALS_MESSAGE);
    }

    @Test
    @DisplayName("Неверный логин")
    @Description("Ввод несуществующего логина с валидным паролем — отображается сообщение Wrong login or password")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void wrongUsernameTest() {
        loginPage.openPage()
                .setUserName(NO_SUCH_USERNAME)
                .setPassword(PASSWORD)
                .submitExpectingError()
                .verifyErrorMessage(WRONG_CREDENTIALS_MESSAGE);
    }

    @Test
    @DisplayName("Пустые поля")
    @Description("Отправка формы без ввода логина и пароля — отображается сообщение Login and password are required")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void emptyCredentialsTest() {
        loginPage.openPage()
                .setUserName("")
                .setPassword("")
                .submitExpectingError()
                .verifyErrorMessage(NO_CREDENTIALS_MESSAGE);
    }

    @Test
    @DisplayName("Пустой логин")
    @Description("Ввод валидного пароля без логина — отображается сообщение Login is required")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void emptyUsernameTest() {
        loginPage.openPage()
                .setUserName("")
                .setPassword(PASSWORD)
                .submitExpectingError()
                .verifyErrorMessage(NO_USERNAME_MESSAGE);
    }

    @Test
    @DisplayName("Пустой пароль")
    @Description("Ввод валидного логина без пароля — отображается сообщение Password is required")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void emptyPasswordTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword("")
                .submitExpectingError()
                .verifyErrorMessage(NO_PASSWORD_MESSAGE);
    }

    @Test
    @DisplayName("Короткий логин")
    @Description("Ввод короткого логина с валидным паролем — отображается сообщение Login must be at least 3 characters")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void shortUsernameTest() {
        loginPage.openPage()
                .setUserName(SHORT_USERNAME)
                .setPassword(PASSWORD)
                .submitExpectingError()
                .verifyErrorMessage(SHORT_USERNAME_MESSAGE);
    }

    @Test
    @DisplayName("Короткий пароль")
    @Description("Ввод валидного логина с коротким паролем — отображается сообщение Password must be at least 6 characters")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void shortPasswordTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(SHORT_PASSWORD)
                .submitExpectingError()
                .verifyErrorMessage(SHORT_PASSWORD_MESSAGE);
    }
}
