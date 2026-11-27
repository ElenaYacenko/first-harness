package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

public class RegistrationPage extends BasePage {  // Page Object — элементы и действия страницы
    private final SelenideElement registerForm = el("register-form");  // элемент по data-testid
    private final SelenideElement loginInput = el("register-login-input");  // элемент по data-testid
    private final SelenideElement passwordInput = el("register-password-input");  // элемент по data-testid
    private final SelenideElement confirmPasswordInput = el("confirm-password-input");  // элемент по data-testid
    private final SelenideElement submitButton = el("register-submit-button");  // элемент по data-testid
    private final SelenideElement errorMessage = el("register-error-message");  // элемент по data-testid

    @Step("Открыть страницу /register")
    public RegistrationPage openPage() {
        open("/register");
        return this;
    }

    @Step("Ввести логин: {userName}")
    public RegistrationPage setUserName(String userName) {
        loginInput.setValue(userName);
        return this;
    }

    @Step("Ввести пароль")
    public RegistrationPage setPassword(String password) {
        passwordInput.setValue(password);
        return this;
    }

    @Step("Подтвердить пароль")
    public RegistrationPage confirmPassword(String password) {
        confirmPasswordInput.setValue(password);
        return this;
    }

    @Step("Отправить форму регистрации")
    public HomePage submit() {
        submitButton.click();
        return new HomePage();
    }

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
}
