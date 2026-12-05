package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Page Test Class do cenário <b>UserStoryTest8</b> (TestSuite_129785.side).
 *
 * <p>Valida que um jogador consegue criar um torneio de Battleship com um nome
 * à sua escolha e que esse torneio aparece depois em "My tournaments".</p>
 *
 * <p>Criar torneios exige sessão iniciada. As credenciais da conta
 * papergames.io são lidas das variáveis de ambiente {@code PAPERGAMES_EMAIL}
 * e {@code PAPERGAMES_PASSWORD} (configuráveis na <i>Run Configuration</i> do
 * IntelliJ), para não ficarem no código nem no repositório. Se não estiverem
 * definidas, o teste é ignorado (<i>skipped</i>).</p>
 *
 * <p>Esta classe contém apenas código JUnit; todas as interações com as páginas
 * (localizadores CSS/XPath) estão na Page Object Class {@link UserStory8}.</p>
 */
public class UserStory8Test {

    /**
     * Logger do Selenium, mantido numa referência estática para que o nível
     * definido não se perca (o {@code java.util.logging} só guarda referências
     * fracas aos loggers).
     */
    private static final Logger SELENIUM_LOGGER = Logger.getLogger("org.openqa.selenium");

    private static final String EMAIL = System.getenv("PAPERGAMES_EMAIL");
    private static final String PASSWORD = System.getenv("PAPERGAMES_PASSWORD");

    private WebDriver driver;
    private UserStory8 page;

    /**
     * Verifica se há credenciais, inicia o Chrome, define o tamanho da janela
     * (como na gravação) e abre a página do jogo Battleship Online.
     *
     * <p>Os avisos do Selenium sobre a versão do CDP (Chrome DevTools Protocol)
     * são silenciados: surgem quando o Chrome é mais recente do que o Selenium,
     * mas não afetam estes testes, que não usam o DevTools.</p>
     */
    @BeforeEach
    public void setUp() {
        assumeTrue(EMAIL != null && !EMAIL.isBlank() && PASSWORD != null && !PASSWORD.isBlank(),
                "Defina as variáveis de ambiente PAPERGAMES_EMAIL e PAPERGAMES_PASSWORD");

        SELENIUM_LOGGER.setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        // Definir a resolução da janela do navegador
        driver.manage().window().setSize(new Dimension(1468, 762));
        page = new UserStory8(driver);
        // Abrir a página inicial do jogo Battleship na plataforma Paper Games
        page.open();
    }

    /**
     * Fecha o browser no fim de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário gravado no Selenium IDE: criar um torneio com nome e confirmar
     * que aparece em "My tournaments".
     *
     * <p>O nome inclui a data e hora da execução, para ser único e permitir
     * identificar o torneio criado por esta execução.</p>
     *
     * <p>Resultado esperado: o torneio é criado e está listado em
     * "My tournaments".</p>
     */
    @Test
    @DisplayName("US08 - Criar um torneio e vê-lo em My tournaments")
    public void userStoryTest8() {
        String tournamentName = "Torneio US08 "
                + LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMM-HHmmss"));

        // Abrir o menu ou secção de torneios
        page.openCreateTournament();
        // Selecionar o campo do nome do torneio e dar um nome ao torneio
        page.enterTournamentName(tournamentName);
        // Confirmar e avançar na criação do torneio ("Create and share")
        page.createTournament(EMAIL, PASSWORD);
        // Concluir a criação / abrir a página do torneio criado ("Go to tournament")
        page.goToTournament();
        // Abrir o menu de torneios através do ícone de troféu ("My tournaments")
        page.openMyTournaments();

        assertTrue(page.isTournamentListed(tournamentName),
                "O torneio \"" + tournamentName + "\" não aparece em My tournaments");
    }
}
