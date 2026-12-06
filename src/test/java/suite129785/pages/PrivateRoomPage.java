package suite129785.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.actions;

/**
 * Página-objeto de uma sala privada ("Play with a friend"), onde é
 * apresentado o link de convite para partilhar com um amigo (US03).
 */
public class PrivateRoomPage extends BasePage {

    /** Parte do URL comum a todas as salas de jogo. */
    public static final String URL_PART = "/en/r/";

    /** Prefixo esperado para os links de convite. */
    public static final String INVITE_LINK_PREFIX = "https://papergames.io/en/r/";

    /** Texto do link de convite gerado (localizador gravado no Selenium IDE). */
    @FindBy(css = ".copy-text > span")
    private SelenideElement inviteLinkText;

    /**
     * Ícone de copiar o link de convite. Foi gravado como {@code .fa-copy > path};
     * usa-se o elemento {@code fa-icon} que contém o SVG, por ser mais estável.
     */
    @FindBy(css = ".copy-text fa-icon")
    private SelenideElement copyIcon;

    /**
     * Espera que o link de convite seja apresentado.
     *
     * @return esta página
     */
    PrivateRoomPage waitUntilLoaded() {
        inviteLinkText.shouldBe(visible);
        humanPause();
        return this;
    }

    /**
     * Passa o cursor sobre o ícone de copiar o link de convite e clica nele.
     *
     * <p>O WebDriver considera o ícone SVG "não visível", embora esteja no
     * ecrã; por isso espera-se apenas que exista e o clique é feito com o rato
     * ({@code actions()}), tal como faria um utilizador.</p>
     */
    @Step("Clicar no ícone de copiar o link de convite")
    public void clickCopyIcon() {
        actions()
                .moveToElement(copyIcon.should(exist).toWebElement())
                .pause(Duration.ofMillis(500))
                .click()
                .perform();
        humanPause();
    }

    /**
     * Clica no texto do link de convite (que também copia o link).
     */
    @Step("Clicar no texto do link de convite")
    public void clickInviteLink() {
        inviteLinkText.click();
        humanPause();
    }

    /**
     * Devolve o link de convite apresentado na sala.
     *
     * @return o link de convite (ex.: {@code https://papergames.io/en/r/abc123/214})
     */
    public String getInviteLink() {
        return inviteLinkText.shouldBe(visible).getText().trim();
    }

    /**
     * Verifica que o site deu feedback visual de que o link foi copiado
     * (o texto do link recebe a animação {@code bounceIn}).
     */
    @Step("Verificar o feedback de link copiado")
    public void shouldShowCopyFeedback() {
        inviteLinkText.shouldHave(cssClass("bounceIn"));
    }
}
