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
import suite129785.pages.HomePage;
import suite129785.pages.PrivateRoomPage;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlStartingWith;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da <b>US03</b>: como jogador, quero criar uma sala privada
 * e obter um link de convite para poder jogar com um amigo.
 */
@Epic("Battleship Online")
@Feature("Jogar com um amigo")
@Owner("129785")
class US03PrivateRoomTest extends BaseTest {

    /**
     * Cria uma sala privada, copia o link de convite (pelo ícone e pelo texto)
     * e verifica que o link aponta para a sala criada.
     */
    @Test
    @Story("US03 - Criar sala privada e copiar o link de convite")
    @DisplayName("US03 - Criar sala privada e copiar o link de convite")
    @Description("Seleciona \"Play with a friend\", clica no ícone de copiar e no link de convite; "
            + "o link tem de apontar para a sala privada aberta.")
    @Severity(SeverityLevel.CRITICAL)
    void createPrivateRoomAndCopyInviteLink() {
        PrivateRoomPage room = HomePage.openPage().playWithFriend(NICKNAME);

        room.clickCopyIcon();
        room.clickInviteLink();

        String inviteLink = room.getInviteLink();
        assertTrue(inviteLink.startsWith(PrivateRoomPage.INVITE_LINK_PREFIX),
                "Link de convite inesperado: " + inviteLink);
        webdriver().shouldHave(urlStartingWith(PrivateRoomPage.INVITE_LINK_PREFIX));
        assertTrue(inviteLink.startsWith(webdriver().driver().url()),
                "O link de convite deveria apontar para a sala atual");
        room.shouldShowCopyFeedback();
    }
}
