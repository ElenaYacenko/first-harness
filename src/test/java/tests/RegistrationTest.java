package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static testdata.TestData.*;
import static utils.RandomUtils.getRandomUserName;

public class RegistrationTest extends BaseTest {  // тестовый класс
    // Регистрация нового пользователя
    @Test
    @DisplayName("Регистрация нового пользователя")
    @Description("Регистрация нового пользователя с уникальным именем — отображается welcome-сообщение")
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

    @Test
    @DisplayName("Регистрация с занятым именем пользователя")
    @Description("Ввод уже зарегистрированного имени — отображается сообщение Username already taken")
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
    @Description("Ввод разных паролей в поля password и confirm — отображается сообщение Passwords do not match")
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
    @DisplayName("Пустые поля при регистрации")
    @Description("Отправка формы регистрации без заполнения полей — отображается сообщение Login and password are required")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void emptyCredentialsTest() {
        registrationPage.openPage()
                .setUserName("")
                .setPassword("")
                .confirmPassword("")
                .submitExpectingError()
                .verifyErrorMessage(NO_CREDENTIALS_MESSAGE);
    }

    @Test
    @DisplayName("Пустое имя при регистрации")
    @Description("Отправка формы с пустым логином — отображается сообщение Login is required")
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
    @Description("Отправка формы с пустым паролем — отображается сообщение Password is required")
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
    @Description("Отправка формы с пустым подтверждением пароля — отображается сообщение Passwords do not match")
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
    @Description("Ввод короткого имени (< 3 символов) — отображается сообщение Login must be at least 3 characters")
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
    @Description("Ввод короткого пароля (< 6 символов) — отображается сообщение Password must be at least 6 characters")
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
}
