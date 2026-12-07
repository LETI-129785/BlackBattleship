## Informações do Curso
* **Curso:** LETI
* **Grupo:** TP01_LETI-10

| Número | Nome dos alunos |
| :--- | :--- |
| 129780 | Santiago Silva |
| 129785 | Guilherme Lopes |
| 129793 | Santiago Santos |

# Link do video de demonstração dos testes
https://www.youtube.com/watch?v=ngzNCzQTQXw&feature=youtu.be

Ao fazer todos os testes maven aparece Skipped: 2 no final, isto acontece porque ao fazer os testes pelo mvn não dá para configurar o login em cada teste do US08 (ver Notas sobre a User stories: que se encontra mais abaixo neste readme).


## Product Backlog — Battleship (Paper Games)

Product Backlog construído com base na análise funcional da aplicação web [Paper Games - Battleship](https://papergames.io/en/battleship) e das páginas associadas.

| ID | User Story | Critérios de Aceitação |
| :--- | :--- | :--- |
| **US01** | **Como** jogador visitante, **quero** definir um *nickname* antes de iniciar uma partida, **para** ser identificado durante o jogo. | O sistema permite introduzir e confirmar um nome de utilizador válido na página do Battleship antes de entrar numa sala ou partida. |
| **US02** | **Como** jogador, **quero** iniciar uma partida de Battleship contra um *robot* (computador), **para** poder jogar individualmente e treinar. | Ao selecionar o modo contra *robot* em `/en/battleship`, o sistema cria uma partida e apresenta o tabuleiro de posicionamento da frota. |
| **US03** | **Como** jogador, **quero** criar uma sala privada e obter um link de convite para jogar contra um amigo, **para** disputar uma partida com alguém específico. | Ao escolher jogar com um amigo, é gerado um link partilhável que permite ao segundo jogador entrar na mesma partida. |
| **US04** | **Como** jogador, **quero** iniciar uma partida online contra um adversário aleatório, **para** competir em tempo real com outros utilizadores. | Ao selecionar o modo multijogador online, o sistema procura um oponente e inicia o jogo assim que ambos os jogadores estiverem prontos. |
| **US05** | **Como** jogador na fase de preparação, **quero** posicionar, rodar ou distribuir aleatoriamente os meus navios na grelha e confirmar a frota, **para** iniciar a fase de ataque. | É possível colocar todos os navios da frota dentro dos limites da grelha sem sobreposição e confirmar o início da batalha. |
| **US06** | **Como** jogador em partida ativa, **quero** disparar sobre coordenadas da grelha do adversário no meu turno, **para** atingir e afundar a frota inimiga. | Ao clicar numa célula ainda não atacada do tabuleiro adversário, o sistema assinala tiro na água, acerto ou navio afundado e alterna o turno conforme as regras. |
| **US07** | **Como** jogador, **quero** consultar as regras e o guia do jogo Battleship, **para** compreender as mecânicas e condições de vitória antes ou durante o jogo. | A partir da página do jogo ou de `/en/docs/game-guides/`, o utilizador acede às instruções e regras específicas do Battleship. |
| **US08** | **Como** jogador, **quero** criar e gerir torneios de Battleship, **para** organizar competições entre vários participantes. | Através de `/en/t/create-tournament?game=Battleships` e `/en/t/my-tournaments`, o utilizador consegue configurar um torneio de Battleship e consultar os seus torneios. |
| **US09** | **Como** jogador, **quero** consultar o histórico de partidas de Battleship, **para** rever os resultados dos jogos realizados. | Ao aceder a `/en/match-history?gameType=Battleships`, são listadas as partidas anteriores filtradas pelo jogo Battleship. |
| **US10** | **Como** utilizador da plataforma, **quero** gerir a minha lista de amigos e trocar mensagens no chat, **para** comunicar e convidar outros jogadores. | O utilizador consegue aceder às secções `/en/friends` e `/en/chat` para visualizar contactos e enviar mensagens. |
| **US11** | **Como** utilizador da plataforma, **quero** explorar a loja para adquirir avatares, emojis ou moedas virtuais, **para** personalizar o meu perfil durante as partidas. | A partir de `/en/shop` (e respetivas subsecções `/avatars`, `/emojis`, `/virtual-coins`), o utilizador visualiza os itens disponíveis para personalização. |
| **US12** | **Como** jogador, **quero** alternar entre o Battleship e outros jogos disponíveis na plataforma, **para** experimentar diferentes modos de jogo sem sair do site. | A navegação da plataforma permite aceder diretamente a outros jogos (ex.: `/en/tic-tac-toe`, `/en/connect4`, `/en/chess`) a partir do menu/lista de jogos. |

Santiago Silva (Nº129780) Implementou as user stories - US01, US02, US05 e US06
Guilherme Lopes (Nº129785) Implementou as user stories - US03, US04, US07 e US08
Santiago Santos (Nº129793) Implementou as user stories - US09, US10, US11 e US12

## Notas sobre a User stories:
 -Na US08, para criar um torneio é preciso fazer o login em cada teste. Pelo que foi criado um email teste BattleshipLETI129785.Teste@outlook.pt com password Battleship#teste129785
Para usar estes termos corretamente em cada run do teste, foi preciso ir a Run Configurations e em Environment variables e colocar o email e a password lá.

## Comparação Selenium WebDriver vs Selenide — test suite 129785

Comparação entre as duas versões da mesma bateria de testes (US03, US04, US07 e US08),
pedida na Parte 2, passo 2, da ficha 5.

| | Selenium WebDriver (Parte 1) | Selenide (Parte 2) |
|---|---|---|
| Localização | `src/main/java/.../UserStoryN.java` + `src/test/java/.../UserStoryNTest.java` | pacote `src/test/java/suite129785` (`pages`, `tests`, `model`) |
| Organização | Uma Page Object por **user story** | Uma página-objeto por **página do site** (`HomePage`, `PrivateRoomPage`, `GamePage`, …), reutilizadas entre testes |
| Localizadores | Constantes `By` | Campos `@FindBy` inicializados com `page(Classe.class)` (*Page Factory*) |
| Linhas de código* | 586 | 508 (−13%) |
| Esperas | 66 usos de `WebDriverWait` / `ExpectedConditions` | 0: o Selenide espera automaticamente em `click()`, `shouldBe()`, `shouldHave()` |
| Código repetido | Cookies, nickname e pausas copiados nas 4 Page Objects (8 métodos repetidos) | Escritos uma vez em `BasePage` |
| Gestão do browser | `new ChromeDriver()` / `driver.quit()` em cada classe de teste | `Configuration` + `closeWebDriver()` uma vez em `BaseTest` |
| Verificações | `assertTrue` / `assertEquals` do JUnit | `shouldBe(visible)`, `shouldHave(text(...))`: esperam e falham com mensagem clara |
| Relatórios | Só o resultado do JUnit | Allure: 22 passos `@Step` com nomes em português, e screenshot + HTML da página quando um teste falha |

\* Linhas sem comentários, Javadoc nem linhas vazias.

### Exemplo: esperar pelo link de convite (US03)

Selenium WebDriver:

```java
private final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

wait.until(ExpectedConditions.visibilityOfElementLocated(INVITE_LINK_TEXT)).getText();
```

Selenide:

```java
@FindBy(css = ".copy-text > span")
private SelenideElement inviteLinkText;

inviteLinkText.shouldBe(visible).getText();
```

### Conclusão

O Selenide torna os testes mais curtos e mais fáceis de ler, sobretudo porque trata das esperas
automaticamente, que era a maior fonte de código repetido na versão Selenium. Com a organização
por páginas do site, as ações comuns (cookies, nickname, menu lateral) ficam num só sítio. Se o
site mudar, basta alterar a página-objeto correspondente. A integração com o Allure dá
relatórios com os passos de cada teste, o que ajuda a perceber onde um teste falhou.
