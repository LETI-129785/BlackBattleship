package suite129785.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import suite129785.pages.GameGuidesPage;
import suite129785.pages.HomePage;

/**
 * Teste de aceitação da <b>US07</b>: como jogador, quero consultar os guias de
 * jogo (Game Guides) a partir do Battleship Online.
 */
@Epic("Battleship Online")
@Feature("Guias de jogo")
@Owner("129785")
class US07GameGuidesTest extends BaseTest {

    /**
     * Abre o Battleship Online e depois a página de guias de jogo.
     */
    @Test
    @Story("US07 - Abrir a página de guias de jogo")
    @DisplayName("US07 - Abrir a página de guias de jogo (Game Guides)")
    @Description("Abre o Battleship Online e a seguir a página Game Guides; "
            + "verifica o URL, o título do separador e o cabeçalho.")
    @Severity(SeverityLevel.MINOR)
    void openGameGuides() {
        HomePage.openPage();

        GameGuidesPage guides = GameGuidesPage.openPage();
        guides.shouldBeOpen();
    }
}
