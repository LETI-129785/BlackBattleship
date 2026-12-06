package suite129785.pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;

/**
 * Página-objeto da secção "My tournaments", com os torneios do jogador (US08).
 */
public class MyTournamentsPage extends BasePage {

    /** Parte do URL da página "My tournaments". */
    public static final String URL_PART = "/t/my-tournaments";

    /**
     * Verifica que um torneio com o nome indicado aparece na lista.
     *
     * <p>O localizador depende do nome do torneio, por isso é construído aqui
     * e não declarado com {@code @FindBy}.</p>
     *
     * @param name nome do torneio
     */
    @Step("Verificar que o torneio \"{name}\" aparece em My tournaments")
    public void shouldListTournament(String name) {
        $$x("//*[contains(normalize-space(text()), '" + name + "')]")
                .findBy(visible)
                .shouldBe(visible);
    }
}
