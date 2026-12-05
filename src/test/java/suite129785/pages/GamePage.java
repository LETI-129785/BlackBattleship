package suite129785.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Página-objeto de um jogo online contra um adversário aleatório (US04).
 */
public class GamePage extends BasePage {

    /** Parte do URL comum a todas as salas de jogo. */
    public static final String URL_PART = "/en/r/";

    /** Cabeçalho "Your boats" do tabuleiro do jogador, visível quando o jogo começa. */
    @FindBy(xpath = "//div[contains(@class,'header') and normalize-space()='Your boats']")
    private SelenideElement myBoardHeader;

    /**
     * Cabeçalhos do tabuleiro do adversário: "Your opponent's boats" enquanto
     * se espera pela jogada do adversário e "Attack your opponent!" quando é a
     * vez do jogador. Só um deles está visível de cada vez.
     */
    @FindBy(xpath = "//div[contains(@class,'wait-text') or contains(@class,'attack-text')]")
    private ElementsCollection opponentBoardHeaders;

    /** Botão "Abort game" da sala de jogo (gravado como {@code .btn}). */
    @FindBy(xpath = "//button[contains(@class,'btn-outline-dark') and normalize-space()='Abort game']")
    private SelenideElement abortGameButton;

    /** Botão "Abort game" do diálogo de confirmação (gravado como {@code .btn-danger}). */
    @FindBy(css = "mat-dialog-container .btn-danger")
    private SelenideElement confirmAbortButton;

    /**
     * Espera que o sistema encontre um oponente e o jogo comece.
     *
     * @param timeout tempo máximo de espera pelo oponente
     * @return esta página
     */
    GamePage waitForGameStart(Duration timeout) {
        myBoardHeader.shouldBe(visible, timeout);
        humanPause();
        return this;
    }

    /**
     * Verifica que o jogo começou: o browser está numa sala de jogo e estão
     * visíveis os dois tabuleiros e o botão para abandonar o jogo.
     */
    @Step("Verificar que o jogo online começou")
    public void shouldHaveGameStarted() {
        webdriver().shouldHave(urlContaining(URL_PART));
        myBoardHeader.shouldBe(visible);
        opponentBoardHeaders.findBy(visible).shouldBe(visible);
        abortGameButton.shouldBe(visible);
    }

    /**
     * Sai do jogo: clica em "Abort game" e confirma no diálogo
     * "Are you sure you want to continue?".
     *
     * @return a página principal, para onde o site volta depois de sair
     */
    @Step("Sair do jogo (\"Abort game\" e confirmar)")
    public HomePage abortGame() {
        abortGameButton.click();
        humanPause();
        confirmAbortButton.click();
        humanPause();
        return page(HomePage.class);
    }
}
