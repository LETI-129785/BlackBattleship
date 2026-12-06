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
import suite129785.model.TestAccount;
import suite129785.pages.CreateTournamentPage;
import suite129785.pages.HomePage;
import suite129785.pages.MyTournamentsPage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Teste de aceitação da <b>US08</b>: como jogador, quero criar um torneio de
 * Battleship com um nome à minha escolha e encontrá-lo depois em
 * "My tournaments".
 *
 * <p>Criar torneios exige sessão iniciada: as credenciais são lidas das
 * variáveis de ambiente {@code PAPERGAMES_EMAIL} e {@code PAPERGAMES_PASSWORD}.
 * Se não estiverem definidas, o teste é ignorado (<i>skipped</i>).</p>
 */
@Epic("Battleship Online")
@Feature("Torneios")
@Owner("129785")
class US08TournamentTest extends BaseTest {

    /**
     * Cria um torneio com um nome único e verifica que aparece em
     * "My tournaments".
     */
    @Test
    @Story("US08 - Criar um torneio")
    @DisplayName("US08 - Criar um torneio e vê-lo em My tournaments")
    @Description("Abre \"Create tournament\", dá um nome ao torneio, cria-o (com login, se for pedido), "
            + "abre-o com \"Go to tournament\" e verifica que aparece em \"My tournaments\".")
    @Severity(SeverityLevel.NORMAL)
    void createTournamentAndFindItInMyTournaments() {
        TestAccount account = TestAccount.fromEnvironment();
        assumeTrue(account != null, "Defina as variáveis de ambiente "
                + TestAccount.EMAIL_ENV + " e " + TestAccount.PASSWORD_ENV);

        String tournamentName = "Torneio US08 "
                + LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMM-HHmmss"));

        CreateTournamentPage creation = HomePage.openPage().openCreateTournament();
        creation.enterTournamentName(tournamentName);
        creation.createAndShare(account);

        MyTournamentsPage myTournaments = creation.goToTournament().openMyTournaments();
        myTournaments.shouldListTournament(tournamentName);
    }
}
