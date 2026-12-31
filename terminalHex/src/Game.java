import java.util.List;

import org.jline.utils.AttributedString;

public class Game {
    
    private static final int gridSize = 11;
    private static final int minWidth = 3 * gridSize + 4;
    private static final int minHeight = gridSize + 2;

    public static void run(Engine engine, List<AttributedString> frame) {
        Action action;
        int[] posCursor = new int[2]; //cursor position {col, row}
        char[][] posTile = new char[gridSize][gridSize]; //tile position {col, row}
        boolean start = false;
        char player = 'R';
        while (!start) {
            action = engine.readAction();
            if (action == Action.ENTER) start = true;
        }
        //frame.clear();
        engine.clear();
        while (true) {
            drawGrid(posTile, posCursor, engine, frame);
            action = engine.readAction();
            switch (action) {
                case UP:
                    if (posCursor[1] > 0) posCursor[1]--;
                    break;
                case DOWN:
                    if (posCursor[1] < gridSize-1) posCursor[1]++;
                    break;
                case LEFT:
                    if (posCursor[0] > 0) posCursor[0]--;
                    break;
                case RIGHT:
                    if (posCursor[0] < gridSize - 1) posCursor[0]++;
                    break;
                case ENTER:
                    if (posTile[posCursor[0]][posCursor[1]] == '\0') {
                        posTile[posCursor[0]][posCursor[1]] = player;
                        player = (player == 'R') ? 'B' : 'R';
                    }
                break;
                case QUIT:
                    return;
                case ESCAPE:
                    return;
                case null:
                    break;
                default:
                    return;
            }
        }
    }

    private static void drawCharTable(char[][] grid, List<AttributedString> frame, Engine engine) {
        frame.clear();
        for (int c = 0; c < grid.length; c++) {
            frame.add(new AttributedString(new String(grid[c])));
        }
        engine.draw(frame);
    }

    private static boolean waitSize(Engine engine, List<AttributedString> frame) {
        int[] size = engine.getSize();
        if (size[0] < minHeight || size[1] < minWidth) {
            engine.draw(frame);
            return false;
        }
        return true;
    }
    
    private static void drawGrid(char[][] posTile ,int[] posCursor, Engine engine, List<AttributedString> frame) {
        if (!waitSize(engine, frame)) {
            return;
        }
        int[] size = engine.getSize();
        int rows = size[0];
        int columns = size[1];
        posCursor[0] = Math.min(posCursor[0], columns - 1);
        posCursor[1] = Math.min(posCursor[1], rows - 1);
        char[][] grid = new char[rows][columns];
        for (int c = 0; c < grid.length; c++) {
            for (int r = 0; r < grid[c].length; r++) {
                if (c <= gridSize && c > 0 && r > c + 1 && r < c + gridSize*2 + 1 && (r - c) % 2 == 0) {
                    if (posTile[(r-c)/2-1][c-1] == 'R') {
                        grid[c][r] = 'R';
                    } 
                    else if (posTile[(r-c)/2-1][c-1] == 'B') {
                        grid[c][r] = 'B';
                    } 
                    else {
                        grid[c][r] = '\u00B7';
                    }
                } 
                else if (c > 0 && c <= gridSize && (r == c || r == c + gridSize*2 + 2)) {
                    grid[c][r] = '\\';
                }
                else if (c==0 && r <= 2*gridSize + 2) {
                    grid[c][r] = '_';
                }
                else if (c == gridSize+1 && r >= c && r <= c + gridSize*2 + 2) {
                    grid[c][r] = '\u203E';
                }
                else {
                    grid[c][r] = ' ';
                }
            }
        }
        grid[posCursor[1]+1][posCursor[1] + 2 * posCursor[0] +3 ] = 'X';
        drawCharTable(grid, frame, engine);
    }
}