package suite129785.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import java.util.logging.Level;
import java.util.logging.Logger;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Configuração comum a todos os testes da test suite 129785 (Selenide +
 * Allure Report).
 *
 * <ul>
 *     <li>Browser Chrome, com o tamanho de janela usado nas gravações do
 *         Selenium IDE (1468x762);</li>
 *     <li>Integração com o Allure: os passos {@code @Step} das páginas-objeto
 *         aparecem no relatório e, quando um teste falha, é anexado um
 *         screenshot e o HTML da página;</li>
 *     <li>Um browser novo para cada teste, fechado no fim.</li>
 * </ul>
 */
public abstract class BaseTest {

    /** Nickname usado caso o site peça a identificação do jogador. */
    protected static final String NICKNAME = "Tester129785";

    /**
     * Logger do Selenium, mantido numa referência estática para que o nível
     * definido não se perca (o {@code java.util.logging} só guarda referências
     * fracas aos loggers).
     */
    private static final Logger SELENIUM_LOGGER = Logger.getLogger("org.openqa.selenium");

    /**
     * Configura o Selenide e o Allure antes dos testes.
     *
     * <p>Os avisos do Selenium sobre a versão do CDP (Chrome DevTools Protocol)
     * são silenciados: surgem quando o Chrome é mais recente do que o Selenium,
     * mas não afetam estes testes.</p>
     */
    @BeforeAll
    static void setUpSuite() {
        SELENIUM_LOGGER.setLevel(Level.SEVERE);

        Configuration.browser = "chrome";
        Configuration.browserSize = "1468x762";
        Configuration.timeout = 15_000;
        Configuration.reportsFolder = "target/selenide-reports";

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
                // Só os passos @Step das páginas-objeto: o relatório fica legível
                // e os valores escritos (ex.: password) não são registados.
                .includeSelenideSteps(false));
    }

    /**
     * Fecha o browser no fim de cada teste.
     */
    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
