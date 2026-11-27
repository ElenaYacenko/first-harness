package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static testdata.TestData.*;

public class HomeTest extends BaseTest {  // тестовый класс
    // Главная после логина — каркас и приветствие
    @Test
    @DisplayName("Главная после логина — каркас и приветствие")
    @Description("Главная после логина — каркас и приветствие")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("smoke")
    void homeLayoutAfterLoginTest() {
        loginPage.openPage()
                .setUserName(USERNAME)
                .setPassword(PASSWORD)
                .submit()
                .verifyWelcomeMessage(USERNAME)
                .verifyLayoutIsOpen();
    }

    @Test
    @DisplayName("Доступ к главной без авторизации")
    @Description("Переход на главную страницу без авторизации -- пользователь перенаправлен на страницу логина")
    @Severity(SeverityLevel.NORMAL)
    @Tag("regress")
    void unauthenticatedAccessToHomeTest() {
        homePage.openPage()
                .verifyLayoutIsOpen();
        homePage.verifyWelcomeHidden();
    }
}
