package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object para a User Story US02 (iniciar partida contra robot no Battleship)
 * na aplicacao Paper Games.
 */
public class US02Page {

    /** URL base da pagina do jogo Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");

    /**
     * Abre a pagina inicial do Battleship.
     *
     * @return instancia atual de {@link US02Page}
     */
    public US02Page openPage() {
        open(URL);
        return this;
    }

    /**
     * Clica na opcao para iniciar partida contra o robot.
     *
     * @return instancia atual de {@link US02Page}
     */
    public US02Page clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
        return this;
    }

    /**
     * Preenche o nickname caso o modal de utilizador apareca numa sessao limpa.
     *
     * @param nickname nome de utilizador a introduzir
     * @return instancia atual de {@link US02Page}
     */
    public US02Page enterNicknameIfPresent(String nickname) {
        if (nicknameInput.is(visible)) {
            nicknameInput.setValue(nickname);
            if (confirmNicknameButton.is(visible)) {
                confirmNicknameButton.click();
            }
        }
        return this;
    }

    /**
     * Inicia uma partida contra o robot, tratando o pedido de nickname se existir.
     *
     * @param nickname nome de utilizador caso seja solicitado
     */
    public void startGameAgainstRobot(String nickname) {
        clickPlayVsRobot();
        enterNicknameIfPresent(nickname);
    }
}