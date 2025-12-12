import java.awt.*;
import java.util.Random;

public class Ghost {
    private double x;
    private double y;
    private double targetX;
    private double targetY;
    private int startRow;
    private int startCol;
    private Color color;
    private Random random;
    private double speed;
    private int moveCounter;
    private boolean scared;
    private int scaredTimer;

    public Ghost(int row, int col, Color color, double speedMultiplier) {
        this.startRow = row;
        this.startCol = col;
        this.x = col;
        this.y = row;
        this.targetX = col;
        this.targetY = row;
        this.color = color;
        this.random = new Random();
        this.speed = 0.08 * speedMultiplier;
        this.moveCounter = 0;
        this.scared = false;
        this.scaredTimer = 0;
    }

    public void setScared(boolean scared) {
        this.scared = scared;
        if (scared) {
            this.scaredTimer = 300;
        }
    }

    public boolean isScared() {
        return scared;
    }

    public void update(Maze maze, Pacman pacman) {
        if (scared) {
            scaredTimer--;
            if (scaredTimer <= 0) {
                scared = false;
            }
        }

        if (Math.abs(x - targetX) < 0.1 &&
            Math.abs(y - targetY) < 0.1) {

            x = targetX;
            y = targetY;
            decideNextMove(maze, pacman);
        }

        double dx = targetX - x;
        double dy = targetY - y;
        double dist = Math.sqrt(dx * dx + dy * dy);

        if (dist > 0.01) {
            double moveAmount = Math.min(speed, dist);
            x += (dx / dist) * moveAmount;
            y += (dy / dist) * moveAmount;
        }
    }

    private void decideNextMove(Maze maze, Pacman pacman) {
        double targetPosX;
        double targetPosY;

        if (scared) {
            targetPosX = x - (pacman.getX() - x) * 2;
            targetPosY = y - (pacman.getY() - y) * 2;

        } else {
            int choice = random.nextInt(10);

            if (choice < 6) {
                targetPosX = pacman.getX();
                targetPosY = pacman.getY();
            } else {
                targetPosX = random.nextInt(25);
                targetPosY = random.nextInt(21);
            }
        }

        int[] dirs = {1, 2, 3, 4};
        double[] distances = new double[4];
        boolean[] validDirs = new boolean[4];

        for (int i = 0; i < 4; i++) {
            int testX = (int) Math.round(x);
            int testY = (int) Math.round(y);

            if (dirs[i] == 1) testY--;
            else if (dirs[i] == 2) testY++;
            else if (dirs[i] == 3) testX--;
            else if (dirs[i] == 4) testX++;

            if (!maze.isWall(testY, testX)) {
                validDirs[i] = true;
                double dx = testX - targetPosX;
                double dy = testY - targetPosY;
                distances[i] = Math.sqrt(dx * dx + dy * dy);
            } else {
                validDirs[i] = false;
                distances[i] = 9999;
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                if (distances[j] < distances[i]) {
                    double tD = distances[i];
                    distances[i] = distances[j];
                    distances[j] = tD;

                    int tDir = dirs[i];
                    dirs[i] = dirs[j];
                    dirs[j] = tDir;

                    boolean tV = validDirs[i];
                    validDirs[i] = validDirs[j];
                    validDirs[j] = tV;
                }
            }
        }

        boolean moved = false;

        for (int i = 0; i < 4; i++) {
            if (validDirs[i]) {
                int dir = dirs[i];
                double newX = Math.round(x);
                double newY = Math.round(y);

                if (dir == 1) newY--;
                else if (dir == 2) newY++;
                else if (dir == 3) newX--;
                else if (dir == 4) newX++;

                targetX = newX;
                targetY = newY;
                moved = true;
                break;
            }
        }

        if (!moved) {
            targetX = Math.round(x);
            targetY = Math.round(y);
        }
    }

    public void draw(Graphics2D g, int cellSize, int offsetX, int offsetY) {
        int drawX = (int) (x * cellSize) + offsetX;
        int drawY = (int) (y * cellSize) + offsetY;
        int size = cellSize - 4;

        if (scared) {
            if (scaredTimer < 100 &&
                scaredTimer % 20 < 10) {
                g.setColor(Color.WHITE);
            } else {
                g.setColor(new Color(50, 50, 200));
            }
        } else {
            g.setColor(color);
        }

        g.fillRoundRect(
            drawX + 2,
            drawY + 2,
            size,
            size - 4,
            10,
            10
        );

        int btm = drawY + size - 2;

        int[] xP = {
            drawX + 2,
            drawX + 7,
            drawX + 12,
            drawX + 17,
            drawX + size + 2
        };

        int[] yP = {
            btm,
            btm + 4,
            btm,
            btm + 4,
            btm
        };

        g.fillPolygon(xP, yP, 5);

        if (scared) {
            g.setColor(Color.WHITE);
            g.fillOval(drawX + 6, drawY + 8, 4, 6);
            g.fillOval(drawX + 14, drawY + 8, 4, 6);

            g.setColor(new Color(50, 50, 200));
            g.drawArc(
                drawX + 6,
                drawY + 14,
                12,
                6,
                180,
                180
            );

        } else {
            g.setColor(Color.WHITE);
            g.fillOval(drawX + 5, drawY + 6, 7, 9);
            g.fillOval(drawX + 13, drawY + 6, 7, 9);

            g.setColor(new Color(0, 0, 150));
            g.fillOval(drawX + 7, drawY + 8, 4, 5);
            g.fillOval(drawX + 15, drawY + 8, 4, 5);
        }
    }

    public void reset() {
        this.x = startCol;
        this.y = startRow;
        this.targetX = startCol;
        this.targetY = startRow;
        this.scared = false;
        this.scaredTimer = 0;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}