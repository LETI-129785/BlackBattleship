package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object para a User Story US05 (preparacao/distribuicao da frota e inicio da partida)
 * na aplicacao Battleship do Paper Games.
 */
public class US05Page {

    /** URL base da pagina do jogo Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final SelenideElement mainBoardPanel = $(".position-relative > .front");
    private final SelenideElement startMatchButton = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");

    /**
     * Abre a pagina inicial do Battleship.
     *
     * @return instancia atual de {@link US05Page}
     */
    public US05Page openPage() {
        open(URL);
        return this;
    }

    /**
     * Passa o cursor sobre o painel principal do jogo para verificar interatividade.
     *
     * @return instancia atual de {@link US05Page}
     */
    public US05Page hoverMainPanel() {
        if (mainBoardPanel.is(visible)) {
            mainBoardPanel.hover();
        }
        return this;
    }

    /**
     * Inicia a partida e confirma a frota posicionada na grelha.
     *
     * @return instancia atual de {@link US05Page}
     */
    public US05Page startAndConfirmFleet() {
        startMatchButton.shouldBe(visible).click();
        return this;
    }

    /**
     * Preenche o nickname caso o modal de utilizador apareca numa sessao limpa.
     *
     * @param nickname nome de utilizador a introduzir
     * @return instancia atual de {@link US05Page}
     */
    public US05Page enterNicknameIfPresent(String nickname) {
        if (nicknameInput.is(visible)) {
            nicknameInput.setValue(nickname);
            if (confirmNicknameButton.is(visible)) {
                confirmNicknameButton.click();
            }
        }
        return this;
    }

    /**
     * Executa o fluxo da US05: abre a pagina, trata o nickname se necessario
     * e confirma/inicia a partida com a frota na grelha.
     *
     * @param nickname nome de utilizador caso seja solicitado
     */
    public void prepareAndStartMatch(String nickname) {
        hoverMainPanel();
        startAndConfirmFleet();
        enterNicknameIfPresent(nickname);
    }
}