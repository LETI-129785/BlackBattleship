package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Testes automatizados para a User Story US01 (definicao de nickname no Battleship).
 */
class US01Test {

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1212x691";
        Configuration.timeout = 8000;
    }

    /**
     * Verifica que e possivel introduzir e confirmar um nickname valido antes de iniciar partida.
     */
    @Test
    @DisplayName("US01 - Definir e confirmar nickname valido")
    void shouldDefineValidNickname() {
        US01Page us01Page = new US01Page().openPage();
        sleep(1000);

        us01Page.defineNickname("santi");
        sleep(1500);

        $(".input-xl").shouldBe(disappear);
        $("body").shouldBe(visible);
    }
}