package suite129785.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

/**
 * Página-objeto da página principal do
 * <a href="https://papergames.io/en/battleship">Battleship Online</a>.
 *
 * <p>Daqui partem os cenários de jogar com um amigo (US03), jogar online
 * (US04) e criar um torneio (US08).</p>
 */
public class HomePage extends BasePage {

    /** Endereço da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Play with a friend" (localizador gravado no Selenium IDE). */
    @FindBy(css = ".w-100:nth-child(1) > .btn-lg .flex-grow-1")
    private SelenideElement playWithFriendButton;

    /** Botão "Play online with a random player". */
    @FindBy(xpath = "//button[contains(@class,'btn-secondary') and contains(normalize-space(),'Play online')]")
    private SelenideElement playOnlineButton;

    /** Botão "Create tournament". */
    @FindBy(css = "a.btn[href*='create-tournament']")
    private SelenideElement createTournamentButton;

    /**
     * Abre a página principal do Battleship Online e recusa os cookies, se
     * o diálogo aparecer.
     *
     * @return a página principal
     */
    @Step("Abrir a página do Battleship Online")
    public static HomePage openPage() {
        HomePage home = open(URL, HomePage.class);
        home.declineCookiesIfPresent();
        home.playOnlineButton.shouldBe(visible);
        humanPause();
        return home;
    }

    /**
     * Seleciona "Play with a friend" para criar uma sala privada.
     *
     * @param nickname nickname a usar se o site o pedir
     * @return a página da sala privada
     */
    @Step("Selecionar \"Play with a friend\" para criar uma sala privada")
    public PrivateRoomPage playWithFriend(String nickname) {
        playWithFriendButton.click();
        humanPause();
        enterNicknameIfAsked(nickname);
        webdriver().shouldHave(urlContaining(PrivateRoomPage.URL_PART));
        return page(PrivateRoomPage.class).waitUntilLoaded();
    }

    /**
     * Seleciona "Play online" para jogar contra um adversário aleatório e
     * espera que o sistema encontre um oponente e inicie o jogo.
     *
     * @param nickname nickname a usar se o site o pedir
     * @return a página do jogo online
     */
    @Step("Selecionar \"Play online\" e esperar por um adversário")
    public GamePage playOnline(String nickname) {
        playOnlineButton.click();
        humanPause();
        enterNicknameIfAsked(nickname);
        return page(GamePage.class).waitForGameStart(Duration.ofSeconds(60));
    }

    /**
     * Abre a página de criação de torneios através de "Create tournament".
     *
     * @return a página de criação de torneios
     */
    @Step("Abrir \"Create tournament\"")
    public CreateTournamentPage openCreateTournament() {
        createTournamentButton.click();
        webdriver().shouldHave(urlContaining(CreateTournamentPage.URL_PART));
        humanPause();
        return page(CreateTournamentPage.class);
    }

    /**
     * Indica se a página principal está aberta, com a opção "Play online"
     * disponível.
     *
     * @return {@code true} se a página principal estiver carregada
     */
    public boolean isLoaded() {
        return appears(playOnlineButton, Duration.ofSeconds(15));
    }
}
