package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object da US12 - Navegação entre jogos.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory12 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa o WebDriver.
     *
     * @param driver navegador utilizado
     */
    public UserStory12(WebDriver driver) {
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
        driver.manage().window().maximize();
    }

    /**
     * Abre o menu lateral da plataforma.
     */
    public void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space(.)='menu']")))
                .click();
    }

    /**
     * Seleciona um jogo através do respetivo link.
     *
     * @param game endereço relativo do jogo
     */
    public void selectGame(String game) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[href='/en/" + game + "']")
        )).click();
    }

    /**
     * Obtém o endereço da página do jogo.
     *
     * @param game jogo esperado
     * @return endereço atual
     */
    public String getGameUrl(String game) {
        wait.until(ExpectedConditions.urlContains("/en/" + game));
        return driver.getCurrentUrl();
    }
}