package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para o cenário de teste <b>UserStoryTest8</b>
 * (TestSuite_129785.side), aplicado ao jogo
 * <a href="https://papergames.io/en/battleship">Battleship Online</a>.
 *
 * <p>User story: como jogador, quero criar um torneio de Battleship com um
 * nome à minha escolha e encontrá-lo depois na secção "My tournaments".</p>
 *
 * <p>Passos gravados no Selenium IDE (campo <i>description</i>):</p>
 * <ol>
 *     <li>Abrir a página inicial do jogo Battleship na plataforma Paper Games;</li>
 *     <li>Definir a resolução da janela do navegador;</li>
 *     <li>Abrir o menu ou secção de torneios ("Create tournament");</li>
 *     <li>Selecionar o campo do nome do torneio;</li>
 *     <li>Aguardar até que o campo do nome do torneio fique editável;</li>
 *     <li>Confirmar e avançar na criação do torneio ("Create and share");</li>
 *     <li>Concluir a criação / abrir a página do torneio criado ("Go to tournament");</li>
 *     <li>Abrir o menu de torneios através do ícone de troféu ("My tournaments").</li>
 * </ol>
 *
 * <p>Seguindo o padrão <i>Page Object Model</i>, esta classe concentra todos os
 * localizadores (CSS/XPath) e as interações com as páginas web. A classe de
 * testes {@code UserStory8Test} apenas invoca os métodos aqui definidos.</p>
 *
 * <p>Criar um torneio exige sessão iniciada. Como o browser aberto pelo
 * WebDriver começa sempre sem sessão, a classe trata também o diálogo de
 * login ("Welcome back!") com email e password.</p>
 */
public class UserStory8 {

    /** Endereço da página principal do jogo. */
    public static final String PAGE_URL = "https://papergames.io/en/battleship";

    /** Parte do URL da página de criação de torneios. */
    public static final String CREATE_TOURNAMENT_URL_PART = "/t/create-tournament";

    /** Parte do URL da página "My tournaments". */
    public static final String MY_TOURNAMENTS_URL_PART = "/t/my-tournaments";

    /** Pausa entre ações, para simular o ritmo de um utilizador humano. */
    private static final Duration HUMAN_PAUSE = Duration.ofMillis(1500);

    /** Tempo máximo de espera explícita por elementos da página. */
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    /** Tempo máximo de espera por diálogos que podem não aparecer. */
    private static final Duration OPTIONAL_TIMEOUT = Duration.ofSeconds(5);

    // ----------------------------------------------------------------------
    // Localizadores
    // ----------------------------------------------------------------------

    /** Botão "Do not consent" do diálogo de consentimento de cookies. */
    private static final By DO_NOT_CONSENT_BUTTON = By.cssSelector("button.fc-cta-do-not-consent");

    /**
     * Botão "Create tournament" da página principal (gravado como
     * {@code .position-relative > .front}).
     */
    private static final By CREATE_TOURNAMENT_BUTTON =
            By.cssSelector("a.btn[href*='create-tournament']");

    /** Campo do nome do torneio. */
    private static final By TOURNAMENT_NAME_INPUT = By.id("tf-name");

    /** Botão "Create and share" (gravado como {@code .btn-secondary}). */
    private static final By CREATE_AND_SHARE_BUTTON = By.cssSelector("button.tf__cta-btn");

    /** Qualquer diálogo aberto (Angular Material). */
    private static final By DIALOG = By.cssSelector("mat-dialog-container");

    /** Botão "Continue with email" do diálogo de login. */
    private static final By CONTINUE_WITH_EMAIL_BUTTON =
            By.xpath("//mat-dialog-container//button[normalize-space()='Continue with email']");

    /** Link "Already have an account?" que passa do registo para o login. */
    private static final By ALREADY_HAVE_ACCOUNT_LINK =
            By.xpath("//mat-dialog-container//a[normalize-space()='Already have an account?']");

    /** Campo de email do formulário de login. */
    private static final By LOGIN_EMAIL_INPUT = By.cssSelector("mat-dialog-container input[type='email']");

    /** Campo de password do formulário de login. */
    private static final By LOGIN_PASSWORD_INPUT = By.cssSelector("mat-dialog-container input[type='password']");

    /** Botão "Login" do formulário de login. */
    private static final By LOGIN_SUBMIT_BUTTON =
            By.xpath("//mat-dialog-container//button[@type='submit' and normalize-space()='Login']");

    /**
     * Botão "Go to tournament" do diálogo "Share with a group of persons",
     * que aparece depois de o torneio ser criado (gravado como {@code .p-3 > .btn}).
     */
    private static final By GO_TO_TOURNAMENT_BUTTON = By.xpath(
            "//mat-dialog-container//*[self::a or self::button][contains(normalize-space(),'Go to tournament')]");

    /** Link "My tournaments" do menu lateral (ícone de troféu {@code .fa-trophy}). */
    private static final By MY_TOURNAMENTS_LINK = By.cssSelector("a[href$='/t/my-tournaments']");

    // ----------------------------------------------------------------------

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Último nome de torneio escrito, para o repor se o formulário for limpo no login. */
    private String tournamentName = "";

    /**
     * Cria o Page Object associado a um WebDriver já inicializado.
     *
     * @param driver instância do WebDriver usada para interagir com o browser
     */
    public UserStory8(WebDriver driver) {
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
     * Abre a página de criação de torneios através do botão "Create tournament".
     */
    public void openCreateTournament() {
        wait.until(ExpectedConditions.elementToBeClickable(CREATE_TOURNAMENT_BUTTON)).click();
        wait.until(ExpectedConditions.urlContains(CREATE_TOURNAMENT_URL_PART));
        humanPause();
    }

    /**
     * Seleciona o campo do nome do torneio, espera que fique editável e
     * escreve o nome indicado.
     *
     * @param name nome a dar ao torneio
     */
    public void enterTournamentName(String name) {
        this.tournamentName = name;
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(TOURNAMENT_NAME_INPUT));
        input.click();
        input.clear();
        input.sendKeys(name);
        humanPause();
    }

    /**
     * Clica em "Create and share" para criar o torneio. Se o site pedir login,
     * este é feito com as credenciais indicadas e a criação é repetida.
     *
     * @param email    email da conta papergames.io
     * @param password password da conta papergames.io
     */
    public void createTournament(String email, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(CREATE_AND_SHARE_BUTTON)).click();
        humanPause();

        if (loginIfAsked(email, password)) {
            // Depois do login, garante-se que o nome continua preenchido e volta-se a criar.
            WebElement input = wait.until(ExpectedConditions.elementToBeClickable(TOURNAMENT_NAME_INPUT));
            if (!tournamentName.equals(input.getAttribute("value"))) {
                enterTournamentName(tournamentName);
            }
            wait.until(ExpectedConditions.elementToBeClickable(CREATE_AND_SHARE_BUTTON)).click();
        }

        // O torneio foi criado quando aparece o diálogo "Share with a group of persons".
        wait.until(ExpectedConditions.visibilityOfElementLocated(GO_TO_TOURNAMENT_BUTTON));
        humanPause();
    }

    /**
     * Clica em "Go to tournament" no diálogo de partilha e espera que a página
     * do torneio criado abra.
     */
    public void goToTournament() {
        wait.until(ExpectedConditions.elementToBeClickable(GO_TO_TOURNAMENT_BUTTON)).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains(CREATE_TOURNAMENT_URL_PART)));
        humanPause();
    }

    /**
     * Abre a secção "My tournaments" através do ícone de troféu do menu lateral.
     * Fecha antes qualquer diálogo que tape o menu.
     */
    public void openMyTournaments() {
        closeDialogIfOpen();
        wait.until(ExpectedConditions.elementToBeClickable(MY_TOURNAMENTS_LINK)).click();
        wait.until(ExpectedConditions.urlContains(MY_TOURNAMENTS_URL_PART));
        humanPause();
    }

    /**
     * Indica se um torneio com o nome indicado aparece na página aberta
     * (por exemplo, na lista de "My tournaments").
     *
     * @param name nome do torneio
     * @return {@code true} se o nome estiver visível na página
     */
    public boolean isTournamentListed(String name) {
        By tournament = By.xpath("//*[contains(normalize-space(text()), '" + name + "')]");
        try {
            wait.until(d -> d.findElements(tournament).stream().anyMatch(WebElement::isDisplayed));
            return true;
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
     * Faz login pelo formulário de email/password, se o diálogo de login aparecer.
     *
     * @param email    email da conta
     * @param password password da conta
     * @return {@code true} se foi feito login; {@code false} se o diálogo não apareceu
     */
    private boolean loginIfAsked(String email, String password) {
        try {
            new WebDriverWait(driver, OPTIONAL_TIMEOUT)
                    .until(ExpectedConditions.elementToBeClickable(CONTINUE_WITH_EMAIL_BUTTON))
                    .click();
        } catch (TimeoutException e) {
            return false; // Já existe sessão iniciada.
        }
        humanPause();
        wait.until(ExpectedConditions.elementToBeClickable(ALREADY_HAVE_ACCOUNT_LINK)).click();
        humanPause();

        wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_EMAIL_INPUT)).sendKeys(email);
        driver.findElement(LOGIN_PASSWORD_INPUT).sendKeys(password);
        humanPause();
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_SUBMIT_BUTTON)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(DIALOG));
        humanPause();
        return true;
    }

    /**
     * Fecha (com a tecla Escape) qualquer diálogo que esteja aberto.
     */
    private void closeDialogIfOpen() {
        if (!driver.findElements(DIALOG).isEmpty()) {
            new Actions(driver).sendKeys(Keys.ESCAPE).perform();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(DIALOG));
            humanPause();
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
