package suite129793.pages;

import com.codeborne.selenide.Selenide;

import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object da US09 - Histórico de partidas.
 *
 * @author Santiago Santos - 129793
 */
public class UserStory9Page {

    /**
     * Acede à página do Battleship.
     */
    public void openBattleship() {
        open("https://papergames.io/en/battleship");
    }

    /**
     * Acede ao histórico de partidas.
     */
    public void openHistory() {
        open("https://papergames.io/en/match-history?gameType=Battleships");
    }

    /**
     * Obtém o título da página.
     *
     * @return título apresentado
     */
    public String getHistoryTitle() {
        return Selenide.title();
    }
}