import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener {
    private static final int CELL_SIZE = 25;
    private static final int ROWS = 21;
    private static final int COLS = 25;
    private static final int PANEL_WIDTH = COLS * CELL_SIZE + 200;
    private static final int PANEL_HEIGHT = ROWS * CELL_SIZE + 50;

    private Timer timer;
    private Pacman pacman;
    private Ghost[] ghosts;
    private Maze maze;
    private int score;
    private int lives;
    private int level;
    private boolean gameOver;
    private boolean win;
    private boolean levelTransition;
    private int transitionCounter;

    public GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(new Color(15, 15, 35));
        setFocusable(true);

        initGame();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (!gameOver && !levelTransition) {
                    pacman.keyPressed(e);
                } else if (gameOver && e.getKeyCode() == KeyEvent.VK_ENTER) {
                    initGame();
                }
            }
        });

        timer = new Timer(50, this);
        timer.start();
    }

    private void initGame() {
        level = 1;
        score = 0;
        lives = 3;
        gameOver = false;
        win = false;
        levelTransition = false;
        loadLevel(level);
    }

    private void loadLevel(int lvl) {
        maze = new Maze(ROWS, COLS, lvl);
        pacman = new Pacman(1, 1);

        ghosts = new Ghost[2];
        ghosts[0] = new Ghost(
            10,
            12,
            new Color(255, 0, 0),
            1.0 + (lvl - 1) * 0.1
        );
        ghosts[1] = new Ghost(
            11,
            12,
            new Color(255, 184, 255),
            1.0 + (lvl - 1) * 0.1
        );

        levelTransition = false;
        transitionCounter = 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (levelTransition) {
            transitionCounter++;
            if (transitionCounter > 60) {
                level++;
                if (level > 3) {
                    gameOver = true;
                    win = true;
                } else {
                    loadLevel(level);
                }
            }
        } else if (!gameOver) {
            pacman.update(maze);

            if (maze.eatDot(pacman.getX(), pacman.getY())) {
                score += 10;
            }

            if (maze.eatPowerPellet(pacman.getX(), pacman.getY())) {
                score += 50;
                for (Ghost ghost : ghosts) {
                    ghost.setScared(true);
                }
            }

            for (Ghost ghost : ghosts) {
                ghost.update(maze, pacman);
            }

            for (Ghost ghost : ghosts) {
                if (pacman.collidesWith(ghost)) {
                    if (ghost.isScared()) {
                        score += 200;
                        ghost.reset();
                    } else {
                        lives--;
                        if (lives <= 0) {
                            gameOver = true;
                        } else {
                            pacman.reset(1, 1);
                            for (Ghost g : ghosts) {
                                g.reset();
                            }
                        }
                        break;
                    }
                }
            }

            if (maze.allDotsEaten()) {
                levelTransition = true;
                transitionCounter = 0;
            }
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int offsetX = 20;
        int offsetY = 40;

        maze.draw(g2d, CELL_SIZE, offsetX, offsetY);

        for (Ghost ghost : ghosts) {
            ghost.draw(g2d, CELL_SIZE, offsetX, offsetY);
        }

        pacman.draw(g2d, CELL_SIZE, offsetX, offsetY);

        int infoX = COLS * CELL_SIZE + 40;

        g2d.setColor(new Color(255, 255, 100));
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("SCORE", infoX, 80);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 32));
        g2d.drawString(String.valueOf(score), infoX, 115);

        g2d.setColor(new Color(255, 255, 100));
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("LEVEL", infoX, 170);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 32));
        g2d.drawString(String.valueOf(level), infoX + 20, 205);

        g2d.setColor(new Color(255, 255, 100));
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("LIVES", infoX, 260);

        for (int i = 0; i < lives; i++) {
            g2d.setColor(Color.YELLOW);
            g2d.fillArc(
                infoX + i * 35,
                275,
                30,
                30,
                45,
                270
            );
        }

        g2d.setColor(new Color(100, 100, 255));
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString("Controls:", infoX, 380);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.drawString("Arrow Keys", infoX, 400);
        g2d.drawString("or WASD", infoX, 415);

        if (levelTransition) {
            g2d.setColor(new Color(0, 0, 0, 180));
            g2d.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);

            g2d.setColor(new Color(255, 255, 100));
            g2d.setFont(new Font("Arial", Font.BOLD, 48));

            String msg = "LEVEL " + level + " COMPLETE!";
            FontMetrics fm = g2d.getFontMetrics();
            int x = (PANEL_WIDTH - fm.stringWidth(msg)) / 2;

            g2d.drawString(msg, x, PANEL_HEIGHT / 2);

            g2d.setFont(new Font("Arial", Font.PLAIN, 24));

            String next = level < 3
                ? "Next Level..."
                : "You Win!";

            x = (PANEL_WIDTH - g2d.getFontMetrics().stringWidth(next)) / 2;

            g2d.drawString(next, x, PANEL_HEIGHT / 2 + 50);
        }

        if (gameOver) {
            g2d.setColor(new Color(0, 0, 0, 200));
            g2d.fillRect(0, 0, PANEL_WIDTH, PANEL_HEIGHT);

            if (win) {
                g2d.setColor(new Color(100, 255, 100));
                g2d.setFont(new Font("Arial", Font.BOLD, 56));

                String msg = "YOU WIN!";
                FontMetrics fm = g2d.getFontMetrics();
                int x = (PANEL_WIDTH - fm.stringWidth(msg)) / 2;

                g2d.drawString(msg, x, PANEL_HEIGHT / 2 - 40);

                g2d.setColor(new Color(255, 255, 100));
                g2d.setFont(new Font("Arial", Font.BOLD, 32));

                String scoreMsg = "Final Score: " + score;
                x = (PANEL_WIDTH - g2d.getFontMetrics().stringWidth(scoreMsg)) / 2;

                g2d.drawString(scoreMsg, x, PANEL_HEIGHT / 2 + 10);
            } else {
                g2d.setColor(new Color(255, 100, 100));
                g2d.setFont(new Font("Arial", Font.BOLD, 56));

                String msg = "GAME OVER";
                FontMetrics fm = g2d.getFontMetrics();
                int x = (PANEL_WIDTH - fm.stringWidth(msg)) / 2;

                g2d.drawString(msg, x, PANEL_HEIGHT / 2 - 40);

                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 32));

                String scoreMsg = "Score: " + score;
                x = (PANEL_WIDTH - g2d.getFontMetrics().stringWidth(scoreMsg)) / 2;

                g2d.drawString(scoreMsg, x, PANEL_HEIGHT / 2 + 10);
            }

            g2d.setFont(new Font("Arial", Font.PLAIN, 24));
            g2d.setColor(new Color(200, 200, 200));

            String restart = "Press ENTER to restart";
            int x = (PANEL_WIDTH - g2d.getFontMetrics().stringWidth(restart)) / 2;

            g2d.drawString(restart, x, PANEL_HEIGHT / 2 + 80);
        }
    }
}