package suite129793.pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object da US11 - Loja da plataforma.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory11Page {

    /**
     * Acede à loja da plataforma.
     */
    public void openShop() {
        open("https://papergames.io/pt-br/shop");
    }

    /**
     * Acede à categoria de moedas virtuais.
     */
    public void openCoins() {
        $(By.linkText("Moedas")).click();
    }

    /**
     * Acede à categoria de emojis.
     */
    public void openEmojis() {
        open("https://papergames.io/pt-br/shop/emojis");
    }

    /**
     * Acede à categoria de avatares.
     */
    public void openAvatars() {
        open("https://papergames.io/pt-br/shop/avatars");
    }

    /**
     * Verifica o título da categoria apresentada.
     *
     * @param expectedTitle título esperado
     */
    public void verifyCategory(String expectedTitle) {
        $(".xng-breadcrumb-trail")
                .shouldHave(exactText(expectedTitle));
    }
}