package suite129785.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.title;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.url;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Página-objeto da página de guias de jogo
 * (<a href="https://papergames.io/docs/game-guides/">Game Guides</a>) (US07).
 */
public class GameGuidesPage extends BasePage {

    /** Endereço da página de guias de jogo. */
    public static final String URL = "https://papergames.io/docs/game-guides/";

    /** Título (separador do browser) esperado. */
    public static final String TITLE = "Game Guides | papergames.io";

    /** Título principal (h1) da página. */
    @FindBy(css = "article h1, main h1")
    private SelenideElement heading;

    /**
     * Posiciona a página atual no topo e abre a página de guias de jogo.
     *
     * @return a página de guias de jogo
     */
    @Step("Abrir a página de guias de jogo (Game Guides)")
    public static GameGuidesPage openPage() {
        executeJavaScript("window.scrollTo(0, 0)");
        humanPause();
        GameGuidesPage guides = open(URL, GameGuidesPage.class);
        humanPause();
        return guides;
    }

    /**
     * Verifica que a página de guias de jogo abriu: URL, título do separador
     * e cabeçalho "Game Guides".
     */
    @Step("Verificar que a página Game Guides está aberta")
    public void shouldBeOpen() {
        webdriver().shouldHave(url(URL));
        heading.shouldHave(exactText("Game Guides"));
        assertEquals(TITLE, title());
    }
}
