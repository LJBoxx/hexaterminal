import java.util.List;

import org.jline.utils.AttributedString;

public class Game {
    
    private static final int minWidth = 31;
    private static final int minHeight = 11;

    public static void run(Engine engine, List<AttributedString> frame) {
        Action action;
        while (true) {
            int row=0, col=0; //cursor position
            drawGrid(null, engine, frame);

            action = engine.readAction();
            switch (action) {
                case UP:
                    row--;
                    break;
                case DOWN:
                    row++;
                    break;
                case LEFT:
                    col--;
                    break;
                case RIGHT:
                    col++;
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
    private static void toFrame(char[][] grid, List<AttributedString> frame) {
        
    }

    private static void waitSize(Engine engine, List<AttributedString> frame) {
        int[] size = engine.getSize();
        while (size[0] > 0 && size[1] > 0 && size[0] < 31 && size[1] < 11) {
            size = engine.getSize();
            engine.draw(frame);
        }
    }
    private static void drawGrid(char[][] grid, Engine engine, List<AttributedString> frame) {
        waitSize(engine, frame);
        grid = new char[engine.getSize()[0]][engine.getSize()[1]];
        for (int c = 0; c < grid.length; c++) {
            for (int r = 0; r < grid[c].length; r++) {
                if (c < r) {
                    grid[c][r] = '#';
                } else {
                    grid[c][r] = ' ';
                }
            }
        }
    }
}
