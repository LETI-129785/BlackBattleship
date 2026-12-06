package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da US11 - Loja da plataforma.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 page;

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
        page = new UserStory11(driver);
    }

    /**
     * Verifica o acesso às categorias da loja.
     */
    @Test
    public void testShop() {

        page.openShop();
        page.setWindowSize();

        page.openCoins();
        assertEquals("Moedas", page.getCategoryTitle("Moedas"));

        page.openEmojis();
        assertEquals("Emojis", page.getCategoryTitle("Emojis"));

        page.openAvatars();
        assertEquals("Monstros", page.getCategoryTitle("Monstros"));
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