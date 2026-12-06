package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US10 - Lista de amigos e chat.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 page;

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
        page = new UserStory10(driver);
    }

    /**
     * Verifica o acesso à lista de amigos e ao chat.
     */
    @Test
    public void testFriendsAndChat() {
        page.openFriends();
        page.setWindowSize();

        assertEquals("Friends", page.getFriendsTitle());
        assertTrue(driver.getCurrentUrl().contains("/en/friends"));

        page.openChat();

        assertEquals("Messaging", page.getChatTitle());
        assertTrue(driver.getCurrentUrl().contains("/en/chat"));

        assertTrue(page.isChatMessageDisplayed());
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