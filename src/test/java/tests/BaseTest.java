package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.remote.DesiredCapabilities;
import pages.*;
import config.ConfigReader;

import static com.codeborne.selenide.Selenide.closeWebDriver;  // освободить сессию

public class BaseTest {  // общий lifecycle: setup, ресурсы, teardown

    protected final LoginPage loginPage = new LoginPage();  // page object'ы теста
    protected final RegistrationPage registrationPage = new RegistrationPage();  // page object'ы теста
    protected final HomePage homePage = new HomePage();  // page object'ы теста

    @BeforeAll  // setup: конфигурация браузера на класс
    static void beforeAll() {
        Configuration.baseUrl = ConfigReader.testConfig.baseUrl();  // адрес тестируемого приложения
        Configuration.remote = System.getenv().getOrDefault("SELENOID_REMOTE_URL", "https://user1:1234@selenoid.qa.guru/wd/hub");
        Configuration.browser = ConfigReader.testConfig.browser();  // браузер прогона
        Configuration.browserSize = ConfigReader.testConfig.browserSize();  // размер окна
        Configuration.headless = ConfigReader.testConfig.headless();  // без видимого окна
        Configuration.timeout = ConfigReader.testConfig.timeout();  // таймаут ожиданий
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("selenoid:options", Map.of(
                "enableVNC", ConfigReader.testConfig.enableVnc(),
                "enableVideo", ConfigReader.testConfig.enableVideo(),
                "enableLog", ConfigReader.testConfig.enableLog(),
                "enableHAR", ConfigReader.testConfig.enableHar()));  // capabilities сессии фермы
        Configuration.browserCapabilities = caps;  // capabilities сессии фермы
        SelenideLogger.addListener("allure", new AllureSelenide());  // скриншот и page source на падении
    }

    @AfterEach  // закрытие сессии после теста
    void afterEach() {
        closeWebDriver();  // освободить сессию
    }
}
