import java.awt.*;

public class Maze {
    private int[][] map;
    private int rows;
    private int cols;

    public Maze(int rows, int cols, int level) {
        this.rows = rows;
        this.cols = cols;
        this.map = new int[rows][cols];
        generateMaze(level);
    }

    private void generateMaze(int level) {
        if (level == 1) {
            generateLevel1();
        } else if (level == 2) {
            generateLevel2();
        } else {
            generateLevel3();
        }
    }

    private void generateLevel1() {
        String[] layout = {
            "#########################",
            "#..........#..........P.#",
            "#.###.####.#.####.###.#.#",
            "#.#.................#.#.#",
            "#.#.##.#######.##.#.#.#.#",
            "#......#.....#......#.#.#",
            "#####.##.###.##.#####.#.#",
            "#.....#...G...#.......#.#",
            "#.###.#.#####.#.###.###.#",
            "#.#.....#...#.....#...#.#",
            "#.#.###.#.G.#.###.#.#.#.#",
            "#...#.........#...#.#.#.#",
            "###.#.#######.#.###.#.#.#",
            "#.....#.....#.........#.#",
            "#.#####.###.#########.#.#",
            "#.#.................#.#.#",
            "#.#.###########.###.#.#.#",
            "#.....#.......#.....#.#.#",
            "#.###.#.#####.#.#####.#.#",
            "#P....................#.#",
            "#########################"
        };
        parseLayout(layout);
    }

    private void generateLevel2() {
        String[] layout = {
            "#########################",
            "#..........#..........P##",
            "#.##.####.....####.##.#.#",
            "#.##.#...........#.##.#.#",
            "#....#.##.#.##.#....#.#.#",
            "####.#.##.#.##.#.####.#.#",
            "#......#.....#........#.#",
            "#.####.#.###.#.####.###.#",
            "#.#......G#G......#.....#",
            "#.#.###.#####.###.#.#.#.#",
            "#...#.....#.....#...#.#.#",
            "#.#.#.###.#.###.#.#.#.#.#",
            "#.#.#.#.......#.#.#.#.#.#",
            "#.#...#.#####.#...#.#.#.#",
            "#.#####.#...#.#####.#.#.#",
            "#.......#.#.#.......#.#.#",
            "#######.#.#.#.#######.#.#",
            "#.........#...........#.#",
            "#.###################.#.#",
            "#P....................#.#",
            "#########################"
        };
        parseLayout(layout);
    }

    private void generateLevel3() {
        String[] layout = {
            "#########################",
            "#P.....................P#",
            "#.#####.#.#.#.#####.##..#",
            "#.#...#.#...#.#...#.....#",
            "#.#.#.#.#####.#.#.####..#",
            "#...#.........#.#.......#",
            "#####.#######.#.#######.#",
            "#.....#.....#.........#.#",
            "#.###.#.###.#######.#.#.#",
            "#.#.....#.G.......#.#...#",
            "#.#.#####.#######.#.#.#.#",
            "#.#.#...#.#.G.#...#.#.#.#",
            "#.#.#.#.#.#.#.#.###.#.#.#",
            "#.#...#.#.#.#.#.....#.#.#",
            "#.#####.#.#.#.#####.#.#.#",
            "#.......#.#.#.......#...#",
            "#.#######.#.#########.#.#",
            "#.#.......#.........#.#.#",
            "#.#.###############.#.#.#",
            "#...................#.#.#",
            "#########################"
        };
        parseLayout(layout);
    }

    private void parseLayout(String[] layout) {
        for (int i = 0; i < rows && i < layout.length; i++) {
            String line = layout[i];
            for (int j = 0; j < cols && j < line.length(); j++) {
                char c = line.charAt(j);
                if (c == '#') map[i][j] = 1;
                else if (c == 'P') map[i][j] = 3;
                else if (c == 'G' || c == ' ') map[i][j] = 2;
                else map[i][j] = 0;
            }
        }
    }

    public boolean isWall(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return true;
        }
        return map[row][col] == 1;
    }

    public boolean eatDot(double x, double y) {
        int col = (int) Math.round(x);
        int row = (int) Math.round(y);
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            if (map[row][col] == 0) {
                map[row][col] = 2;
                return true;
            }
        }
        return false;
    }

    public boolean eatPowerPellet(double x, double y) {
        int col = (int) Math.round(x);
        int row = (int) Math.round(y);
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            if (map[row][col] == 3) {
                map[row][col] = 2;
                return true;
            }
        }
        return false;
    }

    public boolean allDotsEaten() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i][j] == 0 || map[i][j] == 3) {
                    return false;
                }
            }
        }
        return true;
    }

    public void draw(Graphics2D g, int cellSize, int offsetX, int offsetY) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int x = j * cellSize + offsetX;
                int y = i * cellSize + offsetY;

                if (map[i][j] == 1) {
                    GradientPaint gp = new GradientPaint(
                        x, y, new Color(30, 50, 200),
                        x + cellSize, y + cellSize, new Color(50, 100, 255)
                    );
                    g.setPaint(gp);
                    g.fillRoundRect(x, y, cellSize, cellSize, 5, 5);
                    g.setColor(new Color(100, 150, 255));
                    g.setStroke(new BasicStroke(2));
                    g.drawRoundRect(x, y, cellSize, cellSize, 5, 5);
                } else if (map[i][j] == 0) {
                    g.setColor(new Color(255, 200, 150));
                    g.fillOval(x + cellSize / 2 - 3, y + cellSize / 2 - 3, 6, 6);
                } else if (map[i][j] == 3) {
                    int alpha = (int) (Math.sin(System.currentTimeMillis() / 200.0) * 100 + 155);
                    g.setColor(new Color(255, 255, 100, alpha));
                    g.fillOval(x + cellSize / 2 - 6, y + cellSize / 2 - 6, 12, 12);
                    g.setColor(new Color(255, 200, 0));
                    g.drawOval(x + cellSize / 2 - 6, y + cellSize / 2 - 6, 12, 12);
                }
            }
        }
    }
}