package suite129785.model;

/**
 * Conta papergames.io usada nos testes que exigem sessão iniciada (US08).
 *
 * <p>As credenciais são lidas das variáveis de ambiente {@code PAPERGAMES_EMAIL}
 * e {@code PAPERGAMES_PASSWORD}, para não ficarem no código nem no repositório.</p>
 *
 * <p>O método {@link #toString()} não mostra o email nem a password: o Allure
 * regista os parâmetros dos métodos {@code @Step} no relatório, que é publicado
 * no GitHub, e assim as credenciais nunca lá aparecem.</p>
 *
 * @param email    email da conta
 * @param password password da conta
 */
public record TestAccount(String email, String password) {

    /** Nome da variável de ambiente com o email da conta de teste. */
    public static final String EMAIL_ENV = "PAPERGAMES_EMAIL";

    /** Nome da variável de ambiente com a password da conta de teste. */
    public static final String PASSWORD_ENV = "PAPERGAMES_PASSWORD";

    /**
     * Cria a conta a partir das variáveis de ambiente.
     *
     * @return a conta de teste, ou {@code null} se alguma variável não estiver definida
     */
    public static TestAccount fromEnvironment() {
        String email = System.getenv(EMAIL_ENV);
        String password = System.getenv(PASSWORD_ENV);
        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            return null;
        }
        return new TestAccount(email, password);
    }

    /**
     * Representação sem dados sensíveis.
     *
     * @return texto fixo que identifica a conta de teste
     */
    @Override
    public String toString() {
        return "conta de teste (credenciais ocultas)";
    }
}
