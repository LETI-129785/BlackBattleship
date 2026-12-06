package suite129785.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import suite129785.model.TestAccount;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Página-objeto da página de criação de torneios ("Tournament creation") (US08).
 *
 * <p>Criar um torneio exige sessão iniciada; se o site pedir login, esta
 * página usa o {@link LoginDialog}.</p>
 */
public class CreateTournamentPage extends BasePage {

    /** Parte do URL da página de criação de torneios. */
    public static final String URL_PART = "/t/create-tournament";

    /** Campo do nome do torneio. */
    @FindBy(id = "tf-name")
    private SelenideElement nameInput;

    /** Botão "Create and share" (gravado como {@code .btn-secondary}). */
    @FindBy(css = "button.tf__cta-btn")
    private SelenideElement createAndShareButton;

    /**
     * Botão "Go to tournament" do diálogo "Share with a group of persons", que
     * aparece depois de o torneio ser criado (gravado como {@code .p-3 > .btn}).
     */
    @FindBy(xpath = "//mat-dialog-container//*[self::a or self::button][contains(normalize-space(),'Go to tournament')]")
    private SelenideElement goToTournamentButton;

    /** Último nome escrito, para o repor se o formulário for limpo no login. */
    private String tournamentName = "";

    /**
     * Seleciona o campo do nome do torneio e escreve o nome indicado.
     *
     * @param name nome a dar ao torneio
     */
    @Step("Dar o nome \"{name}\" ao torneio")
    public void enterTournamentName(String name) {
        tournamentName = name;
        nameInput.shouldBe(visible).click();
        nameInput.setValue(name);
        humanPause();
    }

    /**
     * Clica em "Create and share" para criar o torneio. Se o site pedir login,
     * este é feito com a conta indicada e a criação é repetida.
     *
     * @param account conta papergames.io com que se faz login, se for pedido
     */
    @Step("Criar o torneio (\"Create and share\")")
    public void createAndShare(TestAccount account) {
        createAndShareButton.click();
        humanPause();

        LoginDialog login = page(LoginDialog.class);
        if (login.loginIfAsked(account)) {
            if (!nameInput.has(value(tournamentName))) {
                enterTournamentName(tournamentName);
            }
            createAndShareButton.click();
        }

        // O torneio foi criado quando aparece o diálogo "Share with a group of persons".
        goToTournamentButton.shouldBe(visible);
        humanPause();
    }

    /**
     * Clica em "Go to tournament" no diálogo de partilha.
     *
     * @return a página do torneio criado
     */
    @Step("Abrir o torneio criado (\"Go to tournament\")")
    public TournamentPage goToTournament() {
        goToTournamentButton.click();
        goToTournamentButton.should(disappear);
        webdriver().shouldNotHave(urlContaining(URL_PART));
        humanPause();
        return page(TournamentPage.class);
    }
}
