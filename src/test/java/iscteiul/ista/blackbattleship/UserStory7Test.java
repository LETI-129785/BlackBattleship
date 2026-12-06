package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Page Test Class do cenário <b>UserStoryTest7</b> (TestSuite_129785.side).
 *
 * <p>Valida que, a partir do Battleship Online, o jogador consegue abrir a
 * página de guias de jogo (Game Guides).</p>
 *
 * <p>Esta classe contém apenas código JUnit; todas as interações com as páginas
 * (localizadores CSS/XPath) estão na Page Object Class {@link UserStory7}.</p>
 */
public class UserStory7Test {

    /**
     * Logger do Selenium, mantido numa referência estática para que o nível
     * definido não se perca (o {@code java.util.logging} só guarda referências
     * fracas aos loggers).
     */
    private static final Logger SELENIUM_LOGGER = Logger.getLogger("org.openqa.selenium");

    /** Tamanho da janela usado na gravação do cenário. */
    private static final Dimension WINDOW_SIZE = new Dimension(1468, 762);

    private WebDriver driver;
    private UserStory7 page;

    /**
     * Inicia o Chrome, define o tamanho da janela (como na gravação) e abre a
     * página do jogo Battleship Online.
     *
     * <p>Os avisos do Selenium sobre a versão do CDP (Chrome DevTools Protocol)
     * são silenciados: surgem quando o Chrome é mais recente do que o Selenium,
     * mas não afetam estes testes, que não usam o DevTools.</p>
     */
    @BeforeEach
    public void setUp() {
        SELENIUM_LOGGER.setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        // Definir o tamanho da janela do navegador
        driver.manage().window().setSize(WINDOW_SIZE);
        page = new UserStory7(driver);
        // Abrir o battleship
        page.open();
    }

    /**
     * Fecha o browser no fim de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário gravado no Selenium IDE: abrir o Battleship Online, abrir a
     * página de guias de jogo e fechar o browser.
     *
     * <p>Resultado esperado: a página "Game Guides" abre no endereço correto,
     * com o título e o cabeçalho esperados.</p>
     */
    @Test
    @DisplayName("US07 - Abrir a página de guias de jogo (Game Guides)")
    public void userStoryTest7() {
        // Posicionar a página no topo para navegação
        page.scrollToTop();
        // Abrir o battleship game-guides
        page.openGameGuides();
        // Definir o tamanho da janela do navegador nova
        driver.manage().window().setSize(WINDOW_SIZE);

        assertAll(
                () -> assertEquals(UserStory7.GAME_GUIDES_URL, page.getCurrentUrl(),
                        "Não foi aberta a página de guias de jogo"),
                () -> assertEquals(UserStory7.GAME_GUIDES_TITLE, page.getTitle()),
                () -> assertEquals("Game Guides", page.getGameGuidesHeading())
        );
    }
}
