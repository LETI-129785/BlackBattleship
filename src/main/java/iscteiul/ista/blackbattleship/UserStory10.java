package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object da US10 - Lista de amigos e chat.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory10 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa o WebDriver.
     *
     * @param driver navegador utilizado
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Acede à página da lista de amigos.
     */
    public void openFriends() {
        driver.get("https://papergames.io/en/friends");
    }

    /**
     * Define as dimensões da janela do navegador.
     */
    public void setWindowSize() {
        driver.manage().window().setSize(new Dimension(763, 500));
    }

    /**
     * Obtém o título da página de amigos.
     *
     * @return título da página
     */
    public String getFriendsTitle() {
        wait.until(ExpectedConditions.titleIs("Friends"));
        return driver.getTitle();
    }

    /**
     * Acede à página de chat da plataforma.
     */
    public void openChat() {
        driver.get("https://papergames.io/en/chat");
    }

    /**
     * Obtém o título da página de chat.
     *
     * @return título da página
     */
    public String getChatTitle() {
        wait.until(ExpectedConditions.titleIs("Messaging"));
        return driver.getTitle();
    }

    /**
     * Verifica se é apresentada a mensagem para adicionar amigos.
     *
     * @return verdadeiro se a mensagem estiver visível
     */
    public boolean isChatMessageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(), 'Add friends to start chatting!')]")
                )
        ).isDisplayed();
    }
}