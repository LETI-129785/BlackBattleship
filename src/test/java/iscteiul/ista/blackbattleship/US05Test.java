package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Testes automatizados para a User Story US05 (frota na grelha e inicio da batalha).
 */
class US05Test {

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1802x1032";
        Configuration.timeout = 8000;
    }

    /**
     * Verifica que a frota aparece distribuida na grelha e e possivel avancar para a partida.
     */
    @Test
    @DisplayName("US05 - Frota na grelha e inicio da partida")
    void shouldPrepareFleetAndStartBattle() {
        US05Page us05Page = new US05Page().openPage();
        sleep(1000);

        us05Page.prepareAndStartMatch("santi");
        sleep(1500);

        $("body").shouldBe(visible);
    }
}