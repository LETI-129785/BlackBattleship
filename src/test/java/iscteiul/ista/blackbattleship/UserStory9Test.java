package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da US09 - Histórico de partidas.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 page;

    /**
     * Inicializa o navegador com um perfil permanente.
     */
    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--user-data-dir="
                + System.getProperty("user.home")
                + "/SeleniumProfile");

        driver = new ChromeDriver(options);
        page = new UserStory9(driver);
    }

    /**
     * Verifica o acesso ao histórico de partidas de Battleship.
     */
    @Test
    public void testMatchHistory() {
        page.openBattleship();
        page.setWindowSize();
        page.rejectCookies();
        page.openHistory();

        assertEquals("History", page.getHistoryTitle());

        assertTrue(driver.getCurrentUrl().contains(
                "/match-history?gameType=Battleships"));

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