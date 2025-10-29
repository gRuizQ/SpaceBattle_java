# SpaceBattle

Um jogo 2D em Java/Swing onde você pilota uma nave estrelar, enfrenta inimigos kamikaze e acumula pontos ao destruí-los. O jogo apresenta um fundo animado com estrelas, tiros do jogador e colisões com feedback visual, além de um botão de reinício após o Game Over.

## Descrição

- Objetivo do jogo: sobreviver o máximo possível, destruindo inimigos e acumulando pontuação.
- Mecânicas principais:
  - Movimento livre da nave nos eixos X e Y.
  - Disparo de projéteis (tiros) na direção horizontal.
  - Aparição contínua de inimigos kamikaze que se movem em direção contrária ao jogador.
  - Colisões:
    - Nave vs. inimigo: Game Over.
    - Tiro vs. inimigo: inimigo destruído e +10 pontos.
  - Fundo dinâmico com estrelas que se deslocam, criando sensação de movimento.
  - Botão "PLAY AGAIN" para reiniciar a partida rapidamente.
- Características únicas:
  - Loop de atualização suave via `javax.swing.Timer` (intervalo de 5ms), favorecendo a fluidez.
  - Renderização baseada em `JPanel` com dupla armazenagem (double buffering) para reduzir flickering.
  - Recursos gráficos externos (sprites e telas) facilmente substituíveis via pasta `res/`.

## Requisitos do Sistema

- Mínimos:
  - Sistema operacional: Windows 10 (também compatível com macOS/Linux).
  - Java: `JRE 8` ou superior.
  - CPU: Dual-core.
  - RAM: 1 GB.
  - GPU: Integrada, compatível com renderização 2D.
  - Resolução: 1024 × 728 (janela fixa do jogo).
- Recomendados:
  - Java: `JDK 17`.
  - CPU: Quad-core.
  - RAM: 2 GB ou mais.
  - Monitor com resolução ≥ 1280 × 720.

## Execução do Jogo

Você pode executar o jogo via linha de comando (Windows) ou por uma IDE como IntelliJ IDEA/VS Code/Eclipse.

- Preparação do ambiente:
  - Instale o `Java` (JDK) e garanta que `javac` e `java` estão no `PATH`.
  - Mantenha a estrutura de pastas conforme o repositório:
    - `src/` (código-fonte)
    - `bin/` (saída de compilação)
    - `res/` (recursos gráficos)

- Executar via linha de comando (PowerShell):
  1. Navegue até a pasta do projeto:
     - `cd c:\Users\gusqu\Projects\SpaceBattle_java`
  2. Compile os fontes para `bin/` (usa o arquivo principal):
     - `javac -d bin -sourcepath src src\SpaceBattle\Container.java`
  3. Rode o jogo:
     - `java -cp bin primeirojogo.Container`

- Executar via IDE:
  - Importe o projeto como projeto Java.
  - Configure o projeto com `src` como Source Root.
  - Execute a classe principal `primeirojogo.Container`.
  - Defina o diretório de trabalho (Working Directory) como a raiz do projeto para que os recursos em `res/` sejam encontrados corretamente.

- Observações sobre recursos (`res/`):
  - As imagens são carregadas via caminhos relativos como `res//playerStarshipLvl1.png`, portanto, execute o jogo a partir da raiz do projeto (onde a pasta `res/` está visível) para evitar erros de carregamento.

## Controles

- Movimento:
  - `W`: mover para cima
  - `S`: mover para baixo
  - `A`: mover para a esquerda
  - `D`: mover para a direita
- Ação:
  - `SPACE`: disparar tiro
- Pós-game:
  - Clique no botão `PLAY AGAIN` para reiniciar a partida após o Game Over.

## Estrutura Interna (visão geral técnica)

- Classe principal: `primeirojogo.Container` (inicializa a janela, título "Viagem Estrelar" e insere o painel do jogo).
- Painel do jogo: `primeirojogo.Modelo.World` (loop de jogo, renderização, colisões, UI de Game Over e reinício).
- Entidades:
  - `Player`: posição, movimento, tiros, visibilidade.
  - `Tiro`: projéteis do jogador, velocidade e ciclo de vida.
  - `EnemyKamikaze`: inimigos com movimento horizontal em direção ao jogador.
  - `Stars`: elementos do fundo em deslocamento contínuo.