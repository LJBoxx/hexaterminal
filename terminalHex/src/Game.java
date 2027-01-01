import java.util.ArrayList;
import java.util.List;

import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;

public class Game {
    
    private static final int gridSize = 11;
    private static final int minWidth = 3 * gridSize + 4;
    private static final int minHeight = gridSize + 2;

    public static void run(Engine engine, List<AttributedString> frame) {
        Action action;
        int[] posCursor = new int[2]; //cursor position {col, row}
        char[][] posTile = new char[gridSize][gridSize]; //tile position {col, row}
        boolean start = false;
        int mode = 0; // 0 = pvp default 1 = computer easy 2 = computer hard
        char player = 'R';
        while (!start) {
            action = engine.readAction();
            switch (action) {
                case RIGHT:
                    mode = (mode < 2) ? mode + 1: mode;
                    frame.remove(2);
                    frame.add(new AttributedString("Mode: " + mode));
                    engine.draw(frame);
                    break;
                case LEFT:
                    mode = (mode > 0) ? mode -1:mode;
                    frame.remove(2);
                    frame.add(new AttributedString("Mode: " + mode));
                    engine.draw(frame);
                    break;
                case ENTER:
                    start = true;
                    break;
                default:
                    break;
            }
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
                    if (mode == 0) {
                        if (posTile[posCursor[0]][posCursor[1]] == '\0') {
                            posTile[posCursor[0]][posCursor[1]] = player;
                            player = (player == 'R') ? 'B' : 'R';
                            //
                        }
                    }
                    //else if (mode == 1) {
                    //}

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
            AttributedStringBuilder builder = new AttributedStringBuilder();
            for (int r = 0; r < grid[c].length; r++) {
                switch (grid[c][r]) {
                    case 'B':
                        builder.style(AttributedStyle.DEFAULT.foreground(AttributedStyle.BLUE))
                        .append("\u25CF")
                        .style(AttributedStyle.DEFAULT);                            
                        break;
                    case 'R':
                        builder.style(AttributedStyle.DEFAULT.foreground(AttributedStyle.RED))
                        .append("\u25CF")
                        .style(AttributedStyle.DEFAULT);
                        break;
                    case '\\':
                        builder.style(AttributedStyle.DEFAULT.foreground(AttributedStyle.RED))
                        .append(grid[c][r]);
                        break;
                    case '_':
                        builder.style(AttributedStyle.DEFAULT.foreground(AttributedStyle.BLUE))
                        .append(grid[c][r]);
                        break;
                    case '\u203E':
                        builder.style(AttributedStyle.DEFAULT.foreground(AttributedStyle.BLUE))
                        .append(grid[c][r]);
                        break;
                    default:
                        builder
                        .append(grid[c][r])
                        .style(AttributedStyle.DEFAULT);
                        break;
                }
            }
            frame.add(builder.toAttributedString());
        }
            //edit this block and find out how to make the curst be the color of the tile it is on (not urgent ig)
        engine.draw(frame);
    }

    private static boolean waitSize(Engine engine, List<AttributedString> frame) {
        int[] size = engine.getSize();
        List<AttributedString> tooSmall = new ArrayList<AttributedString>(List.of(new AttributedString("too small")));
        if (size[0] < minHeight || size[1] < minWidth) {
            engine.draw(tooSmall);
            return false;
        }
        return true;
    }
    
    private static void drawGrid(char[][] posTile ,int[] posCursor, Engine engine, List<AttributedString> frame) {
        while (!waitSize(engine, frame));
        int[] size = engine.getSize();
        int rows = size[0];
        int columns = size[1];
        posCursor[0] = Math.min(posCursor[0], columns - 1);
        posCursor[1] = Math.min(posCursor[1], rows - 1);
        char[][] grid = new char[rows][columns];
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (row <= gridSize && row > 0 && col > row + 1 && col < row + gridSize*2 + 1 && (col - row) % 2 == 0) {
                    if (posTile[(col-row)/2-1][row-1] == 'R') {
                        grid[row][col] = 'R';
                    } 
                    else if (posTile[(col-row)/2-1][row-1] == 'B') {
                        grid[row][col] = 'B';
                    } 
                    else {
                        grid[row][col] = '\u00B7';
                    }
                } 
                else if (row > 0 && row <= gridSize && (col == row || col == row + gridSize*2 + 2)) {
                    grid[row][col] = '\\';
                }
                else if (row==0 && col <= 2*gridSize + 2) {
                    grid[row][col] = '_';
                }
                else if (row == gridSize+1 && col >= row && col <= row + gridSize*2 + 2) {
                    grid[row][col] = '\u203E';
                }
                else {
                    grid[row][col] = ' ';
                }
            }
        }
        grid[posCursor[1]+1][posCursor[1] + 2 * posCursor[0] +3 ] = 'X';
        drawCharTable(grid, frame, engine);
    }
}