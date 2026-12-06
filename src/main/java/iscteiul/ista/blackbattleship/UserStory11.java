package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object da US11 - Loja da plataforma.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory11 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By categoryTitle =
            By.cssSelector(".xng-breadcrumb-trail");

    /**
     * Inicializa o WebDriver.
     *
     * @param driver navegador utilizado
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Acede à loja da plataforma.
     */
    public void openShop() {
        driver.get("https://papergames.io/pt-br/shop");
    }

    /**
     * Define as dimensões da janela do navegador.
     */
    public void setWindowSize() {
        driver.manage().window().setSize(new Dimension(763, 500));
    }

    /**
     * Acede à categoria de moedas virtuais.
     */
    public void openCoins() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("Moedas"))).click();
    }

    /**
     * Acede à categoria de emojis.
     */
    public void openEmojis() {
        driver.get("https://papergames.io/pt-br/shop/emojis");
    }

    /**
     * Acede à categoria de avatares.
     */
    public void openAvatars() {
        driver.get("https://papergames.io/pt-br/shop/avatars");
    }

    /**
     * Obtém o título da categoria apresentada.
     *
     * @param expectedTitle título esperado
     * @return título da categoria
     */
    public String getCategoryTitle(String expectedTitle) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                categoryTitle, expectedTitle));

        return driver.findElement(categoryTitle).getText();
    }
}