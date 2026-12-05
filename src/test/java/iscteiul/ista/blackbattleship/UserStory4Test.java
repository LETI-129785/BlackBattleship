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

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest4</b> (TestSuite_129785.side).
 *
 * <p>Valida que um jogador consegue jogar online contra um adversário
 * aleatório: o sistema procura um oponente, inicia o jogo quando ambos estão
 * prontos e o jogador consegue sair do jogo.</p>
 *
 * <p>Esta classe contém apenas código JUnit; todas as interações com a página
 * (localizadores CSS/XPath) estão na Page Object Class {@link UserStory4}.</p>
 */
public class UserStory4Test {

    /**
     * Logger do Selenium, mantido numa referência estática para que o nível
     * definido não se perca (o {@code java.util.logging} só guarda referências
     * fracas aos loggers).
     */
    private static final Logger SELENIUM_LOGGER = Logger.getLogger("org.openqa.selenium");

    /** Nickname usado caso o site peça a identificação do jogador. */
    private static final String NICKNAME = "Tester129785";

    private WebDriver driver;
    private UserStory4 page;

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
        driver.manage().window().setSize(new Dimension(1468, 762));
        page = new UserStory4(driver);
        // Abrir a página do jogo Battleship Online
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
     * Cenário gravado no Selenium IDE: jogar online contra um adversário
     * aleatório e sair do jogo assim que este começa.
     *
     * <p>Resultado esperado: o sistema encontra um oponente e inicia o jogo
     * (sala {@code /en/r/...} com os dois tabuleiros visíveis); depois de
     * abandonar o jogo, o jogador volta à página principal.</p>
     */
    @Test
    @DisplayName("US04 - Jogar online contra um adversário aleatório e sair do jogo")
    public void userStoryTest4() {
        // Selecionar a opção para jogar online contra um adversário aleatório
        page.playOnline(NICKNAME);

        assertTrue(page.getCurrentUrl().contains(UserStory4.ROOM_URL_PART),
                "Deveria estar numa sala de jogo, mas o URL é " + page.getCurrentUrl());
        assertTrue(page.isGameStarted(), "O jogo online não foi iniciado");

        // Sair do jogo ("Abort game" + confirmação)
        page.abortGame();

        assertTrue(page.isOnMainPage(),
                "Deveria ter voltado à página principal, mas o URL é " + page.getCurrentUrl());
    }
}
