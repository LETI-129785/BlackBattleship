package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object para a User Story US06 (disparar sobre coordenadas da grelha do adversario)
 * na aplicacao Battleship do Paper Games.
 */
public class US06Page {

    /** URL base da pagina do jogo Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final SelenideElement playVsRobotButton = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");
    private final SelenideElement hoveredOrTargetCell = $(".hover");

    /**
     * Abre a pagina inicial do Battleship.
     *
     * @return instancia atual de {@link US06Page}
     */
    public US06Page openPage() {
        open(URL);
        return this;
    }

    /**
     * Inicia a partida contra o robot, tratando o pedido de nickname se existir.
     *
     * @param nickname nome de utilizador caso seja solicitado
     * @return instancia atual de {@link US06Page}
     */
    public US06Page startMatchAgainstRobot(String nickname) {
        playVsRobotButton.shouldBe(visible).click();
        if (nicknameInput.is(visible)) {
            nicknameInput.setValue(nickname);
            if (confirmNicknameButton.is(visible)) {
                confirmNicknameButton.click();
            }
        }
        return this;
    }

    /**
     * Clica numa celula da grelha do adversario para efetuar um disparo.
     *
     * @return instancia atual de {@link US06Page}
     */
    public US06Page fireAtOpponentGrid() {
        if (hoveredOrTargetCell.is(visible)) {
            hoveredOrTargetCell.click();
        }
        return this;
    }

    /**
     * Fecha o navegador apos a realizacao do disparo.
     */
    public void closeBrowser() {
        closeWebDriver();
    }
}