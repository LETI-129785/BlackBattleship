package suite129785.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

/**
 * Página-objeto base do papergames.io, com os elementos e as ações comuns a
 * todas as páginas: diálogos que podem aparecer (cookies e nickname), o menu
 * lateral e as pausas que simulam o ritmo de um utilizador humano.
 *
 * <p>As páginas-objeto seguem os padrões <i>Page Object Model</i> e
 * <i>Page Factory</i>: os elementos são declarados com {@link FindBy} e
 * inicializados pelo Selenide através de {@code page(Classe.class)}.</p>
 */
public abstract class BasePage {

    /** Pausa entre ações, para simular o ritmo de um utilizador humano. */
    protected static final Duration HUMAN_PAUSE = Duration.ofMillis(1500);

    /** Tempo máximo de espera por diálogos que podem não aparecer. */
    protected static final Duration OPTIONAL_TIMEOUT = Duration.ofSeconds(5);

    /** Botão "Do not consent" do diálogo de consentimento de cookies. */
    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    /** Campo de texto do diálogo "Who are you?" para indicar o nickname. */
    @FindBy(xpath = "//mat-dialog-container//input[@formcontrolname='username']")
    private SelenideElement nicknameInput;

    /** Botão "Continue" do diálogo "Who are you?". */
    @FindBy(xpath = "//mat-dialog-container//button[@type='submit' and normalize-space()='Continue']")
    private SelenideElement nicknameContinueButton;

    /** Link "My tournaments" do menu lateral (ícone de troféu). */
    @FindBy(css = "a[href$='/t/my-tournaments']")
    private SelenideElement myTournamentsLink;

    /**
     * Recusa o consentimento de cookies, se o respetivo diálogo aparecer.
     */
    @Step("Recusar cookies (se o diálogo aparecer)")
    public void declineCookiesIfPresent() {
        if (appears(doNotConsentButton, OPTIONAL_TIMEOUT)) {
            doNotConsentButton.click();
        }
    }

    /**
     * Preenche o nickname, se o diálogo "Who are you?" aparecer
     * (acontece na primeira utilização do site num browser).
     *
     * @param nickname nickname a usar (entre 3 e 30 caracteres)
     */
    @Step("Indicar o nickname \"{nickname}\" (se for pedido)")
    public void enterNicknameIfAsked(String nickname) {
        if (appears(nicknameInput, OPTIONAL_TIMEOUT)) {
            nicknameInput.setValue(nickname);
            humanPause();
            nicknameContinueButton.click();
        }
    }

    /**
     * Abre a secção "My tournaments" através do ícone de troféu do menu lateral.
     *
     * @return a página "My tournaments"
     */
    @Step("Abrir \"My tournaments\" pelo ícone de troféu")
    public MyTournamentsPage openMyTournaments() {
        myTournamentsLink.click();
        webdriver().shouldHave(urlContaining(MyTournamentsPage.URL_PART));
        humanPause();
        return page(MyTournamentsPage.class);
    }

    /**
     * Espera, no máximo o tempo indicado, que um elemento fique visível,
     * sem falhar se isso não acontecer.
     *
     * @param element elemento a verificar
     * @param timeout tempo máximo de espera
     * @return {@code true} se o elemento ficou visível
     */
    protected static boolean appears(SelenideElement element, Duration timeout) {
        try {
            Wait().withTimeout(timeout).until(driver -> element.is(visible));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Faz uma pausa curta para que a execução se pareça com a de um humano.
     */
    protected static void humanPause() {
        sleep(HUMAN_PAUSE.toMillis());
    }
}
