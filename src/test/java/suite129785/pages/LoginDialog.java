package suite129785.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;
import suite129785.model.TestAccount;

import static com.codeborne.selenide.Condition.disappear;

/**
 * Página-objeto do diálogo de login ("Welcome back!") do papergames.io, que
 * aparece quando uma ação exige sessão iniciada (ex.: criar um torneio).
 */
public class LoginDialog extends BasePage {

    /** O diálogo aberto (Angular Material). */
    @FindBy(css = "mat-dialog-container")
    private SelenideElement dialog;

    /** Botão "Continue with email". */
    @FindBy(xpath = "//mat-dialog-container//button[normalize-space()='Continue with email']")
    private SelenideElement continueWithEmailButton;

    /** Link "Already have an account?" que passa do registo para o login. */
    @FindBy(xpath = "//mat-dialog-container//a[normalize-space()='Already have an account?']")
    private SelenideElement alreadyHaveAccountLink;

    /** Campo de email do formulário de login. */
    @FindBy(css = "mat-dialog-container input[type='email']")
    private SelenideElement emailInput;

    /** Campo de password do formulário de login. */
    @FindBy(css = "mat-dialog-container input[type='password']")
    private SelenideElement passwordInput;

    /** Botão "Login" do formulário de login. */
    @FindBy(xpath = "//mat-dialog-container//button[@type='submit' and normalize-space()='Login']")
    private SelenideElement loginButton;

    /**
     * Faz login com email e password, se o diálogo de login aparecer.
     *
     * @param account conta com que se faz login
     * @return {@code true} se foi feito login; {@code false} se o diálogo não apareceu
     */
    @Step("Fazer login com a {account} (se for pedido)")
    public boolean loginIfAsked(TestAccount account) {
        if (!appears(continueWithEmailButton, OPTIONAL_TIMEOUT)) {
            return false;
        }
        continueWithEmailButton.click();
        humanPause();
        alreadyHaveAccountLink.click();
        humanPause();
        emailInput.setValue(account.email());
        passwordInput.setValue(account.password());
        humanPause();
        loginButton.click();
        dialog.should(disappear);
        humanPause();
        return true;
    }
}
