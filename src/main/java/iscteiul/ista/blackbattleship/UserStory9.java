package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object da US09 - Histórico de partidas.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory9 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa a página com o WebDriver.
     *
     * @param driver navegador utilizado
     */
    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Acede à página principal do Battleship.
     */
    public void openBattleship() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Define as dimensões da janela do navegador.
     */
    public void setWindowSize() {
        driver.manage().window().setSize(new Dimension(550, 692));
    }

    /**
     * Recusa os cookies caso a janela de consentimento apareça.
     */
    public void rejectCookies() {
        try {
            WebDriverWait cookieWait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            cookieWait.until(ExpectedConditions.elementToBeClickable(
                            By.cssSelector(".fc-cta-do-not-consent")))
                    .click();

        } catch (TimeoutException e) {
            System.out.println("Janela de cookies não encontrada.");
        }
    }

    /**
     * Acede ao histórico de partidas de Battleship.
     */
    public void openHistory() {
        driver.get("https://papergames.io/en/match-history?gameType=Battleships");
    }

    /**
     * Obtém o título da página do histórico.
     *
     * @return título da página
     */
    public String getHistoryTitle() {
        wait.until(ExpectedConditions.titleIs("History"));
        return driver.getTitle();
    }
}