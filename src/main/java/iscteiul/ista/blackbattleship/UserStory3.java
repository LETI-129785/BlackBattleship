package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para o cenário de teste <b>UserStoryTest3</b>
 * (TestSuite_129785.side), aplicado ao jogo
 * <a href="https://papergames.io/en/battleship">Battleship Online</a>.
 *
 * <p>User story: como jogador, quero criar uma sala privada e obter um link de
 * convite para poder jogar com um amigo.</p>
 *
 * <p>Passos gravados no Selenium IDE (campo <i>description</i>):</p>
 * <ol>
 *     <li>Abrir a página do jogo Battleship Online;</li>
 *     <li>Definir o tamanho da janela do navegador;</li>
 *     <li>Selecionar a opção "Play with a friend" para criar uma sala privada;</li>
 *     <li>Clicar no ícone de copiar o link de convite;</li>
 *     <li>Clicar no texto/caixa do link de convite gerado;</li>
 *     <li>Fechar a janela do navegador no fim do teste.</li>
 * </ol>
 *
 * <p>Seguindo o padrão <i>Page Object Model</i>, esta classe concentra todos os
 * localizadores (CSS/XPath) e as interações com a página web. A classe de
 * testes {@code UserStory3Test} apenas invoca os métodos aqui definidos.</p>
 *
 * <p>Além dos passos gravados, a classe trata dois diálogos que surgem num
 * perfil de browser "limpo" (como o criado pelo WebDriver) e que não apareceram
 * durante a gravação: o pedido de consentimento de cookies e o pedido de
 * <i>nickname</i>.</p>
 */
public class UserStory3 {

    /** Endereço da página principal do jogo. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Prefixo esperado para os links de convite e para o URL de uma sala privada. */
    public static final String ROOM_URL_PREFIX = "https://papergames.io/en/r/";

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

    /** Botão "Play with a friend" (localizador gravado no Selenium IDE). */
    private static final By PLAY_WITH_FRIEND_BUTTON =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");

    /** Campo de texto do diálogo "Who are you?" para indicar o nickname. */
    private static final By NICKNAME_INPUT =
            By.xpath("//mat-dialog-container//input[@formcontrolname='username']");

    /** Botão "Continue" do diálogo "Who are you?". */
    private static final By NICKNAME_CONTINUE_BUTTON =
            By.xpath("//mat-dialog-container//button[@type='submit' and normalize-space()='Continue']");

    /**
     * Ícone de copiar o link de convite. Foi gravado como {@code .fa-copy > path},
     * mas usa-se o elemento {@code fa-icon} que contém o SVG, por ser mais estável.
     */
    private static final By COPY_ICON = By.cssSelector(".copy-text fa-icon");

    /** Texto do link de convite gerado (localizador gravado no Selenium IDE). */
    private static final By INVITE_LINK_TEXT = By.cssSelector(".copy-text > span");

    // ----------------------------------------------------------------------

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado a um WebDriver já inicializado.
     *
     * @param driver instância do WebDriver usada para interagir com o browser
     */
    public UserStory3(WebDriver driver) {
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
        humanPause();
    }

    /**
     * Seleciona a opção "Play with a friend" para criar uma sala privada.
     * Se o site pedir um nickname (primeira utilização), este é preenchido
     * com o valor indicado.
     *
     * @param nickname nickname a usar se o diálogo "Who are you?" aparecer
     *                 (entre 3 e 30 caracteres)
     */
    public void playWithFriend(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_WITH_FRIEND_BUTTON)).click();
        humanPause();
        enterNicknameIfAsked(nickname);
        wait.until(ExpectedConditions.urlContains("/en/r/"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(INVITE_LINK_TEXT));
        humanPause();
    }

    /**
     * Passa o cursor sobre o ícone de copiar o link de convite e clica nele.
     *
     * <p>O Selenium considera o ícone SVG como "não visível" ({@code isDisplayed()}
     * devolve {@code false}), embora esteja no ecrã. Por isso espera-se apenas
     * pela sua presença e o clique é feito através de {@link Actions}, que move
     * o rato até ao ícone, tal como faria um utilizador.</p>
     */
    public void clickCopyIcon() {
        WebElement icon = wait.until(ExpectedConditions.presenceOfElementLocated(COPY_ICON));
        new Actions(driver)
                .moveToElement(icon)
                .pause(Duration.ofMillis(500))
                .click()
                .perform();
        humanPause();
    }

    /**
     * Clica no texto/caixa do link de convite gerado (que também copia o link).
     */
    public void clickInviteLink() {
        wait.until(ExpectedConditions.elementToBeClickable(INVITE_LINK_TEXT)).click();
        humanPause();
    }

    /**
     * Devolve o link de convite apresentado na sala privada.
     *
     * @return texto do link de convite (ex.: {@code https://papergames.io/en/r/abc123/214})
     */
    public String getInviteLink() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(INVITE_LINK_TEXT)).getText().trim();
    }

    /**
     * Indica se o site deu feedback visual de que o link foi copiado
     * (o texto do link recebe a animação {@code bounceIn} após o clique).
     *
     * @return {@code true} se a animação de cópia foi aplicada ao link
     */
    public boolean isCopyFeedbackShown() {
        try {
            return wait.until(ExpectedConditions.attributeContains(INVITE_LINK_TEXT, "class", "bounceIn"));
        } catch (TimeoutException e) {
            return false;
        }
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
     * Preenche o nickname, se o diálogo "Who are you?" aparecer.
     *
     * @param nickname nickname a introduzir
     */
    private void enterNicknameIfAsked(String nickname) {
        try {
            WebElement input = new WebDriverWait(driver, OPTIONAL_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
            input.clear();
            input.sendKeys(nickname);
            humanPause();
            wait.until(ExpectedConditions.elementToBeClickable(NICKNAME_CONTINUE_BUTTON)).click();
        } catch (TimeoutException ignored) {
            // O site já conhece o jogador: nada a fazer.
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
