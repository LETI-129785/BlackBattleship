package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US12 - Navegação entre jogos.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 page;

    /**
     * Inicializa o navegador com o perfil permanente.
     */
    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--user-data-dir="
                + System.getProperty("user.home")
                + "/SeleniumProfile");

        driver = new ChromeDriver(options);
        page = new UserStory12(driver);
    }

    /**
     * Verifica a navegação entre os diferentes jogos.
     */
    @Test
    public void testGameNavigation() {

        page.setWindowSize();
        page.openBattleship();

        page.selectGame("tic-tac-toe");
        assertTrue(page.getGameUrl("tic-tac-toe")
                .contains("/en/tic-tac-toe"));

        page.selectGame("connect4");
        assertTrue(page.getGameUrl("connect4")
                .contains("/en/connect4"));

        page.selectGame("chess");
        assertTrue(page.getGameUrl("chess")
                .contains("/en/chess"));
    }

    /**
     * Fecha o navegador após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}