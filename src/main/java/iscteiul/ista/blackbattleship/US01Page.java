package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object para a User Story US01 (definir e confirmar nickname antes de iniciar partida)
 * na aplicacao Battleship do Paper Games.
 */
public class US01Page {

    /** URL base da pagina do jogo Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    private final SelenideElement playOptionButton = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement nicknameInput = $(".input-xl");
    private final SelenideElement confirmNicknameButton = $(".p-3 > .btn");

    /**
     * Abre a pagina inicial do Battleship.
     *
     * @return instancia atual de {@link US01Page}
     */
    public US01Page openPage() {
        open(URL);
        return this;
    }

    /**
     * Clica na opcao de jogo para abrir o ecra de inicio ou o modal de nickname.
     *
     * @return instancia atual de {@link US01Page}
     */
    public US01Page clickPlayOption() {
        playOptionButton.shouldBe(visible).click();
        return this;
    }

    /**
     * Preenche o campo de nickname com o valor indicado.
     *
     * @param nickname nome de utilizador a introduzir
     * @return instancia atual de {@link US01Page}
     */
    public US01Page enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        return this;
    }

    /**
     * Clica no botao para confirmar o nickname e avancar.
     *
     * @return instancia atual de {@link US01Page}
     */
    public US01Page confirmNickname() {
        confirmNicknameButton.shouldBe(visible).click();
        return this;
    }

    /**
     * Executa o fluxo completo de definicao e confirmacao de nickname.
     *
     * @param nickname nome de utilizador a definir
     */
    public void defineNickname(String nickname) {
        clickPlayOption();
        enterNickname(nickname);
        confirmNickname();
    }
}