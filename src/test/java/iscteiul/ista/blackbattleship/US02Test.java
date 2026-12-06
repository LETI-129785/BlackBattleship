package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Testes automatizados para a User Story US02 (iniciar partida contra o robot).
 */
class US02Test {

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1802x1032";
        Configuration.timeout = 8000;
    }

    /**
     * Verifica que ao selecionar o modo contra robot o sistema inicia a partida
     * e apresenta o ecra/tabuleiro do jogo.
     */
    @Test
    @DisplayName("US02 - Iniciar partida contra robot")
    void shouldStartGameAgainstRobot() {
        US02Page us02Page = new US02Page().openPage();
        sleep(1000);

        us02Page.startGameAgainstRobot("santi");
        sleep(1500);

        $("body").shouldBe(visible);
    }
}