package suite129793.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import suite129793.pages.UserStory11Page;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da US11 com Selenide.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory11SelenideTest {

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
     * Verifica o acesso às categorias da loja.
     */
    @Test
    public void testShop() {
        UserStory11Page page = page(UserStory11Page.class);

        page.openShop();

        page.openCoins();
        page.verifyCategory("Moedas");

        page.openEmojis();
        page.verifyCategory("Emojis");

        page.openAvatars();
        page.verifyCategory("Monstros");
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