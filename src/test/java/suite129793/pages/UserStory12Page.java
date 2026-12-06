package suite129793.pages;

import com.codeborne.selenide.WebDriverConditions;

import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object da US12 - Navegação entre jogos.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory12Page {

    /**
     * Acede à página principal do Battleship.
     */
    public void openBattleship() {
        open("https://papergames.io/en/battleship");
    }

    /**
     * Maximiza a janela do navegador.
     */
    public void maximizeWindow() {
        webdriver().driver().getWebDriver()
                .manage().window().maximize();
    }

    /**
     * Seleciona um jogo através do respetivo link.
     *
     * @param game endereço relativo do jogo
     */
    public void selectGame(String game) {
        $("a[href='/en/" + game + "']").click();
    }

    /**
     * Verifica se o jogo selecionado foi aberto.
     *
     * @param game jogo esperado
     */
    public void verifyGame(String game) {
        webdriver().shouldHave(
                WebDriverConditions.urlContaining("/en/" + game));
    }
}