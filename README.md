## Informações do Curso
* **Curso:** LETI
* **Grupo:** TP01_LETI-10

| Número | Nome dos alunos |
| :--- | :--- |
| 129780 | Santiago Silva |
| 129785 | Guilherme Lopes |
| 129793 | Santiago Santos |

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


## Notas sobre a User stories:
 -Na US08, para criar um torneio é preciso fazer o login em cada teste. Pelo que foi criado um email teste BattleshipLETI129785.Teste@outlook.pt com password Battleship#teste129785
Para usar estes termos corretamente em cada run do teste, foi preciso ir a Run Configurations e em Environment variables e colocar o email e a password lá.