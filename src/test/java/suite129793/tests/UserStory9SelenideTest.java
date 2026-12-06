package suite129793.tests;

import com.codeborne.selenide.WebDriverConditions;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import suite129793.pages.UserStory9Page;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da US09 com Selenide.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory9SelenideTest {

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1200x900";
        Configuration.timeout = 30000;

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--user-data-dir="
                + System.getProperty("user.home")
                + "/SeleniumProfile");

        Configuration.browserCapabilities = options;

        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true));
    }

    /**
     * Verifica o acesso ao histórico de partidas.
     */
    @Test
    public void testMatchHistory() {
        UserStory9Page page = page(UserStory9Page.class);

        page.openBattleship();
        page.openHistory();

        webdriver().shouldHave(
                WebDriverConditions.title("History"));

        webdriver().shouldHave(
                WebDriverConditions.urlContaining(
                        "/match-history?gameType=Battleships"));

        assertEquals("History", page.getHistoryTitle());
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
        SelenideLogger.removeListener("AllureSelenide");
    }
}