import java.util.List;

import org.jline.utils.AttributedString;

public class Game {
    
    private static final int minWidth = 31;
    private static final int minHeight = 11;
    private static final int grid = 11;

    public static void run(Engine engine, List<AttributedString> frame) {
        Action action;
        int[] pos = new int[2]; //cursor position {col, row}
        boolean start = false;
        while (!start) {
            action = engine.readAction();
            if (action == Action.ENTER) start = true;
        }
        //frame.clear();
        engine.clear();
        while (true) {
            drawGrid(pos, engine, frame);
            action = engine.readAction();
            switch (action) {
                case UP:
                    if (pos[1] > 0) pos[1]--;
                    break;
                case DOWN:
                    if (pos[1] < grid-1) pos[1]++;
                    break;
                case LEFT:
                    if (pos[0] > 0) pos[0]--;
                    break;
                case RIGHT:
                    if (pos[0] < grid - 1) pos[0]++;
                    break;
                case ENTER:
                   //action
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

    public static boolean waitSize(Engine engine, List<AttributedString> frame) {
        int[] size = engine.getSize();
        if (size[0] < minHeight || size[1] < minWidth) {
            engine.draw(frame);
            return false;
        }
        return true;
    }
    private static void drawGrid(int[] pos, Engine engine, List<AttributedString> frame) {
        if (!waitSize(engine, frame)) {
            return;
        }
        int[] size = engine.getSize();
        int rows = size[0];
        int columns = size[1];
        pos[0] = Math.min(pos[0], columns - 1);
        pos[1] = Math.min(pos[1], rows - 1);

        char[][] grid = new char[rows][columns];
        for (int c = 0; c < grid.length; c++) {
            for (int r = 0; r < grid[c].length; r++) {
                if (c+1 < 11 && r >= c+1 && r < c+1 + 21 && (r - c+1) % 2 == 0) {
                    grid[c][r] = '.';
                } 
                else if (c = r) {

                }
                else {
                    grid[c][r] = ' ';
                }
            }
        }
        grid[pos[1]][pos[1] + 2 * pos[0]] = 'X';
        drawCharTable(grid, frame, engine);
    }
}
