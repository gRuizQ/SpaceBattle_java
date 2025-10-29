package primeirojogo.Modelo;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.JButton;

public class World extends JPanel implements ActionListener {

    private Image fundo;
    private Player player;
    private Timer timer;
    private List<EnemyKamikaze> enemyKamikaze;
    private List<Stars> stars;
    private boolean emJogo;
    private JButton playAgainButton;
    private int score;
    private static final int SCREEN_WIDTH = 1024;
    private static final int SCREEN_HEIGHT = 728;

    public World() {
        setFocusable(true);
        setDoubleBuffered(true);
        setLayout(null);

        ImageIcon referencia = new ImageIcon("res//telaFundoPretoJogo_teste.jpeg");
        fundo = referencia.getImage();

        player = new Player();
        player.load();

        addKeyListener(new TecladoAdapter());

        timer = new Timer(5, this);
        timer.start();

        inicializaInimigos();
        inicializaStars();
        
        emJogo = true;
        score = 0;

        inicializaBotaoPlayAgain();
    }

    private void inicializaBotaoPlayAgain() {
        playAgainButton = new JButton("PLAY AGAIN");
        playAgainButton.setFocusable(false);
        playAgainButton.setFont(new Font("Arial", Font.BOLD, 22));
        playAgainButton.setBackground(new Color(0, 120, 215));
        playAgainButton.setForeground(Color.WHITE);
        playAgainButton.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        playAgainButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        playAgainButton.setVisible(false);

        playAgainButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                playAgainButton.setBackground(new Color(0, 145, 255));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                playAgainButton.setBackground(new Color(0, 120, 215));
            }
        });

        playAgainButton.addActionListener(evt -> {
            resetGame();
        });

        add(playAgainButton);
    }

	public void inicializaInimigos() {
		int coordenadas[] = new int[150];
		enemyKamikaze = new ArrayList<EnemyKamikaze>();

		for (int i = 0; i < coordenadas.length; i++) {
			int x = (int) (Math.random() * 20000 + 1024);
			int y = (int) (Math.random() * 650 + 30);

			enemyKamikaze.add(new EnemyKamikaze(x, y));
		}
	}
	
    public void inicializaStars() {
        int coordenadas[] = new int[150];
        stars = new ArrayList<Stars>();

        int w = getWidth() > 0 ? getWidth() : SCREEN_WIDTH;
        int h = getHeight() > 0 ? getHeight() : SCREEN_HEIGHT;

        for (int i = 0; i < coordenadas.length; i++) {
            int x = (int) (Math.random() * w);
            int y = (int) (Math.random() * h);

            stars.add(new Stars(x, y));
        }
    }

    @Override
    protected void paintComponent(Graphics gpc) {
        super.paintComponent(gpc);
        Graphics2D graficos = (Graphics2D) gpc;

        graficos.drawImage(fundo, 0, 0, null);

        if (emJogo) {
            for (int i = 0; i < stars.size(); i++) {
                Stars starsAtual = stars.get(i);
                starsAtual.load();
                graficos.drawImage(starsAtual.getImagem(), starsAtual.getX(), starsAtual.getY(), this);
            }

            graficos.drawImage(player.getImagem(), player.getX(), player.getY(), this);

            List<Tiro> tiros = player.getTiros();
            for (int i = 0; i < tiros.size(); i++) {
                Tiro tiroAtual = tiros.get(i);
                tiroAtual.load();
                graficos.drawImage(tiroAtual.getImagem(), tiroAtual.getX(), tiroAtual.getY(), this);
            }

            for (int i = 0; i < enemyKamikaze.size(); i++) {
                EnemyKamikaze inimigoAtual = enemyKamikaze.get(i);
                inimigoAtual.load();
                graficos.drawImage(inimigoAtual.getImagem(), inimigoAtual.getX(), inimigoAtual.getY(), this);
            }
            playAgainButton.setVisible(false);
        } else {
            ImageIcon fimJogo = new ImageIcon("res//telaGameOver.png");
            graficos.drawImage(fimJogo.getImage(), 0, 0, null);

            // Centraliza o botão
            int w = 220;
            int h = 56;
            int x = (getWidth() - w) / 2;
            int y = (getHeight() - h) / 2 + 120;
            playAgainButton.setBounds(x, y, w, h);
            playAgainButton.setVisible(true);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (emJogo) {
            player.update();

            for(int i = 0; i < stars.size(); i++) {
                Stars estrelaAtual = stars.get(i);

                if(estrelaAtual.isVisivel()) {
                    estrelaAtual.update();
                } else {
                    stars.remove(i);
                }
            }

            List<Tiro> tiros = player.getTiros();
            for (int i = 0; i < tiros.size(); i++) {
                Tiro tiroAtual = tiros.get(i);

                if (tiroAtual.isVisivel()) {
                    tiroAtual.update();
                } else {
                    tiros.remove(i);
                }
            }

            for (int i = 0; i < enemyKamikaze.size(); i++) {
                EnemyKamikaze inimigoAtual = enemyKamikaze.get(i);
                if (inimigoAtual.isVisivel()) {
                    inimigoAtual.update();
                } else {
                    enemyKamikaze.remove(i);
                }
            }

            checarColisoes();
        }

        repaint();
    }

	public void checarColisoes() {
		Rectangle formaNave = player.getBounds();
		Rectangle formaEnemyKamikaze;
		Rectangle formaTiro;

		for (int i = 0; i < enemyKamikaze.size(); i++) {
			EnemyKamikaze tempInimigo = enemyKamikaze.get(i);
			formaEnemyKamikaze = tempInimigo.getBounds();

            if (formaNave.intersects(formaEnemyKamikaze)) {
                player.setVisivel(false);
                tempInimigo.setVisivel(false);
                onGameOver();
            }
        }
		
		List<Tiro> tiros = player.getTiros();
		for(int i = 0; i < tiros.size(); i++) {
			Tiro tempTiro = tiros.get(i);
			formaTiro = tempTiro.getBounds();
			
			for(int j = 0; j < enemyKamikaze.size(); j++) {
				EnemyKamikaze tempInimigo = enemyKamikaze.get(j);
				formaEnemyKamikaze = tempInimigo.getBounds();
				
                if (formaTiro.intersects(formaEnemyKamikaze)) {
                    tempInimigo.setVisivel(false);
                    tempTiro.setVisivel(false);
                    // Pontuação por destruir inimigo
                    score += 10;
                }
            }
        }
        
        
    }

    private void onGameOver() {
        emJogo = false;
        playAgainButton.setVisible(true);
        playAgainButton.requestFocusInWindow();
        setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
    }

    private void resetGame() {
        // Reinicia estado principal
        player = new Player();
        player.load();

        inicializaInimigos();
        inicializaStars();

        // Reinicia flags e pontuação
        emJogo = true;
        score = 0;

        // Esconde UI de Game Over e restaura foco para teclado
        playAgainButton.setVisible(false);
        requestFocusInWindow();

        repaint();
    }

	private class TecladoAdapter extends KeyAdapter {

		@Override
		public void keyPressed(KeyEvent e) {
			player.keyPressed(e);
		}

		@Override
		public void keyReleased(KeyEvent e) {
			player.keyRelease(e);
		}
	}
}
