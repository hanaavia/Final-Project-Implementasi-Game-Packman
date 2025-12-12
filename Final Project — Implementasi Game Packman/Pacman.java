import java.awt.*;
import java.awt.event.KeyEvent;

public class Pacman {
    private double x;
    private double y;
    private double targetX;
    private double targetY;
    private int direction;
    private int nextDirection;
    private double speed;
    private int animFrame;
    private int startRow;
    private int startCol;

    public Pacman(int row, int col) {
        this.startRow = row;
        this.startCol = col;
        this.x = col;
        this.y = row;
        this.targetX = col;
        this.targetY = row;
        this.direction = 0;
        this.nextDirection = 0;
        this.speed = 0.12;
        this.animFrame = 0;
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_UP || key == KeyEvent.VK_W) {
            nextDirection = 1;
        } else if (key == KeyEvent.VK_DOWN || key == KeyEvent.VK_S) {
            nextDirection = 2;
        } else if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) {
            nextDirection = 3;
        } else if (key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) {
            nextDirection = 4;
        }
    }

    public void update(Maze maze) {
        animFrame++;

        double centerX = Math.round(x);
        double centerY = Math.round(y);
        double dxC = x - centerX;
        double dyC = y - centerY;
        double distToCenter = Math.sqrt(dxC * dxC + dyC * dyC);

        if (distToCenter < 0.3 &&
            nextDirection != direction &&
            canMove(nextDirection, maze)) {

            x = centerX;
            y = centerY;
            targetX = centerX;
            targetY = centerY;
            direction = nextDirection;
        }

        if (Math.abs(x - targetX) < 0.05 &&
            Math.abs(y - targetY) < 0.05) {

            x = targetX;
            y = targetY;

            double newTargetX = x;
            double newTargetY = y;

            if (direction == 1) newTargetY--;
            else if (direction == 2) newTargetY++;
            else if (direction == 3) newTargetX--;
            else if (direction == 4) newTargetX++;

            if (!maze.isWall((int) newTargetY, (int) newTargetX)) {
                targetX = newTargetX;
                targetY = newTargetY;

            } else {
                if (canMove(nextDirection, maze)) {
                    direction = nextDirection;

                    if (direction == 1) targetY = y - 1;
                    else if (direction == 2) targetY = y + 1;
                    else if (direction == 3) targetX = x - 1;
                    else if (direction == 4) targetX = x + 1;
                }
            }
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

    private boolean canMove(int dir, Maze maze) {
        int checkX = (int) x;
        int checkY = (int) y;

        if (dir == 1) checkY--;
        else if (dir == 2) checkY++;
        else if (dir == 3) checkX--;
        else if (dir == 4) checkX++;

        return !maze.isWall(checkY, checkX);
    }

    public void draw(Graphics2D g, int cellSize, int offsetX, int offsetY) {
        int drawX = (int) (x * cellSize) + offsetX;
        int drawY = (int) (y * cellSize) + offsetY;
        int size = cellSize - 4;

        g.setColor(Color.YELLOW);

        int mouthAngle = 45;
        int mouthOpen = (animFrame / 3) % 2;

        if (mouthOpen == 0) {
            mouthAngle = 30;
        }

        int startAngle = 0;

        if (direction == 1) startAngle = 135;
        else if (direction == 2) startAngle = 315;
        else if (direction == 3) startAngle = 225;
        else if (direction == 4) startAngle = 45;

        g.fillArc(
            drawX + 2,
            drawY + 2,
            size,
            size,
            startAngle - mouthAngle,
            360 - mouthAngle * 2
        );
    }

    public boolean collidesWith(Ghost ghost) {
        double dx = x - ghost.getX();
        double dy = y - ghost.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance < 0.5;
    }

    public void reset(int row, int col) {
        x = col;
        y = row;
        targetX = col;
        targetY = row;
        direction = 0;
        nextDirection = 0;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}