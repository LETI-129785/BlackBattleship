package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Testes automatizados para a User Story US06 (disparar sobre a grelha do adversario).
 */
class US06Test {

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1802x1032";
        Configuration.timeout = 8000;
    }

    /**
     * Verifica que durante uma partida contra o robot e possivel efetuar um disparo
     * numa celula da grelha do adversario.
     */
    @Test
    @DisplayName("US06 - Disparar na grelha do adversario")
    void shouldFireOnOpponentGrid() {
        US06Page us06Page = new US06Page().openPage();
        sleep(1000);

        us06Page.startMatchAgainstRobot("santi");
        sleep(1500);

        us06Page.fireAtOpponentGrid();
        sleep(1500);

        $("body").shouldBe(visible);
    }

    @AfterEach
    void tearDown() {
        new US06Page().closeBrowser();
    }
}