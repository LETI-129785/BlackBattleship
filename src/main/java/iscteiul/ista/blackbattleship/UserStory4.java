package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para o cenário de teste <b>UserStoryTest4</b>
 * (TestSuite_129785.side), aplicado ao jogo
 * <a href="https://papergames.io/en/battleship">Battleship Online</a>.
 *
 * <p>User story: como jogador, quero jogar online contra um adversário
 * aleatório, para que o sistema procure um oponente e inicie o jogo assim que
 * ambos os jogadores estiverem prontos.</p>
 *
 * <p>Passos gravados no Selenium IDE (campo <i>description</i>):</p>
 * <ol>
 *     <li>Abrir a página do jogo Battleship Online;</li>
 *     <li>Definir o tamanho da janela do navegador;</li>
 *     <li>Selecionar a opção para jogar online contra um adversário aleatório;</li>
 *     <li>Interagir com o botão de estado/ação na sala de espera multijogador
 *         ("Abort game");</li>
 *     <li>Clicar no botão para cancelar/sair da procura de partida online
 *         (confirmação "Abort game");</li>
 *     <li>Fechar a página.</li>
 * </ol>
 *
 * <p>Seguindo o padrão <i>Page Object Model</i>, esta classe concentra todos os
 * localizadores (CSS/XPath) e as interações com a página web. A classe de
 * testes {@code UserStory4Test} apenas invoca os métodos aqui definidos.</p>
 *
 * <p>Além dos passos gravados, a classe trata dois diálogos que surgem num
 * perfil de browser "limpo" (como o criado pelo WebDriver): o pedido de
 * consentimento de cookies e o pedido de <i>nickname</i>.</p>
 */
public class UserStory4 {

    /** Endereço da página principal do jogo. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Parte do URL comum a todas as salas de jogo. */
    public static final String ROOM_URL_PART = "/en/r/";

    /** Pausa entre ações, para simular o ritmo de um utilizador humano. */
    private static final Duration HUMAN_PAUSE = Duration.ofMillis(1500);

    /** Tempo máximo de espera explícita por elementos da página. */
    private static final Duration TIMEOUT = Duration.ofSeconds(15);

    /** Tempo máximo de espera até o sistema encontrar um oponente. */
    private static final Duration MATCHMAKING_TIMEOUT = Duration.ofSeconds(60);

    /** Tempo máximo de espera por diálogos que podem não aparecer. */
    private static final Duration OPTIONAL_TIMEOUT = Duration.ofSeconds(5);

    // ----------------------------------------------------------------------
    // Localizadores
    // ----------------------------------------------------------------------

    /** Botão "Do not consent" do diálogo de consentimento de cookies. */
    private static final By DO_NOT_CONSENT_BUTTON = By.cssSelector("button.fc-cta-do-not-consent");

    /**
     * Botão "Play online with a random player". Foi gravado como
     * {@code .btn-secondary:nth-child(2)}; usa-se o texto do botão por ser mais estável.
     */
    private static final By PLAY_ONLINE_BUTTON =
            By.xpath("//button[contains(@class,'btn-secondary') and contains(normalize-space(),'Play online')]");

    /** Campo de texto do diálogo "Who are you?" para indicar o nickname. */
    private static final By NICKNAME_INPUT =
            By.xpath("//mat-dialog-container//input[@formcontrolname='username']");

    /** Botão "Continue" do diálogo "Who are you?". */
    private static final By NICKNAME_CONTINUE_BUTTON =
            By.xpath("//mat-dialog-container//button[@type='submit' and normalize-space()='Continue']");

    /** Cabeçalho "Your boats" do tabuleiro do jogador, visível quando o jogo começa. */
    private static final By MY_BOARD_HEADER =
            By.xpath("//div[contains(@class,'header') and normalize-space()='Your boats']");

    /**
     * Cabeçalho do tabuleiro do adversário. Mostra "Your opponent's boats"
     * enquanto se espera pela jogada do adversário e "Attack your opponent!"
     * quando é a vez do jogador, por isso aceitam-se os dois.
     */
    private static final By OPPONENT_BOARD_HEADER =
            By.xpath("//div[contains(@class,'wait-text') or contains(@class,'attack-text')]");

    /** Botão "Abort game" da sala de jogo (gravado como {@code .btn}). */
    private static final By ABORT_GAME_BUTTON =
            By.xpath("//button[contains(@class,'btn-outline-dark') and normalize-space()='Abort game']");

    /** Botão "Abort game" do diálogo de confirmação (gravado como {@code .btn-danger}). */
    private static final By CONFIRM_ABORT_BUTTON = By.cssSelector("mat-dialog-container .btn-danger");

    // ----------------------------------------------------------------------

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Cria o Page Object associado a um WebDriver já inicializado.
     *
     * @param driver instância do WebDriver usada para interagir com o browser
     */
    public UserStory4(WebDriver driver) {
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
     * Seleciona a opção para jogar online contra um adversário aleatório e
     * espera que o sistema encontre um oponente e inicie o jogo.
     * Se o site pedir um nickname (primeira utilização), este é preenchido
     * com o valor indicado.
     *
     * @param nickname nickname a usar se o diálogo "Who are you?" aparecer
     *                 (entre 3 e 30 caracteres)
     */
    public void playOnline(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(PLAY_ONLINE_BUTTON)).click();
        humanPause();
        enterNicknameIfAsked(nickname);
        new WebDriverWait(driver, MATCHMAKING_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(MY_BOARD_HEADER));
        humanPause();
    }

    /**
     * Indica se o jogo começou, isto é, se estão visíveis o tabuleiro do
     * jogador, o tabuleiro do adversário e o botão para abandonar o jogo.
     *
     * @return {@code true} se o jogo online foi iniciado
     */
    public boolean isGameStarted() {
        return isVisible(MY_BOARD_HEADER)
                && isVisible(OPPONENT_BOARD_HEADER)
                && isVisible(ABORT_GAME_BUTTON);
    }

    /**
     * Sai do jogo: clica em "Abort game" e confirma no diálogo
     * "Are you sure you want to continue?".
     */
    public void abortGame() {
        wait.until(ExpectedConditions.elementToBeClickable(ABORT_GAME_BUTTON)).click();
        humanPause();
        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_ABORT_BUTTON)).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains(ROOM_URL_PART)));
        humanPause();
    }

    /**
     * Indica se o browser está de volta à página principal do jogo, com a
     * opção "Play online" disponível.
     *
     * @return {@code true} se a página principal está aberta
     */
    public boolean isOnMainPage() {
        return driver.getCurrentUrl().startsWith(PAGE_URL) && isVisible(PLAY_ONLINE_BUTTON);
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
     * Verifica se pelo menos um dos elementos encontrados pelo localizador fica
     * visível dentro do tempo de espera normal.
     *
     * @param locator localizador do(s) elemento(s)
     * @return {@code true} se algum elemento estiver visível
     */
    private boolean isVisible(By locator) {
        try {
            wait.until(d -> d.findElements(locator).stream().anyMatch(WebElement::isDisplayed));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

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
