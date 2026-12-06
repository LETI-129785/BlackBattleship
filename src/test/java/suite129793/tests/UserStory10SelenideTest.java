package suite129793.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import suite129793.pages.UserStory10Page;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da US10 com Selenide.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory10SelenideTest {

    /**
     * Configura o navegador e o Allure.
     */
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
     * Verifica o acesso à lista de amigos e ao chat.
     */
    @Test
    public void testFriendsAndChat() {
        UserStory10Page page = page(UserStory10Page.class);

        page.openFriends();
        page.verifyFriends();

        page.openChat();
        page.verifyChat();
        page.verifyChatMessage();
    }

    /**
     * Fecha o navegador após o teste.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
        SelenideLogger.removeListener("AllureSelenide");
    }
}