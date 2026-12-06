package suite129793.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import com.codeborne.selenide.WebDriverConditions;

/**
 * Page Object da US10 - Lista de amigos e chat.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory10Page {

    /**
     * Acede à lista de amigos.
     */
    public void openFriends() {
        open("https://papergames.io/en/friends");
    }

    /**
     * Verifica a página de amigos.
     */
    public void verifyFriends() {
        webdriver().shouldHave(WebDriverConditions.title("Friends"));
        webdriver().shouldHave(
                WebDriverConditions.urlContaining("/en/friends"));
    }

    /**
     * Acede à página de chat.
     */
    public void openChat() {
        open("https://papergames.io/en/chat");
    }

    /**
     * Verifica a página de chat.
     */
    public void verifyChat() {
        webdriver().shouldHave(WebDriverConditions.title("Messaging"));
        webdriver().shouldHave(
                WebDriverConditions.urlContaining("/en/chat"));
    }

    /**
     * Verifica a mensagem para adicionar amigos.
     */
    public void verifyChatMessage() {
        $x("//*[contains(text(), 'Add friends to start chatting!')]")
                .shouldBe(visible);
    }
}