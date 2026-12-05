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
import suite129785.pages.GamePage;
import suite129785.pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US04</b>: como jogador, quero jogar online contra um
 * adversário aleatório, para que o sistema procure um oponente e inicie o jogo
 * assim que ambos os jogadores estiverem prontos.
 */
@Epic("Battleship Online")
@Feature("Jogar online")
@Owner("129785")
class US04OnlineGameTest extends BaseTest {

    /**
     * Pede um jogo online, espera que o sistema encontre um oponente e, quando
     * o jogo começa, sai do jogo.
     */
    @Test
    @Story("US04 - Jogar online contra um adversário aleatório")
    @DisplayName("US04 - Jogar online contra um adversário aleatório e sair do jogo")
    @Description("Seleciona \"Play online\", espera pelo início do jogo (dois tabuleiros visíveis) "
            + "e abandona-o com \"Abort game\"; o jogador volta à página principal.")
    @Severity(SeverityLevel.CRITICAL)
    void playOnlineAgainstRandomPlayerAndLeave() {
        GamePage game = HomePage.openPage().playOnline(NICKNAME);
        game.shouldHaveGameStarted();

        HomePage home = game.abortGame();
        assertTrue(home.isLoaded(), "Depois de sair do jogo deveria voltar à página principal");
    }
}
