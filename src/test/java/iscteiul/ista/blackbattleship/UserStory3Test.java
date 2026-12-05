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
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest3</b> (TestSuite_129785.side).
 *
 * <p>Valida que um jogador consegue criar uma sala privada no Battleship Online
 * através da opção "Play with a friend" e obter/copiar o link de convite.</p>
 *
 * <p>Esta classe contém apenas código JUnit; todas as interações com a página
 * (localizadores CSS/XPath) estão na Page Object Class {@link UserStory3}.</p>
 */
public class UserStory3Test {

    /**
     * Logger do Selenium, mantido numa referência estática para que o nível
     * definido não se perca (o {@code java.util.logging} só guarda referências
     * fracas aos loggers).
     */
    private static final Logger SELENIUM_LOGGER = Logger.getLogger("org.openqa.selenium");

    /** Nickname usado caso o site peça a identificação do jogador. */
    private static final String NICKNAME = "Tester129785";

    private WebDriver driver;
    private UserStory3 page;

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
        page = new UserStory3(driver);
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
     * Cenário completo gravado no Selenium IDE: criar sala privada, clicar no
     * ícone de copiar e clicar no link de convite.
     *
     * <p>Resultado esperado: o browser fica numa sala privada, o link de
     * convite é apresentado e aponta para essa sala, e o site mostra o
     * feedback visual de cópia.</p>
     */
    @Test
    @DisplayName("US03 - Criar sala privada e copiar o link de convite")
    public void userStoryTest3() {
        // Selecionar a opção "Play with a friend" para criar uma sala privada
        page.playWithFriend(NICKNAME);
        // Clicar no ícone de copiar o link de convite
        page.clickCopyIcon();
        // Clicar no texto/caixa do link de convite gerado
        page.clickInviteLink();

        String inviteLink = page.getInviteLink();
        assertAll(
                () -> assertTrue(page.getCurrentUrl().startsWith(UserStory3.ROOM_URL_PREFIX),
                        "Deveria estar numa sala privada, mas o URL é " + page.getCurrentUrl()),
                () -> assertTrue(inviteLink.startsWith(UserStory3.ROOM_URL_PREFIX),
                        "Link de convite inesperado: " + inviteLink),
                () -> assertTrue(inviteLink.startsWith(page.getCurrentUrl()),
                        "O link de convite deveria apontar para a sala atual"),
                () -> assertTrue(page.isCopyFeedbackShown(),
                        "O site não mostrou o feedback de link copiado")
        );
    }
}
