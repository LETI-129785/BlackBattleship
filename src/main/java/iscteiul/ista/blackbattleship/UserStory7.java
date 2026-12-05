package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para o cenário de teste <b>UserStoryTest7</b>
 * (TestSuite_129785.side), aplicado ao jogo
 * <a href="https://papergames.io/en/battleship">Battleship Online</a>.
 *
 * <p>User story: como jogador, quero consultar os guias de jogo
 * (<a href="https://papergames.io/docs/game-guides/">Game Guides</a>) a partir
 * do Battleship Online.</p>
 *
 * <p>Passos gravados no Selenium IDE (campo <i>description</i>):</p>
 * <ol>
 *     <li>Abrir o battleship;</li>
 *     <li>Definir o tamanho da janela do navegador;</li>
 *     <li>Posicionar a página no topo para navegação;</li>
 *     <li>Abrir o battleship game-guides;</li>
 *     <li>Definir o tamanho da janela do navegador nova;</li>
 *     <li>Fechar o browser.</li>
 * </ol>
 *
 * <p>Seguindo o padrão <i>Page Object Model</i>, esta classe concentra todos os
 * localizadores (CSS/XPath) e as interações com as páginas web. A classe de
 * testes {@code UserStory7Test} apenas invoca os métodos aqui definidos.</p>
 */
public class UserStory7 {

    /** Endereço da página principal do jogo. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Endereço da página de guias de jogo. */
    public static final String GAME_GUIDES_URL = "https://papergames.io/docs/game-guides/";

    /** Título (separador do browser) esperado na página de guias de jogo. */
    public static final String GAME_GUIDES_TITLE = "Game Guides | papergames.io";

    /** Pausa entre ações, para simular o ritmo de um utilizador humano. */
    private static final Duration HUMAN_PAUSE = Duration.ofMillis(1500);

    /** Tempo máximo de espera explícita por elementos da página. */
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    /** Tempo máximo de espera por diálogos que podem não aparecer. */
    private static final Duration OPTIONAL_TIMEOUT = Duration.ofSeconds(5);

    // ----------------------------------------------------------------------
    // Localizadores
    // ----------------------------------------------------------------------

    /** Botão "Do not consent" do diálogo de consentimento de cookies. */
    private static final By DO_NOT_CONSENT_BUTTON = By.cssSelector("button.fc-cta-do-not-consent");

    /** Botão "Play online" da página principal, usado para confirmar que esta abriu. */
    private static final By PLAY_ONLINE_BUTTON =
            By.xpath("//button[contains(@class,'btn-secondary') and contains(normalize-space(),'Play online')]");

    /** Título principal (h1) da página de guias de jogo. */
    private static final By GAME_GUIDES_HEADING = By.cssSelector("article h1, main h1");

    // ----------------------------------------------------------------------

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado a um WebDriver já inicializado.
     *
     * @param driver instância do WebDriver usada para interagir com o browser
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    /**
     * Abre a página do jogo Battleship Online e, caso apareça, recusa o
     * diálogo de consentimento de cookies.
     */
    public void open() {
        driver.get(PAGE_URL);
        declineCookiesIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(PLAY_ONLINE_BUTTON));
        humanPause();
    }

    /**
     * Posiciona a página no topo para navegação.
     */
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
        humanPause();
    }

    /**
     * Abre a página de guias de jogo (Game Guides) e espera que o título
     * principal fique visível.
     */
    public void openGameGuides() {
        driver.get(GAME_GUIDES_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(GAME_GUIDES_HEADING));
        humanPause();
    }

    /**
     * Devolve o título (separador do browser) da página aberta.
     *
     * @return título da página
     */
    public String getTitle() {
        return driver.getTitle();
    }

    /**
     * Devolve o texto do título principal (h1) da página de guias de jogo.
     *
     * @return texto do h1 (ex.: "Game Guides")
     */
    public String getGameGuidesHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(GAME_GUIDES_HEADING)).getText().trim();
    }

    /**
     * Devolve o URL atual do browser.
     *
     * @return URL da página aberta
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // ----------------------------------------------------------------------
    // Métodos auxiliares
    // ----------------------------------------------------------------------

    /**
     * Recusa o consentimento de cookies, se o respetivo diálogo aparecer.
     */
    private void declineCookiesIfPresent() {
        try {
            new WebDriverWait(driver, OPTIONAL_TIMEOUT)
                    .until(ExpectedConditions.elementToBeClickable(DO_NOT_CONSENT_BUTTON))
                    .click();
        } catch (TimeoutException ignored) {
            // O diálogo não apareceu: nada a fazer.
        }
    }

    /**
     * Faz uma pausa curta para que a execução se pareça com a de um humano.
     */
    private void humanPause() {
        try {
            Thread.sleep(HUMAN_PAUSE.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
